public class CricketMatch extends Cricket {


    public CricketMatch(String batsmanName, String stadiumName, int totalRuns) {
        super(batsmanName, stadiumName, totalRuns);
    }


    @Override
    public String getBatsman() {
        return "";
    }

    @Override
    public String getStadium() {
        return "";
    }

    @Override
    public int getRunsScored() {
        return 0;
    }
}
