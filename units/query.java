//Notes------------------------------------------------------------------------------------------------------
// the intake motors and servos that pull balls in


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
    //Intake--------------------------------------------------
    public static void intake(bases bot, HardwareMap map){
        bot.intake_left = map.get(CRServo.class, "intakeL");
        bot.intake_right = map.get(CRServo.class, "intakeR");
    }

    //Outtake--------------------------------------------------
    public static void outtake(bases bot, HardwareMap map){
        bot.outtake = map.get(DcMotorEx.class, "outtake");
        bot.outtake.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        bot.outtake.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
}
