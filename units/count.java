//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.units;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.teamcode.specs.bases;


//Count----------------------------------------------------------------------------------------------------
public class count {
    DigitalChannel[] inSensors;
    DigitalChannel[] outSensors;
    boolean[] inLast;
    boolean[] outLast;
    public int balls;

    //Init--------------------------------------------------
    public count(HardwareMap map, bases bot){
        balls = bot.countStart;
        inSensors = sensors(map, bot.countIn);
        outSensors = sensors(map, bot.countOut);
        inLast = new boolean[inSensors.length];
        outLast = new boolean[outSensors.length];
    }

    private DigitalChannel[] sensors(HardwareMap map, String[] names){
        DigitalChannel[] list = new DigitalChannel[names.length];
        for (int i = 0; i < names.length; i++){
            list[i] = map.get(DigitalChannel.class, names[i]);
            list[i].setMode(DigitalChannel.Mode.INPUT);
        }
        return list;
    }

    //Update--------------------------------------------------
    public void update(){
        balls += newBalls(inSensors, inLast);
        balls -= newBalls(outSensors, outLast);
        if (balls < 0) balls = 0;
    }

    private int newBalls(DigitalChannel[] list, boolean[] last){
        int found = 0;
        for (int i = 0; i < list.length; i++){
            boolean seen = list[i].getState();
            if (seen && !last[i]) found += 1;
            last[i] = seen;
        }
        return found;
    }
}
