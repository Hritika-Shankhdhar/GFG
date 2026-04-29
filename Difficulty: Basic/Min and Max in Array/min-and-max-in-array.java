import java.util.*;

class Solution {

    public int[] findMinMaxArray(int[] arr) {
        int min = arr[0];
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return new int[]{min, max};
    }

    public ArrayList<Integer> getMinMax(int[] arr) {
        int[] result = findMinMaxArray(arr);

        ArrayList<Integer> list = new ArrayList<>();
        list.add(result[0]);
        list.add(result[1]);

        return list;
    }
}