import java.util.Scanner;

public class StringMath {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str=sc.nextLine();
        int upper=0,lower=0,digit=0,spaces=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(Character.isUpperCase(ch)){
                upper++;
            }
            else if (Character.isLowerCase(ch)){
                lower++;
            }
            else if (Character.isDigit(ch)){
                digit++;
            }
            else if (Character.isSpaceChar(ch)){
                spaces++;
            }
        }
        System.out.println("No of uppercase letters:"+upper);
        System.out.println("No of lowercase letters:"+lower);
        System.out.println("No of digits:"+digit);
        System.out.println("No of spaces:"+spaces);
        sc.close();
    }
}
