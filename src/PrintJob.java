
public class PrintJob {
    private int pages;
    private int copies;
    private boolean color;

    public PrintJob(int pages, int copies, boolean color){
        this.pages = pages;
        this.copies = copies;
        this.color=color;

    }

    public PrintJob(int pages) {
        this(pages, 1, false);
    }

    public int getCopies(){
        return copies;
    }

    public boolean setCopies(int n) {
    if(n<1 || n >100){
        return false;
    }
    copies = n;
    return true;
    }

    public int totalPages(){
        return pages*copies;

    }
    public int cost() {
        if(color){
            return totalPages() * 30;
        }else{
            return totalPages() * 10;
        }
    }
}
