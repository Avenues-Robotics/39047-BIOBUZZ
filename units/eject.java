//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.specs.bases;


//Eject----------------------------------------------------------------------------------------------------
public class eject {
    DcMotorEx ejectMain;
    bases bot;
    public double target = 0;

    //Init--------------------------------------------------
    public eject(HardwareMap map, bases bot){
        this.bot = bot;
        ejectMain = map.get(DcMotorEx.class, bot.ejectMotor);
        ejectMain.setDirection(bot.ejectDir);
        ejectMain.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        setPIDF();
    }

    //PIDF--------------------------------------------------
    public void setPIDF(){
        ejectMain.setVelocityPIDFCoefficients(bot.ejectP, bot.ejectI, bot.ejectD, bot.ejectF);
    }

    //Speed--------------------------------------------------
    public void spin(double velocity){
        target = velocity;
        ejectMain.setVelocity(velocity);
    }

    public void off(){
        spin(0);
    }

    //Info--------------------------------------------------
    public double getVelocity(){
        return ejectMain.getVelocity();
    }

    public boolean ready(){
        return target > 0 && Math.abs(target - getVelocity()) < bot.ejectTolerance;
    }
}
