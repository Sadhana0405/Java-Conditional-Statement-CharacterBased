package ConditionalStatement.CharacterBased;

import java.util.Scanner;

public class Code5 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    char o = sc.next().charAt(0);
    char v = sc.next().charAt(0);
    if(o==v){
        System.out.println("Equal");
    }
    else{
        System.out.println("Not equal");
    }
}
}
