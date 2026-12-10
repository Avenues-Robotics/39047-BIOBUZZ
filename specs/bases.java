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
    public String fL, fR, bL, bR;
    public DcMotorSimple.Direction fLDir, fRDir, bLDir, bRDir;

    //Controller--------------------------------------------------
    public RevHubOrientationOnRobot.LogoFacingDirection logo;
    public RevHubOrientationOnRobot.UsbFacingDirection usb;

    //Query--------------------------------------------------
    public String[] queryMotors = {};
    public String[] queryServos = {};
    public DcMotorSimple.Direction[] queryServoDirs = {};
    public double queryPower, queryServoPower;

    //Relay--------------------------------------------------
    public String relayMotor;
    public DcMotorSimple.Direction relayDir; //relay direction
    public double relayPower;
    public double relayTicks; //ticks in one full turn
    public double relayProp, relayInte, relayDeri, relayFeed;
    public double relayEp;
    public double relayTolerance;

    //Eject--------------------------------------------------
    public String ejectMotor;
    public DcMotorSimple.Direction ejectDir;
    public double ejectP, ejectI, ejectD, ejectF;
    public double ejectNear, ejectFar; //speeds for the two shooting spots
    public double ejectTolerance;

    //Track--------------------------------------------------
    public String trackName;
    public GoBildaPinpointDriver.GoBildaOdometryPods podType;
    public double podX, podY; //offsets of the pods from the robot center cm
    public GoBildaPinpointDriver.EncoderDirection podXDir, podYDir;

    //Count--------------------------------------------------
    public String[] countIn = {};
    public String[] countOut = {};
    public int countStart;

    //Aim--------------------------------------------------
    public double aimSpeed; //top speed when auto turning
    public double aimTolerance;
    public double aimPr;

    //Telemetry--------------------------------------------------
    public int maxDots;
}
