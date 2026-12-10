## overview

This File Structure of K!netics was created to be suitable to many bots. It has clear seperation between files, folders.

---

## features

This bot features active camera detection, field relative drive, pidf transfer, active telemetry field mapping, multi-bot support, and automations.

---

## structure

- specs
  - bases.java
    - list of settings every robot fills in
  - models.java
    - each robot's real numbers
  - probe.java
    - detects which robot is plugged in
  - field.java
    - hive spots and start position
- host
  - host.java
    - the teleop that runs everything
  - panel.java
    - telemetry and graphs
  - setup.java
    - builds every part for the robot
- units
  - count.java
    - counts balls inside the robot
  - drive.java
    - the four wheels
  - eject.java
    - the flywheel shooter
  - query.java
    - the intake
  - relay.java
    - the transfer to the flywheel
  - track.java
    - odometry for robot position
- utils
  - tune.java
    - pidf controller
  - maths.java
    - shared math
  - press.java
    - button presses
- logic
  - guide.java
    - drives to the nearest ball
  - parks.java
    - drives to a parking zone
  - power.java
    - picks flywheel speed from distance
  - target.java
    - turns to an angle or the hive
- auto
  - close.java
    - starts near the hive
  - leave.java
    - backup that just drives off
  - outer.java
    - starts far from the hive
- path
- nets
  - fiduc.java
    - reads apriltags
  - frame.java
    - opens the camera
  - infer.java
    - finds balls in the camera image
- tasks
  - speed.java
    - tunes the flywheel
  - turns.java
    - tests turning
  - view.java
    - shows what the camera sees
  - wheel.java
    - tests each wheel

---

## past code

### relay
    DcMotorEx relayMain;
    bases bot;
    private boolean ending = false; //true while the controller is in charge
    private double targetTicks = 0; //the tick to stop on
    private int formerTicks = 0;

    //Init--------------------------------------------------
    public relay(HardwareMap map, bases bot){
        this.bot = bot;
        relayMain = map.get(DcMotorEx.class, bot.relayMotor);
        relayMain.setDirection(bot.relayDir);
        relayMain.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        relayMain.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        relayMain.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    //On--------------------------------------------------
    public void on(){
        ending = false;
        relayMain.setPower(bot.relayPower);
    }

    //StopAtRound--------------------------------------------------
    public void stopAtRound(){
        if (!ending){
            int position = relayMain.getCurrentPosition();
            formerTicks = position;
            double remainder = position % bot.relayTicks; //how far past the last full turn
            if (remainder < 0) remainder += bot.relayTicks;
            if (remainder <= bot.relayTolerance){
                targetTicks = position - remainder;
            } else {
                targetTicks = position - remainder + bot.relayTicks; //go forward to the next full turn
            }
            ending = true;
        }
    }

    //Update--------------------------------------------------
    public void update(){
        if (ending){
            relayMain.setPower(holds.power(getTicksError(), bot.relayPr, bot.relayEp));
        }
    }

    //Off--------------------------------------------------
    public void activeOffline(){
        ending = false;
        if (relayMain.getPower() != 0){
            formerTicks = relayMain.getCurrentPosition();
        }
        relayMain.setPower(0);
    }

    //Info--------------------------------------------------
    public boolean isActive(){
        return !ending && relayMain.getPower() > 0;
    }

    public int getTicks(){
        return relayMain.getCurrentPosition();
    }

    public double getFormerTicks(){
        return formerTicks;
    }

    public double getTicksError(){
        return targetTicks - relayMain.getCurrentPosition();
    }