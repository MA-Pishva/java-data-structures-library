package search;

import java.util.LinkedList;
import java.util.Queue;

public class MatchingString implements MyMatchingString {
    private boolean CAPITAL;

    public MatchingString(boolean capital) {
        CAPITAL = capital;
    }

    @Override
    public boolean isEmpty(String text, String words) {
        return text != null && words != null;
    }

    @Override
    public boolean checkStringsSizes(String text, String words) {
        return text.length() >= words.length();
    }

    @Override
    public int checkFailStringComparison(String failString, String words) {
        for (int i = 1; i < failString.length(); i++) {
            words = words.substring(0, failString.length() - i);
            failString = failString.substring(i);

            if (failString.equals(words))
                return words.length() - 1;
        }
        return 0;
    }

    @Override
    public boolean booleanMatchString(int begin, String text, String words) {
        int endChar = 0;
        char[] arrayText = text.toCharArray();
        char[] arrayWord = words.toCharArray();

        if (CAPITAL) {
            while (isNotEndOfText(begin, text)) {
                if (arrayText[begin] == arrayWord[endChar]) {
                    if (wordsFound(words, endChar))
                        return true;
                    endChar++;
                    begin++;
                } else {
                    if (isNotEndOfText(begin + endChar + 1, text)) {
                        endChar = checkFailStringComparison(text.substring(begin, begin + endChar), words);
                        begin = begin + endChar + 1;
                    } else
                        break;
                }
            }
        } else {
            char capital;
            char small;
            while (isNotEndOfText(begin, text)) {
                if (isCapitalChar(begin, arrayText)) {
                    capital = arrayText[begin];
                    small = smallChar(begin, arrayText);
                } else {
                    small = arrayText[begin];
                    capital = capitalChar(begin, arrayText);
                }
                if (capital == arrayWord[endChar] || small == arrayWord[endChar]) {
                    if (wordsFound(words, endChar))
                        return true;
                    endChar++;
                    begin++;
                } else {
                    if (isNotEndOfText(begin + endChar + 1, text)) {
                        endChar = checkFailStringComparison(text.substring(begin, begin + endChar), words);
                        begin = begin + endChar + 1;
                    } else
                        break;
                }
            }
        }
        return false;
    }

    private char smallChar(int index, char[] arrayText) {
        return (char) ((int) arrayText[index] + 32);
    }

    private char capitalChar(int index, char[] arrayText) {
        return (char) ((int) arrayText[index] - 32);
    }

    private boolean isCapitalChar(int index, char[] arrayText) {
        return (int) arrayText[index] >= 65 && (int) arrayText[index] <= 90;
    }

    private boolean wordsFound(String words, int endChar) {
        return endChar == words.length() - 1;
    }

    private boolean isNotEndOfText(int begin, String text) {
        return begin < text.length();
    }

    @Override
    public Queue<Integer> matchString(int begin, String text, String words) {
        Queue<Integer> wordsIndex = new LinkedList<>();
        int endChar = 0;
        char[] arrayText = text.toCharArray();
        char[] arrayWord = words.toCharArray();

        while (isNotEndOfText(begin, text)) {
            boolean match = CAPITAL
                    ? (arrayText[begin] == arrayWord[endChar])
                    : (Character.toLowerCase(arrayText[begin]) == Character.toLowerCase(arrayWord[endChar]));

            if (match) {
                if (wordsFound(words, endChar)) {
                    wordsIndex.add(begin - (words.length() - 1));
                    endChar = 0;
                } else
                    endChar++;
                begin++;
            } else {
                if (isNotEndOfText(begin + endChar + 1, text)) {
                    endChar = checkFailStringComparison(text.substring(begin, begin + endChar), words);
                    begin = begin + endChar + 1;
                } else
                    break;
            }
        }
        return wordsIndex;
    }

    @Override
    public int numMatchString(int begin, String text, String words) {
        return matchString(begin, text, words).size();
    }
}
