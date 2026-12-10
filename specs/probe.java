//Notes------------------------------------------------------------------------------------------------------
//detects which robot is plugged in


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.specs;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.HardwareDevice;


//Detection----------------------------------------------------------------------------------------------------
public class probe {
    //ForceBot--------------------------------------------------
    public static String force_bot = "";

    //DetectBot--------------------------------------------------
    public static bases detect(HardwareMap map){
        if (force_bot.equals("Foxbot")) {
            return models.foxbot();
        };

        //CheckForPinPoint&Outtake--------------------------------------------------
        if (has(map, "pinpoint") && has(map, "outtake")){
            return models.foxbot();
        };
        
        //FallBackBot--------------------------------------------------
        return models.foxbot(); //default fall back bot
    };

    //CheckForBot--------------------------------------------------
    private static boolean has(HardwareMap map, String name){
        return map.tryGet(HardwareDevice.class, name) != null;
    };
}
