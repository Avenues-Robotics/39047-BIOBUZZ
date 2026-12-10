//Notes----------------------------------------------------------------------------------------------------
//hive spots and start pose


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.specs;


//Field----------------------------------------------------------------------------------------------------
public class field {
    //Size--------------------------------------------------
    public static double field_size = 366; //field width in cm

    //Hive--------------------------------------------------
    public static double hive_original_x = 123;
    public static double hive_original_y = -127;
    public static double hive_mirror_x = 123;
    public static double hive_mirror_y = -127; //remember to configure🚨🚨🚨

    //Start--------------------------------------------------
    public static double start_x = 0;
    public static double start_y = 0.01;
    public static double start_heading = 90;

    //Live--------------------------------------------------
    public static double aimed_hive_x = hive_original_x;
    public static double aimed_hive_y = hive_original_y;

    public static void pick_hive(double robot_y){
        if (robot_y > 0){
            aimed_hive_x = hive_original_x;
            aimed_hive_y = hive_original_y;
        } else {
            aimed_hive_x = hive_mirror_x;
            aimed_hive_y = hive_mirror_y;
        }
    }
}
