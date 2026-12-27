

public class Main {
    public static void main( String[] args){
        PrintJob job = new PrintJob(4, 3, false);

        System.out.println(job.totalPages());
        System.out.println(job.cost());
        System.out.println(job.setCopies(0));
        System.out.println(job.getCopies());
    }
}