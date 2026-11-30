//Check Valid Anagram problem // Hackerrank
    //return 0 if strings are not anagrams
    //return 1 if strings are anagrams

import java.io.*;
import java.math.*;
import java.security.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;


public class CheckValidAnagram{

    public static void main(String[] args){

        //inputs 1
        String s1 = "hello";
        String t1 = "bellow";

        int result1 = isAnagram(s1,t1);
        System.out.println(result1);

        //inputs 2
        String s2 = "listen";
        String t2 = "silent";

        int result2 = isAnagram(s2,t2);
        System.out.println(result2);

        return;
    }


    static int isAnagram(String s, String t){
        //if lengths are not the same, they cannot be anagrams
        if (s.length() != t.length()){
            return 0;
        }
        int n = s.length();

        HashMap<Character, Integer> hashMap = new HashMap<>();
        for (int i =0; i < n; i++){
            char letter = s.charAt(i);
        
        if(hashMap.containsKey(letter)){
                int count = (hashMap.get(letter) + 1);
                hashMap.put(letter, count);
            }
            else{
                hashMap.put(letter, 1);
            }
        }

        for(int j = 0; j < n; j++){
            char letter = t.charAt(j);
            //if hashMap doesn't contain key, return because the words differ in letters
            if(!hashMap.containsKey(letter)){
                return 0;
            }
            int count = (hashMap.get(letter) - 1);
            //if count is 0, remove key altogether, otherwise update key w/ new count
            if(count == 0){
                hashMap.remove(letter);
            }
            else{
                hashMap.put(letter, count);
            }
        }
        if(hashMap.isEmpty()){
            return 1;
        }
        //else, not a match
        return 0;
    }
}