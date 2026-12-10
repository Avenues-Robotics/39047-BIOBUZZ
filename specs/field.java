//Notes------------------------------------------------------------------------------------------------------
//field positions, hive spots and the start pose


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.specs;


//Field----------------------------------------------------------------------------------------------------
public class field {
    //Hive--------------------------------------------------
    public static double hiveOrgX = 123;
    public static double hiveOrgY = -127;
    public static double hiveMirX = 123;
    public static double hiveMirY = -127; //remember to configure🚨🚨🚨

    //Start--------------------------------------------------
    public static double startX = 0;
    public static double startY = 0.01;
    public static double startHeading = 90;

    //Live--------------------------------------------------
    public static double aimedHiveX = hiveOrgX;
    public static double aimedHiveY = hiveOrgY;

    public static void pickHive(double robotY){
        if (robotY > 0){
            aimedHiveX = hiveOrgX;
            aimedHiveY = hiveOrgY;
        } else {
            aimedHiveX = hiveMirX;
            aimedHiveY = hiveMirY;
        }
    }
}
