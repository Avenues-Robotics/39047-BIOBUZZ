//Notes----------------------------------------------------------------------------------------------------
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

        if (has(map, "pinpoint") && has(map, "outtake")){
            return models.foxbot();
        };
        
        return models.foxbot(); //default bot
    };

    //CheckForBot--------------------------------------------------
    private static boolean has(HardwareMap map, String name){
        return map.tryGet(HardwareDevice.class, name) != null;
    };
}
