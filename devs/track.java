//Import----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class Odometry {
    GoBildaPinpointDriver pinpoint; //odometry stuff
    IMU imu;
    public Odometry(HardwareMap hardwareMap){
        //ODOMETRY STUFF
        // Get a reference to the sensor
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        // Configure the sensor
        configurePinpoint();

        // Set the location of the robot - this should be the place you are starting the robot from


        imu = hardwareMap.get(IMU.class, "imu");
// The orientation is correct. Do not change this below.
        RevHubOrientationOnRobot.LogoFacingDirection logoDirection =
                RevHubOrientationOnRobot.LogoFacingDirection.RIGHT;
        RevHubOrientationOnRobot.UsbFacingDirection usbDirection =
                RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD;

        RevHubOrientationOnRobot orientationOnRobot = new
                RevHubOrientationOnRobot(logoDirection, usbDirection);
        imu.initialize(new IMU.Parameters(orientationOnRobot));
    }
    public void configurePinpoint(){
        /*
         *  Set the odometry pod positions relative to the point that you want the position to be measured from.
         *
         *  The X pod offset refers to how far sideways from the tracking point the X (forward) odometry pod is.
         *  Left of the center is a positive number, right of center is a negative number.
         *
         *  The Y pod offset refers to how far forwards from the tracking point the Y (strafe) odometry pod is.
         *  Forward of center is a positive number, backwards is a negative number.
         */
        pinpoint.resetPosAndIMU();

        pinpoint.setOffsets(-10.6, -4.75, DistanceUnit.CM); //these are somewhat precise

        /*
         * Set the kind of pods used by your robot. If you're using goBILDA odometry pods, select either
         * the goBILDA_SWINGARM_POD, or the goBILDA_4_BAR_POD.
         * If you're using another kind of odometry pod, uncomment setEncoderResolution and input the
         * number of ticks per unit of your odometry pod.  For example:
         *     pinpoint.setEncoderResolution(13.26291192, DistanceUnit.MM);
         */
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        /*
         * Set the direction that each of the two odometry pods count. The X (forward) pod should
         * increase when you move the robot forward. And the Y (strafe) pod should increase when
         * you move the robot to the left.
         */
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD,
        GoBildaPinpointDriver.EncoderDirection.FORWARD);

        /*
         * Before running the robot, recalibrate the IMU. This needs to happen when the robot is stationary
         * The IMU will automatically calibrate when first powered on, but recalibrating before running
         * the robot is a good idea to ensure that the calibration is "good".
         * resetPosAndIMU will reset the position to 0,0,0 and also recalibrate the IMU.
         * This is recommended before you run your autonomous, as a bad initial calibration can cause
         * an incorrect starting value for x, y, and heading.
         */

    }
    public double getX(){
        pinpoint.update();
        Pose2D pose2D = pinpoint.getPosition();
        return pose2D.getX(DistanceUnit.CM);
    }
    public double getY(){
        pinpoint.update();
        Pose2D pose2D = pinpoint.getPosition();
        return pose2D.getY(DistanceUnit.CM);
    }
    public double getHeading(){
        pinpoint.update();
        Pose2D pose2D = pinpoint.getPosition();
        return pose2D.getHeading(AngleUnit.DEGREES);
    }
    public double getHiveDistance(double robotX, double robotY, double hiveX, double hiveY){
        return Math.sqrt((Math.pow(robotX - hiveX, 2) + (Math.pow(robotY - hiveY, 2))));
    }
    public double getHiveBearingDegrees(double botX, double botY, double hiveX, double hiveY){ //relative to x-axis line
        return (-Math.toDegrees(Math.atan2((hiveY - botY),(hiveX - botX))));
    }
    public void configureOdometryPos(){
        pinpoint.setPosition(new Pose2D(DistanceUnit.CM, 0, 0.01, AngleUnit.DEGREES, 90));
    }

}
