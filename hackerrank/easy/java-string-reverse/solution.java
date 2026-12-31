import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        String A=sc.next();
        
        boolean palidrome = true;
        int left= 0;
        int right = A.length() - 1;
        
        while(left < right){
         if(A.charAt(left) != A.charAt(right)){
            palidrome = false;
            break;
         }   
         left++;
         right--;
        }
        
        System.out.println(palidrome ? "Yes" : "No");
    }
}



