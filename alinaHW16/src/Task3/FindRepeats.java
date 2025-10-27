package Task3;

public class FindRepeats {
    int numberOfRepeats(String text, String substring) {
        int count = 0;
        while (text.contains(substring)){
            count = count + 1;
            text = text.substring(text.indexOf(substring) + substring.length());
        }
        return count;
    }
}

