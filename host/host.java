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
        robot.odometry.set_start(field.start_x, field.start_y, field.start_heading);
        telemetry.addLine("ALL SYSTEMS GO GO GO");
        telemetry.addLine("Robot: " + robot.bot.name);
    }

    //Loop--------------------------------------------------
    @Override
    public void loop(){
        robot.odometry.update();
        robot.balls.update();
        field.pick_hive(robot.odometry.y());

        if (gamepad1.right_bumper){
            robot.aim.aim_back_at(robot.odometry, field.aimed_hive_x, field.aimed_hive_y);
            robot.shooter.spin(robot.bot.eject_far);
            if (robot.aim.aimed()){
                robot.transfer.activate();
            }
        } else if (gamepad1.left_bumper){
            robot.transfer.stop_at_tick();
        }
        robot.transfer.update();

        if (gamepad1.right_trigger > 0.5){
            robot.intake.on();
            gamepad1.rumble(0.25, 0.25, 1);
        } else {
            robot.intake.off();
        }
        robot.intake.servos_on();

        if (Math.abs(gamepad1.right_stick_x) > 0.1){
            robot.aim.cancel();
        }
        robot.aim.update(robot.odometry.heading());
        if (!robot.aim.is_turning){
            robot.wheels.action(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }

        telemetry.addLine("julien and fuyuan write good code :)");
        telemetry.addData("Robot", robot.bot.name);
        telemetry.addData("Outtake velocity", robot.shooter.get_velocity());
        telemetry.addData("X", robot.odometry.x());
        telemetry.addData("Y", robot.odometry.y());
        telemetry.addData("Heading", robot.odometry.heading());
        telemetry.addData("Aim error", robot.aim.error);
        telemetry.addData("Hive distance (cm)", robot.odometry.distance_to(field.aimed_hive_x, field.aimed_hive_y));
        telemetry.addData("Balls", robot.balls.balls);
        telemetry.update();
    }
}
