package ConditionalStatement.CharacterBased;

import java.util.Scanner;

public class Code2 {
    
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    char o = sc.next().charAt(0);
    
    if(Character.isUpperCase(o)){
        System.out.println("Upper Case");
    }
    else if(Character.isLowerCase(o)){
        System.out.println("Lower Case");
    }
    else if(Character.isDigit(o)){
        System.out.println("Digit");
    }
    else{
        System.out.println("Special Symbol");
    }
    }
}