//Notes------------------------------------------------------------------------------------------------------
// finds which robot this is and builds every unit for it


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.host;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.specs.bases;
import org.firstinspires.ftc.teamcode.specs.probe;
import org.firstinspires.ftc.teamcode.units.*;
import org.firstinspires.ftc.teamcode.logic.*;


//Setup----------------------------------------------------------------------------------------------------
public class setup {
    public bases bot;
    public drive wheels;
    public query intake;
    public relay transfer;
    public eject shooter;
    public track odometry;
    public count balls;
    public target aim;

    //Init--------------------------------------------------
    public setup(HardwareMap map){
        bot = probe.detect(map);
        wheels = new drive(map, bot);
        intake = new query(map, bot);
        transfer = new relay(map, bot);
        shooter = new eject(map, bot);
        odometry = new track(map, bot);
        balls = new count(map, bot);
        aim = new target(wheels, bot);
    }
}
