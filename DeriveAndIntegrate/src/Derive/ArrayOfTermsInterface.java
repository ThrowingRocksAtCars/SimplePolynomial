package Derive;

public interface ArrayOfTermsInterface {
	/**
	 * Gets the value of the function when x = whatever you pass this method.
	 * @param x an integer to be put into the function.
	 * @return Value of f(x)
	 */
	public double xInto(double x);
	/**
	 * Derives a given function. Any constants derived are skipped. So nothing will read Term(0,0)
	 * 
	 * @param An array of Terms.
	 * @return Derivative of array of Terms
	 */
	 public ArrayOfTerms derive();
	 
	/**
	 * Integrates a function. Does not account for general solution. There will not be a + C.
	 * @param An array of Terms.
	 * @return Integral of array of Terms
	 */
	 public ArrayOfTerms integrate();
	 
	/**
	 * Displays the entirety of a function as a String. 
	 * @Param An array of Terms.
	 * @return A neat little String of array of Terms
	 */
	public String toString();
	
	/**Does Newton's method on the function that called the method and uses 'x' as the initial guess.
	 * Gets within a thousandth of the last iteration's x value. 
	 * @param x = initial guess
	 * @return A string containing information about each iteration
	 */
	public String newtonsMethod(double x);
	/**
	 * Does the product rule on the polynomial 'f' that called it, and the polynomial 'g' that is passed. 
	 * f(x)*g'(x) + f'(x)*g(x)
	 * @param f
	 * @return The product of f and g
	 */
	public ArrayOfTerms derive(ArrayOfTerms f);
	
	/**
	 * Multiplies the ArrayOfTerms that called the method with the ArrayOfTerms that is passed. 
	 * @param aot
	 * @return Product of the two ArrayOfTerms
	 */
	public ArrayOfTerms multiply(ArrayOfTerms aot);
	}
