//Notes----------------------------------------------------------------------------------------------------
//trading view style telemetry that host fills with values


//Package----------------------------------------------------------------------------------------------------
package org.firstinspires.ftc.teamcode.host;


//Import----------------------------------------------------------------------------------------------------
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.Telemetry;
import java.util.ArrayList;
import java.util.HashMap;


//Panel----------------------------------------------------------------------------------------------------
public class panel {
    Telemetry telemetry;
    ElapsedTime clock = new ElapsedTime();
    ElapsedTime loop_clock = new ElapsedTime();
    HashMap<String, ArrayList<Double>> history = new HashMap<>();
    HashMap<String, Double> last_sample = new HashMap<>();
    double loop_hz = 0;

    public int width = 44; //characters per line
    public int history_size = 32; //points kept per value
    public double sample_seconds = 0.25; //time between points
    public int spark_size = 12;
    public int chart_rows = 6;
    public int gauge_size = 20;
    public int map_columns = 31;
    public int map_rows = 11;
    String levels = "▁▂▃▄▅▆▇█";

    //Init--------------------------------------------------
    public panel(OpMode op){
        telemetry = op.telemetry;
        telemetry.setDisplayFormat(Telemetry.DisplayFormat.MONOSPACE);
        clock.reset();
        loop_clock.reset();
    }

    //Header--------------------------------------------------
    public void header(String name, String mode){
        loop_hz = 0.8 * loop_hz + 0.2 * (1 / Math.max(loop_clock.seconds(), 0.001));
        loop_clock.reset();
        int seconds = (int) clock.seconds();
        String left = " " + name.toUpperCase() + " · " + mode.toUpperCase();
        String right = String.format("T+%02d:%02d  ● LIVE ", seconds / 60, seconds % 60);
        telemetry.addLine("┌" + repeat("─", width - 2) + "┐");
        telemetry.addLine("│" + spread(left, right, width - 2) + "│");
        telemetry.addLine("└" + repeat("─", width - 2) + "┘");
    }

    //Section--------------------------------------------------
    public void section(String name){
        telemetry.addLine("");
        telemetry.addLine(" " + name.toUpperCase());
        telemetry.addLine(repeat("─", width));
    }

    public void columns(){
        telemetry.addLine(String.format(" %-9s %9s %8s  %s", "SYMBOL", "LAST", "CHG", "TREND"));
    }

    //Ticker--------------------------------------------------
    public void ticker(String key, double value){
        ArrayList<Double> list = record(key, value);
        double change = list.size() > 1 ? value - list.get(list.size() - 2) : 0;
        String sign = change > 0.05 ? "▲" : change < -0.05 ? "▼" : "■";
        telemetry.addLine(String.format(" %-9s %9.1f %s%7.1f  %s", key.toUpperCase(), clean(value), sign, Math.abs(change), spark(list)));
    }

    //Target--------------------------------------------------
    public void target(String key, double value, double goal){
        ArrayList<Double> list = record(key, value);
        double gap = value - goal;
        String sign = Math.abs(gap) <= 0.02 * Math.max(1, Math.abs(goal)) ? "●" : gap > 0 ? "▲" : "▼";
        telemetry.addLine(String.format(" %-9s %9.1f %s%7.1f  %s", key.toUpperCase(), clean(value), sign, Math.abs(gap), spark(list)));
    }

    //Gauge--------------------------------------------------
    public void gauge(String key, double value, double max, String unit){
        double ratio = max == 0 ? 0 : Math.max(0, Math.min(1, value / max));
        int filled = (int) Math.round(ratio * gauge_size);
        String fill = repeat("█", filled) + repeat("░", gauge_size - filled);
        telemetry.addLine(String.format(" %-9s %s %5.1f%s", key.toUpperCase(), fill, value, unit));
    }

    public void count(String key, int value, int max){
        StringBuilder dots = new StringBuilder();
        for (int i = 0; i < max; i++) dots.append(i < value ? "● " : "○ ");
        telemetry.addLine(String.format(" %-9s %s %d/%d", key.toUpperCase(), dots, value, max));
    }

    //Chart--------------------------------------------------
    public void chart(String key, double goal){
        ArrayList<Double> list = history.get(key);
        if (list == null || list.isEmpty()) return;
        double low = goal, high = goal;
        for (double v : list){
            low = Math.min(low, v);
            high = Math.max(high, v);
        }
        double range = Math.max(high - low, 0.0001);
        int goal_row = (int) Math.round((goal - low) / range * (chart_rows - 1)) + 1;

        telemetry.addLine(" " + key.toUpperCase() + " · last " + (int) (history_size * sample_seconds) + "s");
        for (int row = chart_rows; row >= 1; row--){
            StringBuilder line = new StringBuilder(" ");
            for (int i = 0; i < history_size; i++){
                if (i >= list.size()){
                    line.append(row == goal_row ? "┄" : " ");
                    continue;
                }
                double level = (list.get(i) - low) / range * (chart_rows - 1) + 1;
                if (level >= row) line.append("█");
                else if (level >= row - 0.5) line.append("▄");
                else line.append(row == goal_row ? "┄" : " ");
            }
            double label = low + (row - 1) * range / (chart_rows - 1);
            String tag = row == goal_row ? "◀" : " ";
            telemetry.addLine(line + " │" + tag + String.format("%.0f", label));
        }
        telemetry.addLine(" " + repeat("─", history_size) + " ┘");
        telemetry.addLine(spread(" -" + (int) (history_size * sample_seconds) + "s", "now", history_size + 1));
    }

    //Map--------------------------------------------------
    public void map(double field_size, double robot_x, double robot_y, double heading, double hive_x, double hive_y){
        char[][] grid = new char[map_rows][map_columns];
        for (char[] line : grid) java.util.Arrays.fill(line, '·');

        place(grid, field_size, hive_x, hive_y, '◆');
        place(grid, field_size, robot_x, robot_y, arrow(heading));

        telemetry.addLine(" ┌" + repeat("─", map_columns) + "┐");
        for (char[] line : grid) telemetry.addLine(" │" + new String(line) + "│");
        telemetry.addLine(" └" + repeat("─", map_columns) + "┘");
        telemetry.addLine(String.format(" %s robot  ◆ hive  x%5.0f y%5.0f", arrow(heading), robot_x, robot_y));
    }

    private void place(char[][] grid, double field_size, double x, double y, char mark){
        double half = field_size / 2;
        int column = (int) Math.round((x + half) / field_size * (map_columns - 1));
        int line = (map_rows - 1) - (int) Math.round((y + half) / field_size * (map_rows - 1));
        if (column >= 0 && column < map_columns && line >= 0 && line < map_rows){
            grid[line][column] = mark;
        }
    }

    private char arrow(double heading){
        double angle = ((heading % 360) + 360) % 360;
        if (angle < 45 || angle >= 315) return '►';
        if (angle < 135) return '▲';
        if (angle < 225) return '◄';
        return '▼';
    }

    //Footer--------------------------------------------------
    public void footer(String note){
        telemetry.addLine("");
        telemetry.addLine(repeat("─", width));
        telemetry.addLine(spread(" " + note, String.format("%3.0f Hz ", loop_hz), width));
    }

    //Send--------------------------------------------------
    public void update(){
        telemetry.update();
    }

    //History--------------------------------------------------
    private ArrayList<Double> record(String key, double value){
        ArrayList<Double> list = history.get(key);
        if (list == null){
            list = new ArrayList<>();
            history.put(key, list);
        }
        Double last = last_sample.get(key);
        if (last == null || clock.seconds() - last >= sample_seconds){
            list.add(value);
            last_sample.put(key, clock.seconds());
        } else {
            list.set(list.size() - 1, value); //same point until the next sample
        }
        while (list.size() > history_size) list.remove(0);
        return list;
    }

    private String spark(ArrayList<Double> list){
        int start = Math.max(0, list.size() - spark_size);
        double low = list.get(start), high = list.get(start);
        for (int i = start; i < list.size(); i++){
            low = Math.min(low, list.get(i));
            high = Math.max(high, list.get(i));
        }
        double range = high - low;
        StringBuilder out = new StringBuilder();
        if (range < 0.05) return repeat("─", list.size() - start); //flat line
        for (int i = start; i < list.size(); i++){
            int index = (int) Math.round((list.get(i) - low) / range * (levels.length() - 1));
            out.append(levels.charAt(index));
        }
        return out.toString();
    }

    //Text--------------------------------------------------
    private double clean(double value){
        return Math.abs(value) < 0.05 ? 0 : value; //no -0.0
    }

    private String spread(String left, String right, int size){
        return left + repeat(" ", Math.max(1, size - left.length() - right.length())) + right;
    }

    private String repeat(String text, int count){
        StringBuilder out = new StringBuilder();
        for (int i = 0; i < count; i++) out.append(text);
        return out.toString();
    }
}
