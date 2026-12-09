//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.specs.bases;


//Relay----------------------------------------------------------------------------------------------------
public class relay {
    DcMotorEx relayMain;
    bases bot;
    private boolean ending = false; //true while the controller is in charge
    private double targetTicks = 0; //the tick we want to stop on
    private int formerTicks = 0;

    //Init--------------------------------------------------
    public relay(HardwareMap map, bases bot){
        this.bot = bot;
        relayMain = map.get(DcMotorEx.class, bot.relayMotor);
        relayMain.setDirection(bot.relayDir);
        relayMain.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        relayMain.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        relayMain.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    //On--------------------------------------------------
    public void on(){
        ending = false;
        relayMain.setPower(bot.relayPower);
    }

    //StopAtRound--------------------------------------------------
    public void stopAtRound(){
        if (!ending){
            int position = relayMain.getCurrentPosition();
            formerTicks = position;
            double remainder = position % bot.relayTicks; //how far past the last full turn
            if (remainder < 0) remainder += bot.relayTicks;
            if (remainder <= bot.relayTolerance){
                targetTicks = position - remainder;
            } else {
                targetTicks = position - remainder + bot.relayTicks; //go forward to the next full turn
            }
            ending = true;
        }
    }

    //Update--------------------------------------------------
    public void update(){
        if (ending){
            relayMain.setPower(holds.power(ticksError(), bot.relayPr, bot.relayEp));
        }
    }

    //Off--------------------------------------------------
    public void off(){
        ending = false;
        if (relayMain.getPower() != 0){
            formerTicks = relayMain.getCurrentPosition();
        }
        relayMain.setPower(0);
    }

    //Info--------------------------------------------------
    public boolean isOn(){
        return !ending && relayMain.getPower() > 0;
    }

    public int getTicks(){
        return relayMain.getCurrentPosition();
    }

    public double getFormerTicks(){
        return formerTicks;
    }

    public double ticksError(){
        return targetTicks - relayMain.getCurrentPosition();
    }
}
