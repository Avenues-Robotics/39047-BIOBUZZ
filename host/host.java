//Notes------------------------------------------------------------------------------------------------------
// the TeleOp: reads the gamepads and runs every part of the robot


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.host;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.specs.field;


//Host----------------------------------------------------------------------------------------------------
@TeleOp(name = "Host TeleOp", group = "Robot")
public class host extends OpMode {
    setup robot;

    //Init--------------------------------------------------
    @Override
    public void init(){
        robot = new setup(hardwareMap);
        robot.odo.setStart(field.startX, field.startY, field.startHeading);
        telemetry.addLine("ALL SYSTEMS GO GO GO");
        telemetry.addLine("Robot: " + robot.bot.name);
    }

    //Loop--------------------------------------------------
    @Override
    public void loop(){
        robot.odo.update();
        robot.balls.update();
        field.pickHive(robot.odo.y());

        if (gamepad1.right_bumper){
            robot.aim.aimBackAt(robot.odo, field.aimedHiveX, field.aimedHiveY);
            robot.shooter.spin(robot.bot.ejectFar);
            if (robot.aim.aimed()){
                robot.transfer.on();
            }
        } else if (gamepad1.left_bumper){
            robot.transfer.stopAtRound();
        }
        robot.transfer.update();

        if (gamepad1.right_trigger > 0.5){
            robot.intake.on();
            gamepad1.rumble(0.25, 0.25, 1);
        } else {
            robot.intake.off();
        }
        robot.intake.servosOn();

        if (Math.abs(gamepad1.right_stick_x) > 0.1){
            robot.aim.cancel();
        }
        robot.aim.update(robot.odo.heading());
        if (!robot.aim.isTurning){
            robot.wheels.action(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }

        telemetry.addLine("julien and fuyuan write good code :)");
        telemetry.addData("Robot", robot.bot.name);
        telemetry.addData("Outtake velocity", robot.shooter.getVelocity());
        telemetry.addData("X", robot.odo.x());
        telemetry.addData("Y", robot.odo.y());
        telemetry.addData("Heading", robot.odo.heading());
        telemetry.addData("Aim error", robot.aim.error);
        telemetry.addData("Hive distance (cm)", robot.odo.distanceTo(field.aimedHiveX, field.aimedHiveY));
        telemetry.addData("Balls", robot.balls.balls);
        telemetry.update();
    }
}
