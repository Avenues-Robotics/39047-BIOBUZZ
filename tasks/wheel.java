//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.tasks;


//Import----------------------------------------------------------------------------------------------------
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import org.firstinspires.ftc.teamcode.specs.bases;
import org.firstinspires.ftc.teamcode.specs.probe;


//Wheel----------------------------------------------------------------------------------------------------
@Configurable
@TeleOp(name = "Wheel Test", group = "Tasks")
public class wheel extends OpMode {
    DcMotorEx fL, fR, bL, bR;
    public static double power = 0.2;

    //Init--------------------------------------------------
    @Override
    public void init(){
        bases bot = probe.detect(hardwareMap);
        fL = hardwareMap.get(DcMotorEx.class, bot.fL);
        fR = hardwareMap.get(DcMotorEx.class, bot.fR);
        bL = hardwareMap.get(DcMotorEx.class, bot.bL);
        bR = hardwareMap.get(DcMotorEx.class, bot.bR);
        fL.setDirection(bot.fLDir);
        fR.setDirection(bot.fRDir);
        bL.setDirection(bot.bLDir);
        bR.setDirection(bot.bRDir);
    }

    //Loop--------------------------------------------------
    @Override
    public void loop(){
        fL.setPower(gamepad1.x ? power : 0);
        fR.setPower(gamepad1.y ? power : 0);
        bL.setPower(gamepad1.b ? power : 0);
        bR.setPower(gamepad1.a ? power : 0);

        telemetry.addLine("X fL   Y fR   B bL   A bR");
        telemetry.update();
    }
}
