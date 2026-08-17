import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ScoreManager {
    private static final String FILE_NAME = "out/scores.csv";
    private static final int MAX_ENTRIES = 10;
    private final Path filePath;
 
    public ScoreManager() {
        this(Paths.get(FILE_NAME));
    }
 
    public ScoreManager(Path filePath) {
        this.filePath = filePath;
    }
 
    //read all scores from scores.csv in the descend order
    public List<ScoreEntry> load() {
        List<ScoreEntry> list = new ArrayList<>();
        if (!Files.exists(filePath)) return list;
        
        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                ScoreEntry e = ScoreEntry.fromCsv(line);
                if (e != null) list.add(e);
            }
        } catch (IOException ex) {
            System.err.println("Failed to read: " + ex.getMessage());
        }
        list.sort(Comparator.comparingInt((ScoreEntry e) -> e.score).reversed());
        return list;
    }
 
    /**
        * Append new record, return ranks(1-based)
        * return -1 if doesn't go into scoreboard
    */
    public int save(String initials, int score) {
        String datetime = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("MM-dd HH:mm"));
        ScoreEntry newEntry = new ScoreEntry(initials, score, datetime);
 
        List<ScoreEntry> list = load();
        list.add(newEntry);
        list.sort(Comparator.comparingInt((ScoreEntry e) -> e.score).reversed());
 
        //only remain limited entries of max number
        if (list.size() > MAX_ENTRIES) {
            list = list.subList(0, MAX_ENTRIES);
        }
 
        //save game score and return the rank
        try {
            Files.createDirectories(filePath.getParent() == null
                    ? Paths.get(".") : filePath.getParent());
            try (BufferedWriter bw = Files.newBufferedWriter(filePath)) {
                bw.write("# High Scores — initials,score,datetime");
                bw.newLine();
                for (ScoreEntry e : list) {
                    bw.write(e.toCsv());
                    bw.newLine();
                }
            }
        } catch (IOException ex) {
            System.err.println("Failed to write: " + ex.getMessage());
            return -1;
        }
 
        //find the rank and return
        for (int i = 0; i < list.size(); i++) {
            ScoreEntry e = list.get(i);
            if (e.initials.equals(initials)
                    && e.score == score
                    && e.datetime.equals(datetime)) {
                return i + 1;
            }
        }
        return -1;
    }
        public Path getFilePath() { return filePath; }
}