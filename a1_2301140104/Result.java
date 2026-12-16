package a1_2301140104;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Result implements Comparable<Result> {
    private final Doc doc;
    private final List<Match> matches;

    // important
    public Result(Doc doc, List<Match> matches) {
        this.doc = doc;
        this.matches = matches;
    }

    // important
    public List<Match> getMatches() {
        return matches;
    }

    // important
    public int getTotalFrequency() {
        return matches.stream().mapToInt(Match::getFreq).sum(); //get total frequency
    }

    // important
    public double getAverageFirstIndex() {
        return matches.stream().mapToInt(Match::getFirstIndex).average().orElse(0);
    }

    // important
    @Override
    public int compareTo(Result other) {
        int comparedSize = Integer.compare(other.matches.size(), this.matches.size());
        if (comparedSize != 0) return comparedSize;

        int freqComparison = Integer.compare(other.getTotalFrequency(), this.getTotalFrequency());
        if (freqComparison != 0) return freqComparison;

        return Double.compare(this.getAverageFirstIndex(), other.getAverageFirstIndex());
    }

    public Doc getDoc() {
        return doc;
    }

    // important
    public String htmlHighlight() {
        // Build a set of matched word texts (lowercase)
        Set<String> matchedWords = matches.stream()
                .map(m -> m.getWord().getText().toLowerCase())
                .collect(Collectors.toSet());

        String titleHtml = buildSectionHtml(doc.getTitle(), matchedWords, "<h3>", "</h3>", "<u>", "</u>");
        String bodyHtml = buildSectionHtml(doc.getBody(), matchedWords, "<p>", "</p>", "<b>", "</b>");

        return (titleHtml + bodyHtml).trim();
    }

    public String buildSectionHtml(List<Word> words, Set<String> matchedWords,
                                    String startTag, String endTag,
                                    String highlightStart, String highlightEnd) {

        String content = words.stream()
                .map(w -> formatWord(w, matchedWords, highlightStart, highlightEnd))
                .collect(Collectors.joining(" "));

        return startTag + content + endTag;
    }

    private String formatWord(Word word, Set<String> matchedWords,
                              String highlightStart, String highlightEnd) {
        StringBuilder sb = new StringBuilder();

        if (word.getPrefix() != null && !word.getPrefix().isEmpty()) {
            sb.append(word.getPrefix());
        }

        if (matchedWords.contains(word.getText().toLowerCase())) {
            sb.append(highlightStart).append(word.getText()).append(highlightEnd);
        } else {
            sb.append(word.getText());
        }

        if (word.getSuffix() != null && !word.getSuffix().isEmpty()) {
            sb.append(word.getSuffix());
        }

        return sb.toString();
    }


}
