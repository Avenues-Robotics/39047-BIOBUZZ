//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.specs.bases;


//Track----------------------------------------------------------------------------------------------------
public class track {
    GoBildaPinpointDriver pinpoint;
    Pose2D pose = new Pose2D(DistanceUnit.CM, 0, 0, AngleUnit.DEGREES, 0);

    //Init--------------------------------------------------
    public track(HardwareMap map, bases bot){
        pinpoint = map.get(GoBildaPinpointDriver.class, bot.trackName);
        pinpoint.setOffsets(bot.podX, bot.podY, DistanceUnit.CM);
        pinpoint.setEncoderResolution(bot.podType);
        pinpoint.setEncoderDirections(bot.podXDir, bot.podYDir);
        pinpoint.resetPosAndIMU();
    }

    //Start--------------------------------------------------
    public void setStart(double x, double y, double heading){
        pinpoint.setPosition(new Pose2D(DistanceUnit.CM, x, y, AngleUnit.DEGREES, heading));
    }

    //Update--------------------------------------------------
    public void update(){
        pinpoint.update();
        pose = pinpoint.getPosition();
    }

    //Pose--------------------------------------------------
    public double x(){
        return pose.getX(DistanceUnit.CM);
    }

    public double y(){
        return pose.getY(DistanceUnit.CM);
    }

    public double heading(){
        return pose.getHeading(AngleUnit.DEGREES);
    }

    //Math--------------------------------------------------
    public double distanceTo(double pointX, double pointY){
        return Math.hypot(pointX - x(), pointY - y());
    }

    public double bearingTo(double pointX, double pointY){
        return Math.toDegrees(Math.atan2(pointY - y(), pointX - x()));
    }
}
