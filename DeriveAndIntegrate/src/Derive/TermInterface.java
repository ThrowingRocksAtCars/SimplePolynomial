package Derive;

public interface TermInterface {
	/**
	 * Evaluates the function at x.
	 * @param x An double which will be inserted into the term.
	 * @returns Value of x into given Term.
	 */
	public double xInto(double x);

	/**
	 * Derives the given Term and returns a new Term. Returns null if deriving a constant. 
	 * @param A Term to derive.
	 * @returns Derived Term.
	 */
	public Term derive();

	/**
	 * Integrates the given term and returns a new Term. Does not account for general integral.
	 * So no  + C at the end. 
	 * @param A Term to integrate
	 * @returns Integrated Term.
	 * 
	 */
	public Term integrate();

	/**
	 * Turns the given Term into a string to be easily read.
	 * @param A Term to be output as a String. 
	 * @returns The String value of the Term.
	 */	
	public String toString();
	/**Multiplies the given term by the term that called the method. 
	 * @param term
	 * @return The product of the two terms. 
	 */
	public Term multiply(Term term);
	
	/** Adds the given term to the term that called the method.
	 * @param term
	 * @return the sum of the two terms
	 */ 
	public Term add(Term term);

	/**
	 * Compares the term that called the method to the term that is given. 
	 * 
	 * @param term
	 * @return If caller's power is greater than the given, return 1
	 * if caller's power is equal than the given, return 0
	 * if caller's power is less than the given, return -1
	 */
	public int compareTo(Term term);

}
