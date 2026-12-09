//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.specs.bases;


//Query----------------------------------------------------------------------------------------------------
public class query {
    DcMotorEx[] motors;
    CRServo[] servos;
    bases bot;

    //Init--------------------------------------------------
    public query(HardwareMap map, bases bot){
        this.bot = bot;

        motors = new DcMotorEx[bot.queryMotors.length];
        for (int i = 0; i < motors.length; i++){
            motors[i] = map.get(DcMotorEx.class, bot.queryMotors[i]);
            motors[i].setDirection(DcMotor.Direction.FORWARD);
            motors[i].setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            motors[i].setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }

        servos = new CRServo[bot.queryServos.length];
        for (int i = 0; i < servos.length; i++){
            servos[i] = map.get(CRServo.class, bot.queryServos[i]);
            if (i < bot.queryServoDirs.length){
                servos[i].setDirection(bot.queryServoDirs[i]);
            }
        }
    }

    //Motors--------------------------------------------------
    public void on(){
        for (DcMotorEx m : motors) m.setPower(bot.queryPower);
    }

    public void off(){
        for (DcMotorEx m : motors) m.setPower(0);
    }

    //Servos--------------------------------------------------
    public void servosOn(){
        for (CRServo s : servos) s.setPower(bot.queryServoPower);
    }

    public void servosOff(){
        for (CRServo s : servos) s.setPower(0);
    }
}
