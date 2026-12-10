//Notes------------------------------------------------------------------------------------------------------
//sets up the telemetry panel for the opmode
// Bot
//
//


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.host;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


//Panel----------------------------------------------------------------------------------------------------
public class panel {
    OpMode op;
    public panel(OpMode op){
        this.op = op;
    }

    //Telemetry--------------------------------------------------
    public void add_line(String line){
        op.telemetry.addLine(line);
    }

    public void add_data(String caption, Object data){
        op.telemetry.addData(caption, data);
    }

    public void update(){
        op.telemetry.update();
    }
}
