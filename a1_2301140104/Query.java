package a1_2301140104;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Query {
    private final List<Word> keywords;

    // important
    public Query(String searchPhrase) {
        this.keywords = extractKeywords(searchPhrase);
    }

    // important
    public List<Word> getKeywords() {
        return keywords;
    }

    // important
    public List<Match> matchAgainst(Doc d) {
        List<Match> matchedWord = new ArrayList<>();
        List<Word> comparedWords = new ArrayList<>(d.getTitle());
        comparedWords.addAll(d.getBody());

        for (Word filter : keywords) {
            int freq = Collections.frequency(comparedWords, filter);

            if (freq > 0) {
                int firstIndex = comparedWords.indexOf(filter);
                matchedWord.add(new Match(d, filter, freq, firstIndex));
            }
        }

        // Sắp xếp danh sách theo từ khóa để đảm bảo tính nhất quán
        Collections.sort(matchedWord);
        return matchedWord;
    }

    // Trích xuất các từ khóa từ chuỗi tìm kiếm
    private List<Word> extractKeywords(String searchPhrase) {
        List<Word> resultExtraction = new ArrayList<>();
        String[] words = searchPhrase.split("\\s+"); // Tách chuỗi theo dấu cách

        for (String filter : words) {
            Word w = Word.createWord(filter);
            if (w.isKeyword()) {
                resultExtraction.add(w);
            }
        }

        return resultExtraction;
    }
}
