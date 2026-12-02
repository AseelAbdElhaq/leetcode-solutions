
import java.util.Arrays;

class Solution {
    public int findContentChildren(int[] g, int[] s) {

        Arrays.sort(g);
        Arrays.sort(s);

        int i = 0; // cookies size index
        int j = 0; // child needs index 
        int counter = 0;

        while (i < s.length && j < g.length) {

            if (s[i] < g[j]) {
                ++i;
            } 
            else {
                ++counter;
                ++i;
                ++j;
            }
        }

        return counter;
    }
}
