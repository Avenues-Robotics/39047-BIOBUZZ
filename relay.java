//Import----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.logger.java.Configurable;

@Configurable
public class Transfer {
    DcMotorEx transferMain;
    public static double ticksRound = 537.7; //5204 Series Yellow Jacket Planetary Gear Motor (19.2:1 Ratio, 80mm Length 8mm REX® Shaft, 312 RPM, 3.3 - 5V Encoder)
    public static double ticksTolerance = 15; //this close to a full turn already counts as on it
    public static double powerRatio = 0.005; //proportional gain, power per tick of error. needs tuning
    public static double endingPower = 0.5; //I just like 0.5
    public boolean ending = false; //true while the controller is in charge
    public double targetTicks = 0; //the tick we want to stop on
    public int formerTicks = 0;

    public Transfer(HardwareMap hardwareMap){
        transferMain = hardwareMap.get(DcMotorEx.class, "transfer");

        transferMain.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        transferMain.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        transferMain.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }
    public void transferOn(double transferPower){
        ending = false;
        transferMain.setPower(transferPower);
    }

    public void stopAtRound(){
        if (!ending){
            int position = transferMain.getCurrentPosition();
            formerTicks = position;
            double remainder = position % ticksRound; //how far past the last full turn
            if (remainder <= ticksTolerance){
                targetTicks = position - remainder;
            } else {
                targetTicks = position - remainder + ticksRound; //go forward to the next full turn
            }
            ending = true;
        }
    }

    public void transferUpdate(){
        if (ending){
            double error = ticksError();
            double power = error * powerRatio; //power decider
            if (power > endingPower){ //never more than endingPower forward
                power = endingPower;
            }
            if (power < -endingPower){ //never more than endingPower backward
                power = -endingPower;
            }
            transferMain.setPower(power); //positive goes forward, negative goes backward
        }
    }

    public void transferOff(){
        ending = false;
        if (transferMain.getPower() != 0){
            formerTicks = transferMain.getCurrentPosition();
        }
        transferMain.setPower(0);
    }

    public boolean isTransferOn(){
        if (!ending && transferMain.getPower() > 0){
            return true;
        } else {
            return false;
        }
    }

    public int getTicks(){
        return transferMain.getCurrentPosition();
    }

    public double getFormerTicks(){
        return formerTicks;
    }

    public double ticksError(){
        return targetTicks - transferMain.getCurrentPosition();
    }
}