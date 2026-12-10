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
    DcMotorEx front_left, front_right, back_left, back_right;
    IMU imu;
    bases bot;
    public double max_speed = 1.0; //lower it for outreach
    public boolean is_turning = false;
    public boolean is_active = false; //is the drive unit currently being used

    //Init--------------------------------------------------
    public drive(HardwareMap map, bases bot){
        this.bot = bot;
        front_left = motor(map, bot.front_left, bot.front_left_dir);
        front_right = motor(map, bot.front_right, bot.front_right_dir);
        back_left = motor(map, bot.back_left, bot.back_left_dir);
        back_right = motor(map, bot.back_right, bot.back_right_dir);

        imu = map.get(IMU.class, "imu");
        imu.initialize(new IMU.Parameters(new RevHubOrientationOnRobot(bot.logo, bot.usb)));
    }

    //MotorTemplate--------------------------------------------------
    public DcMotorEx motor(HardwareMap map, String motor_name, DcMotor.Direction dir){
        DcMotorEx motor = map.get(DcMotorEx.class, motor_name);
        motor.setDirection(dir);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        return motor;
    }

    //Action--------------------------------------------------
    public void action(double forward, double right, double rotate){
        double front_left_power = forward + right + rotate;
        double front_right_power = forward - right - rotate;
        double back_left_power = forward - right + rotate;
        double back_right_power = forward + right - rotate;

        double max_power = 1.0; //max power limit

        max_power = Math.max(max_power, Math.abs(front_left_power));// needed to make sure we don't pass > 1.0 to any wheel
        max_power = Math.max(max_power, Math.abs(front_right_power));
        max_power = Math.max(max_power, Math.abs(back_left_power));
        max_power = Math.max(max_power, Math.abs(back_right_power));

        front_left.setPower(max_speed * (front_left_power / max_power));// multiply by max_speed so that it can be set lower for outreaches
        front_right.setPower(max_speed * (front_right_power / max_power));
        back_left.setPower(max_speed * (back_left_power / max_power));
        back_right.setPower(max_speed * (back_right_power / max_power));
    }

    //FieldDrive--------------------------------------------------
    public void field_relative(double forward, double right, double rotate){
        double degree = Math.atan2(forward, right);// convert into angle
        double magnitude = Math.hypot(right, forward); //convert to magnitude

        degree = AngleUnit.normalizeRadians(degree - heading());
        action(magnitude * Math.sin(degree), magnitude * Math.cos(degree), rotate);
    }

    public double heading(){
        return imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);
    }

    public void reset_heading(){
        imu.resetYaw();
    }

}