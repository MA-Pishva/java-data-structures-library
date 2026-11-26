package search;

public class Search<T extends Comparable<? super T>> {

    public int linearSearch(T[] elements, T ans) {
        for (int i = 0; i < elements.length; i++) {
            if (elements[i].equals(ans))
                return i;
        }
        return -1;
    }

    public int binarySearch(T[] elements, T ans) {
        int begin = 0, end = elements.length - 1, middle;

        while (begin <= end) {
            middle = (begin + end) / 2;

            if (elements[middle].compareTo(ans) == 0)
                return middle;
            else if (elements[middle].compareTo(ans) > 0)
                end = middle - 1;
            else
                begin = middle + 1;
        }

        return -1;
    }

    public int recBinarySearch(T[] elements, T ans) {
        return recBinarySearch(elements, 0, elements.length - 1, (elements.length - 1) / 2, ans);
    }

    private int recBinarySearch(T[] elements, int begin, int end, int mid, T ans) {
        if (elements.length == 0)
            return -1;

        int compare = elements[mid].compareTo(ans);

        if (elements.length == 1) {
            if (elements[mid].compareTo(ans) == 0)
                return 0;
        } else {
            if (compare == 0)
                return mid;
            else if (compare > 0) {
                T[] newElements = (T[]) new Comparable[mid];
                for (int i = 0; i < newElements.length; i++)
                    newElements[i] = elements[i];

                return recBinarySearch(newElements, ans);
            } else {
                begin = mid + 1;
                T[] newElements = (T[]) new Comparable[end - begin + 1];

                for (int i = 0; i < newElements.length; i++, begin++)
                    newElements[i] = elements[begin];

                int result = recBinarySearch(newElements, ans);
                if (result >= 0)
                    return mid + 1 + result;
                return -1;
            }
        }
        return -1;
    }
}
