public class StageSlot {
    private String act;
    private int start;
    private int duration;

    public StageSlot (String act, int start, int duration){
        if(start < 0 || start > 719 || duration < 1 || start + duration > 720){
            throw new IllegalArgumentException("Invalid time or duration");
        }

        this.act = act;
        this.start = start;
        this.duration = duration;
    }

    public int getStart(){
        return start;
    }

    public int getEnd(){
        return start + duration;
    }
    public boolean overlaps(StageSlot other){
        return this.start < other.getEnd()
                && other.getStart() < this.getEnd();
    }

    @Override
    public String toString(){
        return act + " ( " + start + "-" + getEnd() + ")";
    }
}
