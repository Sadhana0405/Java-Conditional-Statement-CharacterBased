package ConditionalStatement.CharacterBased;

import java.util.Scanner;

public class Code1 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    char o = sc.next().charAt(0);
    
    char n = Character.toUpperCase(o);
    if(n=='a' || n=='e' || n=='i' || n=='0' || n=='u'){
        System.out.println("Vowel");
    }
    else{
        System.out.println("Consonant");
    }
}
}




