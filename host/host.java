//Notes----------------------------------------------------------------------------------------------------
//teleop that runs the whole robot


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
        terminal = new panel(this);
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

        //telemetry lines
        screen.title(robot.bot.name);

        screen.section("Drive");
        screen.row("x", robot.odometry.x());
        screen.row("y", robot.odometry.y());
        screen.row("heading", robot.odometry.heading());

        screen.section("Shooter");
        screen.bar("speed", robot.shooter.get_velocity(), robot.bot.eject_far);
        screen.row("aim error", robot.aim.error);

        screen.section("Map");
        screen.map(robot.odometry.x(), robot.odometry.y(), robot.odometry.heading(), field.aimed_hive_x, field.aimed_hive_y);

        screen.update();
    }
}
