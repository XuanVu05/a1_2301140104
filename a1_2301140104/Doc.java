package a1_2301140104;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Doc {
    private final List<Word> title;
    private final List<Word> body;

    // important
    public Doc(String content) {
        String[] split = content.split("\n");

        if (split.length > 0) { // Chia Line
            this.title = handlingDocLines(split[0]);

            StringBuilder bodyContent = new StringBuilder();
            for (int element = 1; element < split.length; element++) {
                bodyContent.append(split[element]).append(" ");
            }
            this.body = handlingDocLines(bodyContent.toString().trim());
        } else {
            this.title = new ArrayList<>();
            this.body = new ArrayList<>();
        }
    }

    public List<Word> getTitle() {
        return Collections.unmodifiableList(title);
    }

    public List<Word> getBody() {
        return Collections.unmodifiableList(body);
    }

    private List<Word> handlingDocLines(String line) {
        if (line == null || line.trim().isEmpty()) {
            return Collections.emptyList();
        }

        List<Word> arrayList = new ArrayList<>();
        String[] parts = line.trim().split("\\s+");
        for (int element = 0; element < parts.length; element++) {
            if (!parts[element].isEmpty()) {
                arrayList.add(Word.createWord(parts[element]));
            }
        }
        return arrayList;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || !(object instanceof Doc)) return false;
        Doc doc = (Doc) object;

        // So sánh tiêu đề và phần thân văn bản của hai Doc
        return this.getTitle().equals(doc.getTitle()) && this.getBody().equals(doc.getBody());
    }
}
