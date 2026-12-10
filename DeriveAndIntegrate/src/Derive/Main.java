package Derive;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		String input = "16x^2+8x-4";
		ArrayOfTerms f = new ArrayOfTerms(input);
		f = f.derive();
		System.out.println(f);
	}
}
