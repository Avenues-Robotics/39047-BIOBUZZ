//Notes----------------------------------------------------------------------------------------------------
//transfer that stops on a full turn


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.specs.bases;
import org.firstinspires.ftc.teamcode.utils.tune;


//Relay----------------------------------------------------------------------------------------------------
public class relay {
    DcMotorEx motor;
    bases bot;
    private tune feedback;
    private boolean ending = false; //controller in charge
    private double target_ticks = 0; //tick to stop on
    private int former_ticks = 0;

    //Init--------------------------------------------------
    public relay(HardwareMap map, bases bot){
        //motor setup
        this.bot = bot;
        motor = map.get(DcMotorEx.class, bot.relay_motor);
        motor.setDirection(bot.relay_dir);
        motor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //pidf setup
        feedback = new tune(bot.relay_prop, bot.relay_inte, bot.relay_deri, bot.relay_feed);
        feedback.max = bot.relay_max_power; //cap at ending power
    }

    //Activate--------------------------------------------------
    public void activate(){
        ending = false;
        motor.setPower(bot.relay_power);
    }

    //StopAtTick--------------------------------------------------
    public void stop_at_tick(){
        //pick the nearest full turn
        if (!ending){
            int position = motor.getCurrentPosition();
            former_ticks = position;
            double remainder = position % bot.relay_ticks;

            if (remainder < 0){ //keep it positive
                remainder += bot.relay_ticks;
            }

            if (remainder <= bot.relay_tolerance){ //already at a full turn
                target_ticks = position - remainder;
            } else {
                target_ticks = position - remainder + bot.relay_ticks; //go to the next full turn
            }
            
            feedback.reset(); //fresh start
            ending = true;
        }
    }

    //Update--------------------------------------------------
    public void update(){
        if (ending){
            motor.setPower(feedback.update(target_ticks, motor.getCurrentPosition()));
        }
    }

    //Deactivate--------------------------------------------------
    public void deactivate(){
        ending = false;
        if (motor.getPower() != 0){
            former_ticks = motor.getCurrentPosition();
        }
        motor.setPower(0);
    }

    //Info--------------------------------------------------
    public boolean is_active(){
        return !ending && motor.getPower() > 0;
    }

    public int get_ticks(){
        return motor.getCurrentPosition();
    }

    public double get_former_ticks(){
        return former_ticks;
    }

    public double get_ticks_error(){
        return target_ticks - motor.getCurrentPosition();
    }
}