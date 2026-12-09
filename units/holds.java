//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Holds----------------------------------------------------------------------------------------------------
public class holds {

    //Power--------------------------------------------------
    public static double power(double error, double powerRatio, double endingPower){
        double power = error * powerRatio; //power decider
        if (power > endingPower){ //never more than endingPower forward
            power = endingPower;
        }
        if (power < -endingPower){ //never more than endingPower backward
            power = -endingPower;
        }
        return power;
    }
}
