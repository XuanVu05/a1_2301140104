package a1_2301140104;

public class Match implements Comparable<Match> {
    private final Doc doc;
    private final Word word;
    private final int freq;
    private final int firstIndex;

    // important
    public Match(Doc d, Word w, int freq, int firstIndex) {
        this.doc = d;
        this.word = w;
        this.freq = freq;
        this.firstIndex = firstIndex;
    }

    // important
    public Word getWord() {
        return word;
    }

    // important
    public int getFirstIndex() {
        return firstIndex;
    }

    // important
    public int getFreq() {
        return freq;
    }

    @Override
    public int compareTo(Match o) {
        return Integer.compare(this.firstIndex, o.firstIndex);
    }
}
