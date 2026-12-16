package a1_2301140104;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Engine {
    private List<Doc> docs = new ArrayList<>();

    // important
    public int loadDocs(String dirname) {
        File directory = new File(dirname);
        File[] files = directory.listFiles();
        int totalCount = 0;

        if (files != null) {
            for (int i = 0; i < files.length; i++) {
                File file = files[i];
                boolean check = file.isFile() && file.getName().endsWith(".txt");
                if (check) {
                    BufferedReader bufferedReader = null;
                    try {
                        bufferedReader = new BufferedReader(new FileReader(file));
                        StringBuilder content = new StringBuilder();
                        String line;

                        while ((line = bufferedReader.readLine()) != null) {
                            content.append(line).append("\n");
                        }

                        docs.add(new Doc(content.toString()));
                        totalCount++;
                    } catch (IOException e) {
                        System.err.println("Error reading file: " + file.getName());
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException ignore) {}
                        }
                    }
                }
            }
        } else {
            System.err.println("Directory not found or no files to load.");
        }

        return totalCount;
    }


    // important
    public Doc[] getDocs() {
        return docs.toArray(new Doc[0]);
    }

    // important
    public List<Result> search(Query q) {
        List<Result> results = new ArrayList<>();

        searching(q, results);

        Collections.sort(results);
        return results;
    }

    private void searching(Query q, List<Result> results) {
        for (Doc doc : docs) {
            List<Match> matches = q.matchAgainst(doc);
            if (!matches.isEmpty()) {
                results.add(new Result(doc, matches));
            }
        }
    }

    // important
    public String htmlResult(List<Result> results) {
        StringBuilder sb = new StringBuilder();

        for (Result result : results) {
            sb.append(result.htmlHighlight());
        }

        return sb.toString().trim();
    }

}
