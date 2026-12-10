//Notes------------------------------------------------------------------------------------------------------
// the four mecanum wheels: normal and field driving


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Import----------------------------------------------------------------------------------------------------
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.specs.bases;


//Drive----------------------------------------------------------------------------------------------------
@Configurable
public class drive {
    //Setup--------------------------------------------------
    DcMotorEx fL, fR, bL, bR;
    IMU imu;
    bases bot;
    public double maxSpeed = 1.0; //lower it for outreach
    public boolean isTurning = false;
    public boolean isActive = false; //is the drive unit currently being used

    //Init--------------------------------------------------
    public drive(HardwareMap map, bases bot){
        this.bot = bot;
        fL = motor(map, bot.fL, bot.fLDir);
        fR = motor(map, bot.fR, bot.fRDir);
        bL = motor(map, bot.bL, bot.bLDir);
        bR = motor(map, bot.bR, bot.bRDir);

        imu = map.get(IMU.class, "imu");
        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(bot.logo, bot.usb)));
    }

    //MotorTemplate--------------------------------------------------
    public DcMotorEx motor(HardwareMap map, String motorName, DcMotor.Direction dir){
        DcMotorEx motor = map.get(DcMotorEx.class, motorName);
        motor.setDirection(dir);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        return motor;
    }

    //Action--------------------------------------------------
    public void action(double forward, double right, double rotate){
        double fLPower = forward + right + rotate;
        double fRPower = forward - right - rotate;
        double bLPower = forward - right + rotate;
        double bRPower = forward + right - rotate;

        double maxPower = 1.0; //max power limit

        maxPower = Math.max(maxPower, Math.abs(fLPower));// needed to make sure we don't pass > 1.0 to any wheel
        maxPower = Math.max(maxPower, Math.abs(fRPower));
        maxPower = Math.max(maxPower, Math.abs(bLPower));
        maxPower = Math.max(maxPower, Math.abs(bRPower));

        fL.setPower(maxSpeed * (fLPower / maxPower));// multiply by maxSpeed so that it can be set lower for outreaches
        fR.setPower(maxSpeed * (fRPower / maxPower));
        bL.setPower(maxSpeed * (bLPower / maxPower));
        bR.setPower(maxSpeed * (bRPower / maxPower));
    }

    //FieldDrive--------------------------------------------------
    public void fieldRelative(double forward, double right, double rotate){
        double degree = Math.atan2(forward, right);// convert into angle
        double magnitude = Math.hypot(right, forward); //convert to magnitude

        degree = AngleUnit.normalizeRadians(degree - heading());
        action(magnitude * Math.sin(degree), magnitude * Math.cos(degree), rotate);
    }

    public double heading(){
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
    }

    public void resetHeading(){
        imu.resetYaw();
    }

}