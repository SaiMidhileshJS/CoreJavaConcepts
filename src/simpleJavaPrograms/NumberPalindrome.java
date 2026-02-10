package simpleJavaPrograms;

public class NumberPalindrome {
	
	public int getReversedNumber(int originalNumber) {
		
		int reversedNumber = 0;
		
		while(originalNumber > 0) {
			reversedNumber *= 10;
			reversedNumber += originalNumber%10;
			originalNumber /= 10;
		}
		
		System.out.println(reversedNumber);
		return reversedNumber;
	}
	
	public void checkPalindrome(int originalNumber, int reversedNumber) {
		
		if(originalNumber == reversedNumber) {
			System.out.println(originalNumber + " is a Palindrome");
		}
		else {
			System.out.println(originalNumber + " is not a Palindrome");
		}
	}

	public static void main(String[] args) {
		
		int originalNumber = 1009;
		
		NumberPalindrome np = new NumberPalindrome();
		int reversedNumber = np.getReversedNumber(originalNumber);
		
		np.checkPalindrome(originalNumber, reversedNumber);

	}

}
