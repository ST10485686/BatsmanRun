abstract class Cricket implements ICricket {
    protected String batsmanName;
    protected String stadiumName;
    protected int totalRuns;


    public Cricket(String batsmanName, String stadiumName, int totalRuns) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.totalRuns = totalRuns;



    }


    public String getBatsmanName() {
        return batsmanName;
    }

    public String getStadiumName() {
        return stadiumName;
    }

    public int getTotalRuns() {
        return totalRuns;
    }
}



public class CricketApp {

    public static void main(String[] args) {

        Cricket match = new CricketMatch("Jacquess", "Wanderers", 5000);

      System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("****************************");
        System.out.println("BATMAN: " + match.getBatsmanName());
        System.out.println("STADIUM: " + match.getStadiumName());
        System.out.println("TOTAL RUNS SCORED: " + match.getTotalRuns());
    }
}
