package ConditionalStatement.CharacterBased;

import java.util.Scanner;

public class Code4 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    char o = sc.next().charAt(0);

    if(Character.isDigit(o)){
        System.out.println("Digit");
    }
    else{
        System.out.println("Not a digit");
    }
    }
}
