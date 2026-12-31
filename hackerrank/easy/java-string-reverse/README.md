# Java String Reverse

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A palindrome is a word, phrase, number, or other sequence of characters which reads the same backward or forward.  

***
Given a string $A$, print ``Yes`` if it is a palindrome, print ``No`` otherwise. 


**Input Format**

 

**Constraints**

* $A$ will consist at most $50$ lower case english letters.

**Output Format**

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-31T17:30:56.011Z  

```java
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




```

---

[View on HackerRank](https://www.hackerrank.com/challenges/java-string-reverse/problem)