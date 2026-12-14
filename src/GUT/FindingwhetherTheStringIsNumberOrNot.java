package GUT;

import java.util.Scanner;

public class FindingwhetherTheStringIsNumberOrNot {
	
    public static void main(String[] args) {
    	System.out.println(" enter a string value :");
    	Scanner sc= new Scanner(System.in);
    	String str=sc.next();


        boolean result = true;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) < '0' || str.charAt(i) > '9') {
                result = false;
                break;
            }
        }

        System.out.println(result);
    }
}

