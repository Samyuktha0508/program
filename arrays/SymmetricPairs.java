package arrays;

import java.util.Arrays;

public class SymmetricPairs {
    public static void symmetricPairs(int[][] pairs){
        for(int i=0 ; i<pairs.length ; i++){
            for (int j=i+1 ; j<pairs.length ; j++){
                if (pairs[i][0] == pairs[j][1] && pairs[i][1] == pairs[j][0]){
                    System.out.println("("+pairs[j][0]+","+pairs[j][1]+")");
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] pairs = {{1,2},{2,1},{3,4},{4,3},{5,6}};
        symmetricPairs(pairs);
    }
}
