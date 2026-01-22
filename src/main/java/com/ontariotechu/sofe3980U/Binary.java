package com.ontariotechu.sofe3980U;

/**
 * Binary Class
 *
 */
public class Binary
{
	private String number="0";  // string of zeros and ones representing the binary number

	/**
	 * A constructor that generates a binary object.
	 *
	 * @param number a String of the binary digits. One can also send the decimal value as a String.
	 */
	public Binary(String number) {
		for (int i = 0; i < number.length(); i++) {
			// check each character if it's not 0 or 1
			char ch=number.charAt(i);
			if(ch!='0' && ch!='1') {
				this.number="0"; // if input is invalid, default to "0"
				return;
			}
		}
		// remove any leading zeros
		int beg;
		for (beg = 0; beg < number.length(); beg++) {
			if (number.charAt(beg)!='0')
				break;
		}
		// If all digits are '0', ensure number is "0"
		this.number = (beg == number.length()) ? "0" : number.substring(beg);
	}

	/**
	 * Return the binary value of the variable
	 *
	 * @return the binary value in a string format.
	 */
	public String getValue()
	{
		return this.number;
	}

	/**
	 * Adding two binary variables. For more information, check <a href="https://www.wikihow.com/Add-Binary-Numbers">Add Binary Numbers</a>.
	 *
	 * @param num1 The first addend object
	 * @param num2 The second addend object
	 * @return A binary variable with a value of <i>num1+num2</i>.
	 */
	public static Binary add(Binary num1,Binary num2)
	{
		// the index of the first digit of each number
		int ind1=num1.number.length()-1;
		int ind2=num2.number.length()-1;
		int carry=0;
		String num="";  // the binary value of the sum
		while(ind1>=0 ||  ind2>=0 || carry!=0) // loop until all digits are processed
		{
			int sum=carry; // previous carry
			if(ind1>=0){ // if num1 has a digit to add
				sum += (num1.number.charAt(ind1)=='1')? 1:0; // convert the digit to int and add it to sum
				ind1--; // update ind1
			}
			if(ind2>=0){ // if num2 has a digit to add
				sum += (num2.number.charAt(ind2)=='1')? 1:0; // convert the digit to int and add it to sum
				ind2--; // update ind2
			}
			carry=sum/2; // the new carry
			sum=sum%2;  // the resultant digit
			num =(sum==0)? "0"+num : "1"+num; // convert sum to string and append it to num
		}
		return new Binary(num);  // create a binary object with the calculated value.
	}

	/**
	 * Bitwise OR of two binary variables.
	 *
	 * @param num1 The first binary object
	 * @param num2 The second binary object
	 * @return A binary variable with a value of <i>num1 | num2</i>.
	 */
	public static Binary or(Binary num1, Binary num2) {
		int ind1 = num1.number.length() - 1;
		int ind2 = num2.number.length() - 1;
		String num = "";
		while (ind1 >= 0 || ind2 >= 0) {
			char digit1 = (ind1 >= 0) ? num1.number.charAt(ind1) : '0';
			char digit2 = (ind2 >= 0) ? num2.number.charAt(ind2) : '0';
			// If either digit is '1', the result is '1'
			if (digit1 == '1' || digit2 == '1') {
				num = "1" + num;
			} else {
				num = "0" + num;
			}
			ind1--;
			ind2--;
		}
		return new Binary(num);
	}

	/**
	 * Bitwise AND of two binary variables.
	 *
	 * @param num1 The first binary object
	 * @param num2 The second binary object
	 * @return A binary variable with a value of <i>num1 &amp; num2</i>.
	 */
	public static Binary and(Binary num1, Binary num2) {
		int ind1 = num1.number.length() - 1;
		int ind2 = num2.number.length() - 1;
		String num = "";
		while (ind1 >= 0 || ind2 >= 0) {
			char digit1 = (ind1 >= 0) ? num1.number.charAt(ind1) : '0';
			char digit2 = (ind2 >= 0) ? num2.number.charAt(ind2) : '0';
			// Both digits must be '1' for the result to be '1'
			if (digit1 == '1' && digit2 == '1') {
				num = "1" + num;
			} else {
				num = "0" + num;
			}
			ind1--;
			ind2--;
		}
		return new Binary(num);
	}

	/**
	 * Multiply two binary variables.
	 *
	 * @param num1 The first binary object
	 * @param num2 The second binary object
	 * @return A binary variable with a value of <i>num1 * num2</i>.
	 */
	public static Binary multiply(Binary num1, Binary num2) {
		Binary result = new Binary("0");
		Binary temp = num1; // This holds num1 potentially shifted
		// Iterate through num2 from right to left
		for (int i = num2.number.length() - 1; i >= 0; i--) {
			if (num2.number.charAt(i) == '1') {
				result = Binary.add(result, temp);
			}
			// Shift temp to the left (append 0) for the next position
			temp = new Binary(temp.number + "0");
		}
		return result;
	}
}