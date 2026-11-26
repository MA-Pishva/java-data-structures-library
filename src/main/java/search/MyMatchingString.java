package search;

import java.util.Queue;

public interface MyMatchingString {
    public boolean isEmpty(String firstString, String secondString);
    public boolean checkStringsSizes(String firstString, String secondString);
    public int checkFailStringComparison(String failString, String secondString);
    public boolean booleanMatchString(int begin, String firstString, String secondString);
    public Queue<Integer> matchString(int begin, String firstString, String secondString);
    public int numMatchString(int begin, String firstString, String secondString);
}
