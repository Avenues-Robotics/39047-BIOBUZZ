//Notes----------------------------------------------------------------------------------------------------
//pidf controller


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.utils;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.util.ElapsedTime;


//Tune----------------------------------------------------------------------------------------------------
public class tune {
    public double prop, inte, deri, feed;
    public double max = 1;
    private double error_sum = 0; //error over time for I
    private double previous_error = 0; //last error for D
    private ElapsedTime timer = new ElapsedTime();

    //Init--------------------------------------------------
    public tune(double prop, double inte, double deri, double feed){
        this.prop = prop;
        this.inte = inte;
        this.deri = deri;
        this.feed = feed;
    }

    //Update--------------------------------------------------
    public double update(double target, double current){
        double error = target - current;
        double dt = timer.seconds(); //time since last loop
        timer.reset();

        error_sum += error * dt;
        double change = dt > 0 ? (error - previous_error) / dt : 0;
        previous_error = error;

        //power capped at max
        double power = feed * target + prop * error + inte * error_sum + deri * change;
        return Math.max(-max, Math.min(max, power));
    }

    //Reset--------------------------------------------------
    public void reset(){
        error_sum = 0;
        previous_error = 0;
        timer.reset();
    }
}