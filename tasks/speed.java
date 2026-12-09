//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.tasks;


//Import----------------------------------------------------------------------------------------------------
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.specs.bases;
import org.firstinspires.ftc.teamcode.specs.probe;
import org.firstinspires.ftc.teamcode.units.eject;


//Speed----------------------------------------------------------------------------------------------------
@Configurable
@TeleOp(name = "Speed Test", group = "Tasks")
public class speed extends OpMode {
    eject shooter;
    bases bot;
    public static double targetVelocity = 1500;
    public static double p = 270, i = 0.1, d = 0, f = 13.2;

    //Init--------------------------------------------------
    @Override
    public void init(){
        bot = probe.detect(hardwareMap);
        shooter = new eject(hardwareMap, bot);
    }

    //Loop--------------------------------------------------
    @Override
    public void loop(){
        bot.ejectP = p;  bot.ejectI = i;  bot.ejectD = d;  bot.ejectF = f;
        shooter.setPIDF();

        if (gamepad1.a) shooter.spin(targetVelocity);
        if (gamepad1.b) shooter.off();

        telemetry.addData("Target velocity", targetVelocity);
        telemetry.addData("Current velocity", shooter.getVelocity());
        telemetry.update();
    }
}
