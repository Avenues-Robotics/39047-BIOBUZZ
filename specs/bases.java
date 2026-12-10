//Notes------------------------------------------------------------------------------------------------------
//the list of settings every robot fills in


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.specs;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;


//RobotSettings----------------------------------------------------------------------------------------------------
public class bases {
    public String name;

    //Drive--------------------------------------------------
    public String front_left, front_right, back_left, back_right;
    public DcMotorSimple.Direction front_left_dir, front_right_dir, back_left_dir, back_right_dir;

    //Controller--------------------------------------------------
    public RevHubOrientationOnRobot.LogoFacingDirection logo;
    public RevHubOrientationOnRobot.UsbFacingDirection usb;

    //Query--------------------------------------------------
    public String[] query_motors = {};
    public String[] query_servos = {};
    public DcMotorSimple.Direction[] query_servo_dirs = {};
    public double query_power, query_servo_power;

    //Relay--------------------------------------------------
    public String relay_motor;
    public DcMotorSimple.Direction relay_dir; //relay direction
    public double relay_power;
    public double relay_ticks; //ticks in one full turn
    public double relay_prop, relay_inte, relay_deri, relay_feed;
    public double relay_max_power;
    public double relay_tolerance;

    //Eject--------------------------------------------------
    public String eject_motor;
    public DcMotorSimple.Direction eject_dir;
    public double eject_prop, eject_inte, eject_deri, eject_feed;
    public double eject_near, eject_far; //speeds for the two shooting spots
    public double eject_tolerance;

    //Track--------------------------------------------------
    public String track_name;
    public GoBildaPinpointDriver.GoBildaOdometryPods pod_type;
    public double pod_x, pod_y; //offsets of the pods from the robot center cm
    public GoBildaPinpointDriver.EncoderDirection pod_x_dir, pod_y_dir;

    //Count--------------------------------------------------
    public String[] count_in = {};
    public String[] count_out = {};
    public int count_start;

    //Aim--------------------------------------------------
    public double aim_max_power; //top speed when auto turning
    public double aim_tolerance;
    public double aim_prop;

    //Telemetry--------------------------------------------------
    public int max_dots;
}
