//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.host;


//State----------------------------------------------------------------------------------------------------
public class state {
    //Hive--------------------------------------------------
    public static double hiveOgX = 123;
    public static double hiveOgY = -127;
    public static double hiveInX = 123;
    public static double hiveInY = -127; //remember to configure!!!

    //Start--------------------------------------------------
    public static double startX = 0;
    public static double startY = 0.01;
    public static double startHeading = 90;

    //Live--------------------------------------------------
    public static double aimedHiveX = hiveOgX;
    public static double aimedHiveY = hiveOgY;

    public static void pickHive(double robotY){
        if (robotY > 0){
            aimedHiveX = hiveOgX;
            aimedHiveY = hiveOgY;
        } else {
            aimedHiveX = hiveInX;
            aimedHiveY = hiveInY;
        }
    }
}
