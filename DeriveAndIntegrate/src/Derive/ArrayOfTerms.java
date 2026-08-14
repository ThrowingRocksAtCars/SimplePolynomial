package Derive;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ArrayOfTerms implements ArrayOfTermsInterface {
	private List<Term> function = new ArrayList<>();
	//private SortedList function = new SortedList();

	public ArrayOfTerms(List<Term> list) {
		function = list;
	}

	@Override
	public double xInto(double x) {
		double fOfX = 0;
		for(int i=0; function.size() > i;i++) 
				fOfX += function.get(i).xInto(x);
		return fOfX;
	}

	public ArrayOfTerms derive() {
		List<Term> daot = new ArrayList<>();
		Term term;
		for(int i=0;function.size()>i;i++) {
			term = function.get(i).derive();
				if(term.coefficient == 0) {
					//Do nothing.
				} else {
					daot.add(term);
				}
		}
		return new ArrayOfTerms(daot);
	}

	@Override
	public String toString() {
	    if (function == null || function.isEmpty()) return "0";
	    StringBuilder output = new StringBuilder();
	    for (int i = 0; i < function.size(); i++) {
	        Term t = function.get(i);
	        if (i > 0 && t.coefficient >= 0) output.append(" + ");
	        else if (t.coefficient < 0) output.append(" - ");
	        output.append(t.toString().replace("-", ""));
	    }
	    return output.toString();
	}
	
	//Asked ChatGPT to write this portion of the code. Mr.Sissler helped change it to a constructor tho.
	public ArrayOfTerms(String polynomialString) {
		
	    // Clean spaces
	    polynomialString = polynomialString.replaceAll("\\s+", "");

	    // Match terms like "3x^2", "-4x", "+5", etc.
	    Pattern pattern = Pattern.compile("([+-]?\\d*)(x(?:\\^\\d+)?)?");
	    Matcher matcher = pattern.matcher(polynomialString);

	    while (matcher.find()) {
	        String coeffStr = matcher.group(1);
	        String xPart = matcher.group(2);

	        if (coeffStr.isEmpty() && xPart == null) continue; // Skip blanks

	        int coefficient = 1;
	        if (!coeffStr.isEmpty()) {
	            if (coeffStr.equals("+") || coeffStr.equals("")) coefficient = 1;
	            else if (coeffStr.equals("-")) coefficient = -1;
	            else coefficient = Integer.parseInt(coeffStr);
	        }

	        int exponent = 0;
	        if (xPart != null) {
	            if (xPart.equals("x")) exponent = 1;
	            else exponent = Integer.parseInt(xPart.substring(2)); // Skip "x^"
	        }

	        // Create a Term (assuming your Term has a constructor Term(int coefficient, int exponent))
	        function.add(new Term(coefficient, exponent));
	    }
	    
	}

	@Override
	public String newtonsMethod(double x) {
		ArrayOfTerms aot = new ArrayOfTerms(function),
		daot = aot.derive();
		int n=1;
		double xLast = 0,
			xNow = x;
		String xSubn = "x\u2099";
		String output = "f(x) = "+ aot + "\n" +
					"f'(x) = " + daot + "\n";
		while(Math.round(xLast*1000) != Math.round(xNow*1000) || n>10) {
			double fx = aot.xInto(xNow),
					fpx = daot.xInto(xNow),
					fxDivByfpx = fx/fpx;
			xLast=xNow;
			xNow = xNow - fxDivByfpx;
			output += "n= " + n + 
					"\n 	" + xSubn + " = " + xLast +
					"\n	f("+ xSubn +") = " + fx + 
					"\n	f'("+ xSubn +") = " + fpx + 
					"\n	f("+ xSubn +")/(f'("+ xSubn +") = " + fxDivByfpx +
					"\n	" + xSubn + " - " + "f("+xSubn +")/f'("+xSubn+") = " + xNow+ "\n";
			n++;
		}
		return output;
	}
	

	@Override
	public ArrayOfTerms integrate() {
		// TODO Auto-generated method stub
		List<Term> bigF = new ArrayList<>();
		for(int i=0;function.size() > i;i++) {
			bigF.add(function.get(i).integrate());
		}
		return new ArrayOfTerms(bigF);
	}

	@Override
	public ArrayOfTerms derive(ArrayOfTerms g) {
		List<Term> ans = null;
		ArrayOfTerms gp = g.derive(),
				f = new ArrayOfTerms(function),
				fp = f.derive();
		
		gp = f.multiply(gp);
		fp = fp.multiply(g);
		
		ans = gp.function;
		ans.addAll(fp.function);
		
		return new ArrayOfTerms(ans);
	}

	@Override
	public ArrayOfTerms multiply(ArrayOfTerms g) {
		List<Term> ans = new ArrayList<>();
		for(int i=0;function.size() > i;i++) {
			for(int j=0;g.function.size() > j;j++) 
				ans.add(function.get(i).multiply(g.function.get(j)));
		}
		return new ArrayOfTerms(ans);
	}

}
