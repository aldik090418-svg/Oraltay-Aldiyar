public class RidePass {
    private int rides;
    private int id;
    private static int issuedCount = 0;
    public RidePass(int rides){
        this.rides = rides;
        issuedCount++;
        this.id=issuedCount;
    }

    public static int getIssuedcount(){
        return issuedCount;
    }
    public int getId(){
        return id;
    }
    public int getRemaining(){
        return rides;
    }
    public boolean board(int riders){
        if(riders <1 || riders > rides){
            return false;
        }
        rides -=riders;
        return true;
    }
    public boolean board(){
        return board(1);
    }
}
