package a1_2301140104;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.HashSet;
import java.util.Set;

public class Word {

    public static Set<String> stopWords = new HashSet<>();

    private final String prefix;
    private final String text;
    private final String suffix;
    private final boolean checkValid;

    private Word(String prefix, String text, String suffix, boolean isValid) {
        this.prefix = prefix == null ? "" : prefix;
        this.text = text == null ? "" : text;
        this.suffix = suffix == null ? "" : suffix;
        this.checkValid = isValid;
    }

    // important
    public boolean isKeyword() {
        return checkValid && !stopWords.contains(text.toLowerCase());
    }

    // important
    public static Word createWord(String rawText) {
        if (rawText == null || rawText.isEmpty() || rawText.contains(" ")) {
            return new Word("", rawText, "", false);
        }

        int lengthOfWord = rawText.length();
        int index = 0;

        // extract prefix (non-text chars from start)
        StringBuilder prefix = new StringBuilder();
        while (index < lengthOfWord && isTextCharacter(rawText.charAt(index))) {
            prefix.append(rawText.charAt(index));
            index++;
        }

        // extract main text (everything else for now)
        StringBuilder text = new StringBuilder();
        for (int j = index; j < lengthOfWord; j++) {
            text.append(rawText.charAt(j));
        }

        // extract suffix (non-text chars from end)
        StringBuilder suffix = new StringBuilder();
        while (text.length() > 0 && isTextCharacter(text.charAt(text.length() - 1))) {
            suffix.insert(0, text.charAt(text.length() - 1));
            text.deleteCharAt(text.length() - 1);
        }

        // handle special suffix like 's
        handleSpecialSuffix(text, suffix);

        // check validity
        if (text.length() == 0 || !isValidText(text.toString())) {
            return new Word("", rawText, "", false);
        }

        return new Word(prefix.toString(), text.toString(), suffix.toString(), true);
    }

    private static void handleSpecialSuffix(StringBuilder stringBuilder, StringBuilder handleSuf) {
        if (stringBuilder.length() > 1) {
            char theLast = stringBuilder.charAt(stringBuilder.length() - 1);
            char secondLast = stringBuilder.charAt(stringBuilder.length() - 2);
            if (secondLast == '\'' && (theLast == 's')) {
                handleSuf.insert(0, theLast);
                handleSuf.insert(0, secondLast);
                stringBuilder.delete(stringBuilder.length() - 2, stringBuilder.length());
            }
        }
    }

    private static boolean isTextCharacter(char c) {
        return !Character.isLetterOrDigit(c) && c != '\'' && c != '-';
    }

    private static boolean isValidText(String text) {
        boolean hasLetter = false;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLetter(c)) {
                hasLetter = true;
            } else if (c != '\'' && c != '-') {
                return false;
            }
        }
        return hasLetter;
    }

    // important
    public static boolean loadStopWords(String fileName) {
        stopWords.clear();
        try (BufferedReader readFile = new BufferedReader(new FileReader(fileName))) {
            String string;
            while ((string = readFile.readLine()) != null) {
                stopWords.add(string.trim().toLowerCase());
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // important
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Word)) return false;
        Word word = (Word) o;
        return this.text.equalsIgnoreCase(word.text);
    }

    @Override
    public int hashCode() {
        return text.toLowerCase().hashCode();
    }

    // important
    @Override
    public String toString() {
        return prefix + text + suffix;
    }

    // important
    public String getPrefix() {
        return prefix;
    }

    // important
    public String getText() {
        return text;
    }

    // important
    public String getSuffix() {
        return suffix;
    }
}
