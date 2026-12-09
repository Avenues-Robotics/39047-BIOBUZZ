//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.tasks;


//Import----------------------------------------------------------------------------------------------------
import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.specs.bases;
import org.firstinspires.ftc.teamcode.specs.probe;
import org.firstinspires.ftc.teamcode.units.drive;
import org.firstinspires.ftc.teamcode.units.target;
import org.firstinspires.ftc.teamcode.units.track;


//Turns----------------------------------------------------------------------------------------------------
@Configurable
@TeleOp(name = "Turn Test", group = "Tasks")
public class turns extends OpMode {
    drive wheels;
    track odo;
    target aim;
    public static double angle = 179;
    private boolean lastA = false;

    //Init--------------------------------------------------
    @Override
    public void init(){
        bases bot = probe.detect(hardwareMap);
        wheels = new drive(hardwareMap, bot);
        odo = new track(hardwareMap, bot);
        aim = new target(wheels, bot);
    }

    //Loop--------------------------------------------------
    @Override
    public void loop(){
        odo.update();
        if (gamepad1.a && !lastA) aim.aimAt(angle);
        lastA = gamepad1.a;
        if (gamepad1.b) aim.cancel();

        aim.update(odo.heading());
        if (!aim.isTurning) wheels.action(0, 0, 0);

        telemetry.addData("Heading", odo.heading());
        telemetry.addData("Error", aim.error);
        telemetry.addData("Turning", aim.isTurning);
        telemetry.update();
    }
}
