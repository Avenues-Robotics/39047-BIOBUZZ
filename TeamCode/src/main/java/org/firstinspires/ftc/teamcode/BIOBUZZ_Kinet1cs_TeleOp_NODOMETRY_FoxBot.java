package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

//import org.firstinspires.ftc.teamcode.logger.java.Configurable;
//import org.firstinspires.ftc.teamcode.logger.java.LoggerTelemetry;

// we need to configure odom, find hive cords

//@Configurable
@TeleOp(name = "Foxbot Kinet1cs WIP Without Odometry", group = "Robot")
public class BIOBUZZ_Kinet1cs_TeleOp_NODOMETRY_FoxBot extends OpMode {
    // declaration of motors
    private Drive drive;
    private Transfer transfer;
    private Intake intake;
    private Outtake outtake;
    private Odometry odometry;

//    private LoggerTelemetry telemetry;

    //DistanceSensor distanceRight; //relative to front of robot these might be wrong
    //DistanceSensor distanceLeft; //relative to front of robot AKA intake

    // VARIABLES
    public static double intakePower = 0.5;
    public static double outtakeVelocity = 1320;
    public static double transferPower = 10;
    public static double intakeServosPower = 0.3;
    public static double hiveOgX = 123; //remember that these are AIMING POINTS
    public static double hiveOgY = -127; //og means that the original hive position; aka the og hiveX is
    public static double hiveInX = 123; //the hiveX where it originally started up; In means inverted
    public static double hiveInY = -127; //remember to configure!!!
    public static double aimedHiveX = 0;
    public static double aimedHiveY = 0; //change these
    public static double rotationSpeed;
    public boolean odometryConfigured = true;
    public double turningTo = 0;
    public static double outtakeVelocityDO = 1300;
    public static double outtakeVelocityCorner = 1320;
    public boolean lastIntakeOn;
    public boolean isIntakeOn;

    @Override
    public void init() {
        drive = new Drive(hardwareMap);
        transfer = new Transfer(hardwareMap);
        intake = new Intake(hardwareMap);
        outtake = new Outtake(hardwareMap);
//        telemetry = new LoggerTelemetry(this);
        odometry = new Odometry(hardwareMap);
        telemetry.addLine("ALL SYSTEMS GO GO GO");
    }

    @Override
    public void loop() {
        outtake.setPIDFCoefficients();
        if (odometryConfigured){
            odometry.configureOdometryPos();
            odometryConfigured = false;
        }
        if (odometry.getY() > 0){
            aimedHiveX = hiveOgX;
            aimedHiveY=hiveOgY;
        } else {
            aimedHiveX = hiveInX;
            aimedHiveY = hiveInY;
        }
        if (gamepad1.right_bumper) {
            transfer.transferOn(transferPower);
            intake.intakeOn(intakePower);
            isIntakeOn = true;
        } else{
            transfer.stopAtRound();
        }
        transfer.transferUpdate();

        if (gamepad1.left_bumper){
            intake.intakeOn(-1);
            isIntakeOn = true;
        }

        //this will trigger the intake. when it runs we want the outtake stopped and when it's not
        //running we want it running.
        boolean triggerDown = gamepad1.right_trigger > 0.5;
        if (triggerDown && !lastIntakeOn) {
            isIntakeOn = !isIntakeOn;
            gamepad1.rumble(0.25, 0.25, 1);
            if (isIntakeOn){
                intake.intakeOn(intakePower);
            } else {
                intake.intakeOff();
            }
        }
        lastIntakeOn = triggerDown;

        intake.intakeServosOn(intakeServosPower);
        if (Drive.isTurning){
            drive.rotateToAngle(turningTo, 0.5, odometry.getHeading());
        } else {
            drive.mecanumDrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        }

        //NODOMETRY SETUP WITH GP2
        if (gamepad2.dpad_up){
            outtakeVelocity = outtakeVelocityCorner;
        }
        if (gamepad2.dpad_down){
            outtakeVelocity = outtakeVelocityDO;
        }
        outtake.setVelocity(outtakeVelocity);

        //TELEMETRY
        telemetry.addLine("julien and fuyuan write good code :)");
        telemetry.addLine("current outtake velocity:" + outtake.getVelocity());
        telemetry.addLine("current X: " + odometry.getX());
        telemetry.addLine("current Y: " + odometry.getY());
        telemetry.addLine("current heading: " + odometry.getHeading());
        telemetry.addLine("transfer ticks: " + transfer.getTicks());
        telemetry.addLine("former transfer ticks: " + transfer.getFormerTicks());
        telemetry.addLine("ticks error: " + transfer.ticksError());
//        telemetry.addGraph("heading:", odometry.getHeading());
//        telemetry.addGraph("target heading: ", odometry.getHiveBearingDegrees(odometry.getX(), odometry.getY(), aimedHiveX, aimedHiveY));
        telemetry.addLine("distance to hive (CM): " + odometry.getHiveDistance(odometry.getX(), odometry.getY(), aimedHiveX, aimedHiveY));
        telemetry.update();
    }

    public void pointAndShoot(){
        drive.killMotors();
        Drive.isTurning = true;
        turningTo = (odometry.getHiveBearingDegrees(odometry.getX(), odometry.getY(), aimedHiveX, aimedHiveY) + 180);
        outtake.setVelocity(outtakeVelocity); //put regression determined equation here
    }

}

