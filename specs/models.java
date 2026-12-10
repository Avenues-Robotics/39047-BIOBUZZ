//Notes------------------------------------------------------------------------------------------------------
//each robot's hardware setup.


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.specs;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;


//RobotModels----------------------------------------------------------------------------------------------------
public class models {
    public static bases foxbot(){
        //Foxbot--------------------------------------------------
        bases bot = new bases();
        bot.name = "Foxbot";

        //Drive--------------------------------------------------
        bot.front_left = "fL";  bot.front_left_dir  = DcMotorSimple.Direction.REVERSE;
        bot.front_right = "fR";  bot.front_right_dir = DcMotorSimple.Direction.FORWARD;
        bot.back_left = "bL";  bot.back_left_dir   = DcMotorSimple.Direction.FORWARD;
        bot.back_right = "bR";  bot.back_right_dir  = DcMotorSimple.Direction.REVERSE;

        //Controller--------------------------------------------------
        bot.logo = RevHubOrientationOnRobot.LogoFacingDirection.RIGHT;
        bot.usb  = RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD;

        //Query--------------------------------------------------
        bot.query_motors = new String[]{"intake"};
        bot.query_servos = new String[]{"fLIntake", "fRIntake"};
        bot.query_servo_dirs = new DcMotorSimple.Direction[]{DcMotorSimple.Direction.REVERSE, DcMotorSimple.Direction.FORWARD};
        bot.query_power = 0.5;
        bot.query_servo_power = 0.3;

        //Relay--------------------------------------------------
        bot.relay_motor = "transfer";
        bot.relay_dir = DcMotorSimple.Direction.FORWARD;
        bot.relay_power = 0.2;
        bot.relay_ticks = 537.7;
        bot.relay_prop = 0.005;
        bot.relay_inte = 0;
        bot.relay_deri = 0;
        bot.relay_feed = 0;
        bot.relay_max_power = 0.5; //relay ending power
        bot.relay_tolerance = 10;

        //Eject--------------------------------------------------
        bot.eject_motor = "outtake";
        bot.eject_dir = DcMotorSimple.Direction.FORWARD;
        bot.eject_prop = 270;  bot.eject_inte = 0.1;  bot.eject_deri = 0;  bot.eject_feed = 13.2;
        bot.eject_near = 1300;
        bot.eject_far  = 1320;
        bot.eject_tolerance = 30;

        //Count--------------------------------------------------
        bot.count_start = 3;

        //Track--------------------------------------------------
        bot.track_name = "pinpoint";
        bot.pod_type = GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD;
        bot.pod_x = -10.6;
        bot.pod_y = -4.75;
        bot.pod_x_dir = GoBildaPinpointDriver.EncoderDirection.FORWARD;
        bot.pod_y_dir = GoBildaPinpointDriver.EncoderDirection.FORWARD;

        //Aim--------------------------------------------------
        bot.aim_max_power = 0.5;
        bot.aim_tolerance = 3;
        bot.aim_prop = 0.02;

        //Telemetry--------------------------------------------------
        bot.max_dots = 150;

        return bot;
    }
}