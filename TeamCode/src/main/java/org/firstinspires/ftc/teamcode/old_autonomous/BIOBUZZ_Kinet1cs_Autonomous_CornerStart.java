package org.firstinspires.ftc.teamcode.old_autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.hardware.Intake;
import org.firstinspires.ftc.teamcode.hardware.Outtake;
import org.firstinspires.ftc.teamcode.hardware.Transfer;
import org.firstinspires.ftc.teamcode.logger.java.Configurable;

@Configurable
@Disabled
@Autonomous(name = "Foxbot Kinet1cs Autonomus Corner Start", group = "Robot")
public class BIOBUZZ_Kinet1cs_Autonomous_CornerStart extends LinearOpMode{

    // declaring the motors as variables?
    DcMotor fL;
    DcMotor fR;
    DcMotor bL;
    DcMotor bR;
    Transfer transfer;
    Outtake outtake;
    Intake intake;
    public static int driveOffset = 16;
    public static double rotateOffset = 10.22;
    public static int driveDistance = 95; //cm
    public static double driveSpeed = 0.3;
    public static double rotateSpeed = 0.3;

    @Override
    public void runOpMode() {
        transfer = new Transfer(hardwareMap);
        intake = new Intake(hardwareMap);
        outtake = new Outtake(hardwareMap);
        // Create two DcMotor OBJECTS connected to the motors on
        // the robot named fL and fR

        fL = hardwareMap.get(DcMotor.class, "fL");
        fR = hardwareMap.get(DcMotor.class, "fR");
        bL = hardwareMap.get(DcMotor.class, "bL");
        bR = hardwareMap.get(DcMotor.class, "bR");

        // Sets direction for the motors to move.
        fL.setDirection(DcMotor.Direction.REVERSE);
        fR.setDirection(DcMotor.Direction.FORWARD);
        bL.setDirection(DcMotor.Direction.FORWARD);
        bR.setDirection(DcMotor.Direction.REVERSE);


        // Turns motors into an on state to be modified
        fL.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        fR.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        bL.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        bR.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        fL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bL.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bR.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        // Ensures that nothing runs without hte robot being started
        waitForStart();

        //STUFF TO DO
        outtake.setPIDFCoefficients();
        outtake.setVelocity(1300);
        drive(0.5, -42);
        strafe(0, 0.5, 120);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        drive(0.4, 65);
        intake.intakeOn(1);
        transfer.transferOn(1);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        transfer.transferOff();
        strafe(1, 0.5, 85);
        drive(0.5, -155);
        strafe(1, 0.5, 50);
        drive(0.5, -75);
        strafe(0, 0.5, 10);

    }

    public void drive(double speed, int ticks){
        ticks = ticks * driveOffset;
        // makes this only run if the robot is in run mode
        if (opModeIsActive()) {

            // resets sensors to ensure they don't mess up
            fL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            fR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            bL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            bR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

            // sets targets for where motors will move
            fL.setTargetPosition(ticks);
            fR.setTargetPosition(ticks);
            bL.setTargetPosition(ticks);
            bR.setTargetPosition(ticks);

            // runs the motors and makes them start moving
            fL.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            fR.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            bL.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            bR.setMode(DcMotor.RunMode.RUN_TO_POSITION);

            // sets speed of motors
            fL.setPower(speed);
            fR.setPower(speed);
            bL.setPower(speed);
            bR.setPower(speed);

            // checks if motors are running and keeps it in a loop
            while (opModeIsActive() &&
                    (fL.isBusy() && fR.isBusy())) {

                // notifies user that motors are urnning
                telemetry.addData("Running to", "Left: " + ticks + " | Right: " + ticks);
                telemetry.addData("Current pos", "Left: " + fL.getCurrentPosition() + " | Right: " + fR.getCurrentPosition());
                telemetry.update();
            }

            // sets power of motors after they are done running
            fL.setPower(0);
            fR.setPower(0);
            bL.setPower(0);
            bR.setPower(0);

            // displays current position to user
            telemetry.addData("Running to", "Left: " + ticks + " | Right: " + ticks);
            telemetry.addData("Current pos", "Left: " + fL.getCurrentPosition() + " | Right: " + fR.getCurrentPosition());
            telemetry.update();

        }
    }
    public void rotate(double speed, double degrees){
        // makes this only run if the robot is in run mode
        if (opModeIsActive()) {
            int ticks = (int) (degrees * rotateOffset * -1);

            // resets sensors to ensure they don't mess up
            fL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            fR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            bL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            bR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

            // sets targets for where motors will move
            if (degrees > 0) {
                fL.setTargetPosition(ticks);
                fR.setTargetPosition(-1 * ticks);
                bL.setTargetPosition(ticks);
                bR.setTargetPosition(-1 * ticks);
            } else {
                fL.setTargetPosition(ticks);
                fR.setTargetPosition(-1 *ticks);
                bL.setTargetPosition(ticks);
                bR.setTargetPosition(-1 *ticks);
            }
            // runs the motors and makes them start moving
            fL.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            fR.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            bL.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            bR.setMode(DcMotor.RunMode.RUN_TO_POSITION);

            // sets speed of motors
            fL.setPower(speed);
            fR.setPower(speed);
            bL.setPower(speed);
            bR.setPower(speed);

            // checks if motors are running and keeps it in a loop
            while (opModeIsActive() &&
                    (fL.isBusy() && fR.isBusy())) {

                // notifies user that motors are urnning
                telemetry.addData("Running to", "Left: " + ticks + " | Right: " + ticks);
                telemetry.addData("Current pos", "Left: " + fL.getCurrentPosition() + " | Right: " + fR.getCurrentPosition());
                telemetry.update();
            }

            // sets power of motors after they are done running
            fL.setPower(0);
            fR.setPower(0);
            bL.setPower(0);
            bR.setPower(0);

            // displays current position to user
            telemetry.addData("Running to", "Left: " + ticks + " | Right: " + ticks);
            telemetry.addData("Current pos", "Left: " + fL.getCurrentPosition() + " | Right: " + fR.getCurrentPosition());
            telemetry.update();

        }
    }
    public void strafe(int direction, double speed, int ticks){ //0 = left, 1 = right
        if (opModeIsActive()) {
            ticks = ticks * driveOffset;
            // resets sensors to ensure they don't mess up
            fL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            bL.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            fR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            bR.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);


            // sets targets for where motors will move
            if (direction == 0){
                fL.setTargetPosition(-1 * ticks);
                bL.setTargetPosition(ticks);
                fR.setTargetPosition(ticks);
                bR.setTargetPosition(-1 * ticks);
            } else {
                fL.setTargetPosition(ticks);
                bL.setTargetPosition(-1 * ticks);
                fR.setTargetPosition(-1 * ticks);
                bR.setTargetPosition(ticks);
            }


            // runs the motors and makes them start moving
            fL.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            bL.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            fR.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            bR.setMode(DcMotor.RunMode.RUN_TO_POSITION);

            // sets speed of motors
            fL.setPower(speed);
            bL.setPower(speed);
            fR.setPower(speed);
            bR.setPower(speed);

            // checks if motors are running and keeps it in a loop
            while (opModeIsActive() &&
                    (fL.isBusy() && fR.isBusy())) {
                telemetry.addLine("motorsbusy");
                // notifies user that motors are urnning
            }

            // sets power of motors after they are done running
            fL.setPower(0);
            bL.setPower(0);
            fR.setPower(0);
            bR.setPower(0);

            // displays current position to user
            telemetry.update();

        }
    }
}
