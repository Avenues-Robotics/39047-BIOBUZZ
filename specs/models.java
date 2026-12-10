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
        bot.fL = "fL";  bot.fLDir  = DcMotorSimple.Direction.REVERSE;
        bot.fR = "fR";  bot.fRDir = DcMotorSimple.Direction.FORWARD;
        bot.bL = "bL";  bot.bLDir   = DcMotorSimple.Direction.FORWARD;
        bot.bR = "bR";  bot.bRDir  = DcMotorSimple.Direction.REVERSE;

        //Controller--------------------------------------------------
        bot.logo = RevHubOrientationOnRobot.LogoFacingDirection.RIGHT;
        bot.usb  = RevHubOrientationOnRobot.UsbFacingDirection.BACKWARD;

        //Query--------------------------------------------------
        bot.queryMotors = new String[]{"intake"};
        bot.queryServos = new String[]{"fLIntake", "fRIntake"};
        bot.queryServoDirs = new DcMotorSimple.Direction[]{DcMotorSimple.Direction.REVERSE, DcMotorSimple.Direction.FORWARD};
        bot.queryPower = 0.5;
        bot.queryServoPower = 0.3;

        //Relay--------------------------------------------------
        bot.relayMotor = "transfer";
        bot.relayDir = DcMotorSimple.Direction.FORWARD;
        bot.relayPower = 0.2;
        bot.relayTicks = 537.7;
        bot.relayProp = 0.005;
        bot.relayInte = 0;
        bot.relayDeri = 0;
        bot.relayFeed = 0;
        bot.relayEp = 0.5; //relay ending power
        bot.relayTolerance = 10;

        //Eject--------------------------------------------------
        bot.ejectMotor = "outtake";
        bot.ejectDir = DcMotorSimple.Direction.FORWARD;
        bot.ejectP = 270;  bot.ejectI = 0.1;  bot.ejectD = 0;  bot.ejectF = 13.2;
        bot.ejectNear = 1300;
        bot.ejectFar  = 1320;
        bot.ejectTolerance = 30;

        //Count--------------------------------------------------
        bot.countStart = 3;

        //Track--------------------------------------------------
        bot.trackName = "pinpoint";
        bot.podType = GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD;
        bot.podX = -10.6;
        bot.podY = -4.75;
        bot.podXDir = GoBildaPinpointDriver.EncoderDirection.FORWARD;
        bot.podYDir = GoBildaPinpointDriver.EncoderDirection.FORWARD;

        //Aim--------------------------------------------------
        bot.aimSpeed = 0.5;
        bot.aimTolerance = 3;
        bot.aimPr = 0.02;

        //Telemetry--------------------------------------------------
        bot.maxDots = 150;

        return bot;
    }
}