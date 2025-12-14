package ConditionalStatement.CharacterBased;

import java.util.Scanner;

public class Code3 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    char o = sc.next().charAt(0);
     if(Character.isAlphabetic(o)){
        System.out.println("Alphabet");
    }
    else{
        System.out.println("Not an alphabet");
    }
    }
}
