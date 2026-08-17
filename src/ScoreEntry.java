public class ScoreEntry {
        
    public final String initials;
    public final int score;
    public final String datetime;
 
    public ScoreEntry(String initials, int score, String datetime) {
        this.initials = initials;
        this.score = score;
        this.datetime = datetime;
    }
 
    //convert from ScoreEntry to CSV：initials,score,datetime
    public String toCsv() {
        return initials + "," + score + "," + datetime;
    }
 
    //convert string line of scores.csv to ScoreEntry
    public static ScoreEntry fromCsv(String line) {
            String[] parts = line.split(",", 3);
            if (parts.length < 3) return null;
            try {
                return new ScoreEntry(parts[0], Integer.parseInt(parts[1]), parts[2]);
            } catch (NumberFormatException e) {
                return null;
        }
    }
}