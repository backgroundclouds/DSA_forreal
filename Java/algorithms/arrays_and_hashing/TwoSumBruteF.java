//TwoSum problem // HackerRank
//Naive Approach // Brute Force Version
//Given an array of positive integers and a target integer, return the indices of two elements that sum to the target or [-1, -1] if no such pair exists.


import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class TwoSumBruteF{

    public static void main(String[] args){

        //Test 1
        Integer[] testArray1 = {2,7,11,15};
        int target1 = 9;
        List<Integer> test1 = Arrays.asList(testArray1);
        System.out.println("Test 1: Expected Output [0,1]");
        System.out.println(twoSum(test1, target1));


        //Test 2
        Integer[] testArray2 = {1,2,3,4};
        int target2 = 8;
        List<Integer> test2 = Arrays.asList(testArray2);
        System.out.println("Test 2: Expected Output [-1,-1]");
        System.out.println(twoSum(test2, target2));

        //Test 3
        Integer[] testArray3 = {4,5,2,3};
        int target3 = 8;
        List<Integer> test3 = Arrays.asList(testArray3);
        System.out.println("Test 3: Expected Output [1,3]");
        System.out.println(twoSum(test3, target3));

        //Test 4
        Integer[] testArray4 = {4,5,3,2};
        int target4 = 6;
        List<Integer> test4 = Arrays.asList(testArray4);
        System.out.println("Test 4: Expected Output [0,3]");
        System.out.println(twoSum(test4, target4));

        //Test 5
        Integer[] testArray5 = {3,2,4};
        int target5 = 6;
        List<Integer> test5 = Arrays.asList(testArray5);
        System.out.println("Test 5: Expected Output [1,2]");
        System.out.println(twoSum(test5, target5));

        //Test 6
        Integer[] testArray6 = {3,3};
        int target6 = 6;
        List<Integer> test6 = Arrays.asList(testArray6);
        System.out.println("Test 6: Expected Output [0,1]");
        System.out.println(twoSum(test6, target6));


        //Test 1: Expected Output [0,1]
        //Test 2: Expected Output [-1,-1]
        //Test 3: Expected Output [1,3]
        //Test 4: Expected Output [0,3]
        //Test 5: Expected Output [1,2]
        //Test 6: Expected Output [0,1]

        return;

    }

    //Brute Force TwoSums 
    public static List<Integer> twoSum(List<Integer> array, int target) {

    List<Integer> answer = new ArrayList<>();
    int n = array.size();

    for(int i =0; i < n; i++){
        for(int j = i + 1 ; j < n; j++){
        if((array.get(i) + array.get(j)) == target){
            answer.add(i);
            answer.add(j);
            return answer;
        }
        }
    }
    answer.add(-1);
    answer.add(-1);
    return answer;
    }

}

