import java.io.*;
import java.util.*;

class Result {

    public static List<Integer> rotateLeft(int d, List<Integer> arr) {

        int n = arr.size();

        d = d % n;

        List<Integer> result = new ArrayList<>();

        for (int i = d; i < n; i++) {
            result.add(arr.get(i));
        }

        for (int i = 0; i < d; i++) {
            result.add(arr.get(i));
        }

        return result;
    }
}

public class Solution {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        String[] first = br.readLine().trim().split("\\s+");

        int n = Integer.parseInt(first[0]);
        int d = Integer.parseInt(first[1]);

        List<Integer> arr = new ArrayList<>();

        String[] values = br.readLine().trim().split("\\s+");

        for (int i = 0; i < n; i++) {
            arr.add(Integer.parseInt(values[i]));
        }

        List<Integer> result = Result.rotateLeft(d, arr);

        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i) + " ");
        }

        br.close();
    }
}
