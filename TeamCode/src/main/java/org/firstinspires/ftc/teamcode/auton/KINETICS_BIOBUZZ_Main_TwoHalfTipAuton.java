package org.firstinspires.ftc.teamcode.auton;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.hardware.Transfer;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "2.5Tip", group = "Autonomous")
public class KINETICS_BIOBUZZ_Main_TwoHalfTipAuton extends LinearOpMode {

    private Follower follower;

    private Transfer transfer;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, -90);
    private final Pose toGarden = poseFactory.of(9.8024, 14.5412, -90);
    private final Pose intakeGarden = poseFactory.of(9.6333, 8.6852, -90);
    private final Pose shootOneStart = poseFactory.of(9.6333, 8.6852, -90);
    private final Pose shootOne = poseFactory.of(59.7892, 133.3738, 90);
    private final Pose shootOneControl1 = poseFactory.of(28.863, 135.3304, 0);
    private final Pose shootOneControl2 = poseFactory.of(57.4622, 88.1946, 0);
    private final Pose flowerOne = poseFactory.of(46.8899, 121.5674, 90);
    private final Pose flowerOneHalf = poseFactory.of(46.778, 129.3297, 90);
    private final Pose shootTwo = poseFactory.of(59.4893, 132.9758, 90);
    private final Pose shootTwoControl1 = poseFactory.of(55.1882, 109.9789, 0);
    private final Pose flowerTwoStart = poseFactory.of(59.4893, 132.9758, 90);
    private final Pose flowerTwo = poseFactory.of(12.2087, 45.2313, 180);
    private final Pose flowerTwoControl1 = poseFactory.of(16.6578, 71.0542, 0);
    private final Pose shootThreeStart = poseFactory.of(12.2087, 45.2313, 180);
    private final Pose shootThree = poseFactory.of(56.6464, 8.7785, 90);
    private final Pose park = poseFactory.of(9.4184, 103.6652, 90);
    private final Pose parkControl1 = poseFactory.of(15.4747, 47.8459, 0);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                follow(follower, toGarden()),
                follow(follower, intakeGarden()),
                follow(follower, shootOne()),
                shoot,
                follow(follower, flowerOne()),
                follow(follower, flowerOneHalf()),
                follow(follower, shootTwo()),
                shoot,
                follow(follower, flowerTwo()),
                follow(follower, shootThree()),
                shoot,
                follow(follower, park())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }
    Command shoot = instant(() -> transfer.transferOn(0.5));
    public Path toGarden() {
        return Paths.line(start, toGarden).linear(start, toGarden);
    }
    public void shoot(){
        transfer.transferOn(0.5);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        transfer.transferOff();
    }
    public Path intakeGarden() {
        return Paths.line(toGarden, intakeGarden).constant(intakeGarden);
    }

    public Path shootOne() {
        return Paths.curve(shootOneStart, shootOneControl1, shootOneControl2, shootOne).linear(shootOneStart, shootOne);
    }

    public Path flowerOne() {
        return Paths.line(shootOne, flowerOne).constant(flowerOne);
    }

    public Path flowerOneHalf() {
        return Paths.line(flowerOne, flowerOneHalf).constant(flowerOneHalf);
    }

    public Path shootTwo() {
        return Paths.curve(flowerOneHalf, shootTwoControl1, shootTwo).constant(shootTwo);
    }

    public Path flowerTwo() {
        return Paths.curve(flowerTwoStart, flowerTwoControl1, flowerTwo).linear(flowerTwoStart, flowerTwo);
    }

    public Path shootThree() {
        return Paths.line(shootThreeStart, shootThree).linear(shootThreeStart, shootThree);
    }

    public Path park() {
        return Paths.curve(shootThree, parkControl1, park).constant(park);
    }
}


