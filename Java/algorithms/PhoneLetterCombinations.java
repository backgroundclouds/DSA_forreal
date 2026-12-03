//From HackerRank problem "Lexicographical Letter Combinations of Phone Digits"

//Given a string of digits where '2'-'9' map to letters (like on a phone keypad) and '0','1' map to themselves, return all possible letter combinations in lexicographical order.

//10 digit constraint

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class PhoneLetterCombinations {

    public static List<String> phoneLetterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if(digits.length() == 0)
            return result;

        result.add("");

        String[] digitLetterMap = new String[]{
            "0",
            "1",
            "abc",
            "def",
            "ghi",
            "jkl",
            "mno",
            "pqrs",
            "tuv",
            "wxyz"
        };

        for(char digit : digits.toCharArray()){
            String letters = digitLetterMap[Character.getNumericValue(digit)]; 
            List<String> tempCombination = new ArrayList<>();
            for( String existingCombination : result ){
                for(char letter : letters.toCharArray()){
                    tempCombination.add(existingCombination + letter);
                }
            }
            result = tempCombination; //overwrite/update main list
        }
        return result;
    }


    public static void main(String[] args) {

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Enter phone-number");

        String input = scanner.nextLine();
        scanner.close();
        String digits = null;
        try{
            digits = validateDigits(input);
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());            
        }
        
        List<String> result = phoneLetterCombinations(digits);
        System.out.println(result);
    }

    //helper function for digit input
    static String validateDigits(String input){
        String digits = input.replace(" ", "");
        if(digits.length() > 10){
            throw new IllegalArgumentException("too many values, try again");        
            }
        for(char entry : digits.toCharArray()){
            if(!Character.isDigit(entry)){
                throw new IllegalArgumentException("Only enter numbers. Try again");
            }
        }
        return digits;
        }
}
