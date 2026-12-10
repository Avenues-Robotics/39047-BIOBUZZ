//Notes------------------------------------------------------------------------------------------------------
//the transfer that carries balls to the flywheel, stops on a full turn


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
    DcMotorEx relayMain;
    bases bot;
    private tune feedback;
    private boolean ending = false; //true while the controller is in charge
    private double targetTicks = 0; //the tick to stop on
    private int formerTicks = 0;

    //Init--------------------------------------------------
    public relay(HardwareMap map, bases bot){
        //bot setup
        this.bot = bot;
        relayMain = map.get(DcMotorEx.class, bot.relayMotor);
        relayMain.setDirection(bot.relayDir);
        relayMain.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        relayMain.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        relayMain.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        //pidf setup
        feedback = new tune(bot.relayProp, bot.relayInte, bot.relayDeri, bot.relayFeed);
        feedback.max = bot.relayEp; //never more than the ending power
    }

    //Active--------------------------------------------------
    public void active(){
        ending = false;
        relayMain.setPower(bot.relayPower);
    }

    //StopAtTick--------------------------------------------------
    public void stopAtTick(){
        //if its stopped, set the target tick to the nearest full turn
        if (!ending){
            //get current position and error setup
            int position = relayMain.getCurrentPosition();
            formerTicks = position;
            double remainder = position % bot.relayTicks;

            //find the nearest full turn
            if (remainder < 0){ //if negative, make it positive
                remainder += bot.relayTicks;
            }

            if (remainder <= bot.relayTolerance){ //already at a full turn
                targetTicks = position - remainder;
            } else {
                targetTicks = position - remainder + bot.relayTicks; //go forward to the next full turn
            }
            
            //ending setup
            feedback.reset(); //new start after stop
            ending = true;
        }
    }

    //Update--------------------------------------------------
    public void update(){
        if (ending){
            relayMain.setPower(feedback.update(targetTicks, relayMain.getCurrentPosition()));
        }
    }

    //Deactive--------------------------------------------------
    public void deactive(){
        ending = false;
        if (relayMain.getPower() != 0){
            formerTicks = relayMain.getCurrentPosition();
        }
        relayMain.setPower(0);
    }

    //Info--------------------------------------------------
    public boolean isActive(){
        return !ending && relayMain.getPower() > 0;
    }

    public int getTicks(){
        return relayMain.getCurrentPosition();
    }

    public double getFormerTicks(){
        return formerTicks;
    }

    public double getTicksError(){
        return targetTicks - relayMain.getCurrentPosition();
    }
}