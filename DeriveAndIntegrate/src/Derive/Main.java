package Derive;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		String input = "2x+3",
				StringF = "2x+4",
				StringG= "8x^2+3",
				output = null;
		/*
		try (Scanner keyboard = new Scanner(System.in)) {
			System.out.print("Please enter a polynomial to be derived");
			input = keyboard.next();
		
		ArrayOfTerms polyno = new ArrayOfTerms(input);
		output= polyno.newtonsMethod(3);
		System.out.println(output);
		*/
		
		ArrayOfTerms f = new ArrayOfTerms(StringF),
					g = new ArrayOfTerms(StringG),
					FG = f.derive(g),
					GF = g.derive(f);
		System.out.println(FG + "\n " + GF);
		
		
		
		
		
	}
}
