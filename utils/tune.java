//Notes------------------------------------------------------------------------------------------------------
//pidf controller


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.utils;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.util.ElapsedTime;


//Pidf----------------------------------------------------------------------------------------------------
public class tune {
    public double prop, inte, deri, feed;
    public double max = 1; //max power
    private double error_sum = 0; //error added up over time (for I)
    private double previous_error = 0; //error last loop (for D)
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
        //setup
        double error = target - current;
        double dt = timer.seconds(); //time elapsed
        timer.reset();

        //pidf
        error_sum += error * dt;
        double change = dt > 0 ? (error - previous_error) / dt : 0;
        previous_error = error;

        //get the power and limit it to the max
        double power = feed * target + prop * error + inte * error_sum + deri * change;
        return Math.max(-max, Math.min(max, power)); //limit the power to the max
    }

    //Reset--------------------------------------------------
    public void reset(){
        error_sum = 0;
        previous_error = 0;
        timer.reset();
    }
}