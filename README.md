## overview

This File Structure of K!netics was created to be suitable to many bots. It has clear seperation between files, folders.

---

## structure

 - specs
  - bases.java
  - models.java
  - probe.java
  - field.java
 - host
  - host.java
  - panel.java
  - setup.java
 - units
  - count.java
   - Ball storage amount
  - drive.java
   - Driving action setup
  - eject.java
  - query.java
  - relay.java
  - track.java
 - utils
  - holds.java
  - maths.java
  - press.java
 - logic
  - guide.java
  - parks.java
  - power.java
  - target.java
 - auto
  - close.java
  - leave.java
  - outer.java
 - path
 - nets
  - fiduc.java
  - frame.java
  - infer.java
 - tasks
  - speed.java
  - turns.java
  - view.java
  - wheel.java

---

## past code

#### relay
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