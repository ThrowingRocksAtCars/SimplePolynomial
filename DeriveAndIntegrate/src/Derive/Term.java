package Derive;

public class Term implements TermInterface {
	double coefficient;
	double xpower;
	
	
	/*
	 * Considering having a prefix operand like a multiplier/addition/subtraction variable so that we can 
	 * do the product rule with just one ArrayOfTerms. Will require a lot of comparisons, best to use cases.
	 * VVV Requirements VVV
	 * May need to change the name of the derive() function in the Term class
	 * Addition and subtraction will have the same case 
	 */
	public Term(double coeff, double xpow){
		coefficient = coeff;
		xpower = xpow;
	}
	public double xInto(double x) {
		return coefficient * Math.pow(x, xpower);
	}
	
	public Term derive() {
		if (xpower == 0)
			return new Term(0,0);
		return new Term(coefficient*xpower, xpower-1);
	}
	
	public Term integrate() {
		return new Term(coefficient/xpower+1,xpower+1);
	}
	@Override
	public String toString() {
	    if (coefficient == 0) {
	        return "";
	    }

	    StringBuilder sb = new StringBuilder();

	    // Handle coefficient
	    if (xpower == 0) {
	        sb.append(coefficient); // just a number, like "5"
	    } else {
	        if (coefficient == -1) {
	            sb.append("-"); // just "-" (no "1")
	        } else if (coefficient != 1) {
	            sb.append(coefficient); // show the number normally
	        }
	        
	        sb.append("x");

	        if (xpower != 1) {
	            sb.append("^").append(xpower); // for example, x^3
	        }
	    }

	    return sb.toString();
	}
	@Override
	public Term multiply(Term term) {
		// TODO Auto-generated method stub
		return new Term(coefficient*term.coefficient, xpower + term.xpower);
	}
	@Override
	public Term add(Term term) {
		// TODO Auto-generated method stub
		/*
		 * Might need to edit this method. Can only add two terms with the same power. 
		 * May need to return a boolean instead, but would need to edit the term that called the method. 
		 */
		return null;
	}
	@Override
	public int compareTo(Term term) {
		// TODO Auto-generated method stub
		if(xpower > term.xpower)
			return 1;
		if(xpower == term.xpower)
			return 0;
		
		return -1;
	}
	
	
}
