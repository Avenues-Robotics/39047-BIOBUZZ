//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Import----------------------------------------------------------------------------------------------------
import org.firstinspires.ftc.teamcode.specs.bases;


//Target----------------------------------------------------------------------------------------------------
public class target {
    drive wheels;
    bases bot;
    public double aim = 0;
    public double error = 0;
    public boolean isTurning = false;

    //Init--------------------------------------------------
    public target(drive wheels, bases bot){
        this.wheels = wheels;
        this.bot = bot;
    }

    //SetDirection--------------------------------------------------
    public void aimAt(double degrees){
        aim = wrap(degrees);
        isTurning = true;
    }

    public void aimBackAt(track odo, double pointX, double pointY){
        aimAt(odo.bearingTo(pointX, pointY) + 180);
    }

    //Update--------------------------------------------------
    public void update(double robotAngle){
        error = wrap(aim - robotAngle);
        if (!isTurning) return;

        if (Math.abs(error) > bot.aimTolerance){
            double power = holds.power(error, bot.aimPr, bot.aimSpeed);
            wheels.action(0, 0, -power);
        } else {
            isTurning = false;
            wheels.action(0, 0, 0);
        }
    }

    public boolean aimed(){
        return Math.abs(error) <= bot.aimTolerance;
    }

    //Cancel--------------------------------------------------
    public void cancel(){
        isTurning = false;
    }

    //Wrap--------------------------------------------------
    private double wrap(double degrees){
        while (degrees > 180)  degrees -= 360;
        while (degrees < -180) degrees += 360;
        return degrees;
    }
}
