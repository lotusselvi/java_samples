package OopsConcepts;



public class CheckPalindrom {
	public static void main(String[]args) {
	String s="LEVEL";
	int len=s.length();
	int left,right;
	left=0;
	right=len-1;
	boolean isPalindrome=true;
	while(left<right)
	{
		if(s.charAt(left)!=s.charAt(right)) {
			System.out.println(s+" Not Palindrom");
			isPalindrome=false;
			break;
		}
		left++;
		right--;
	}
	if(isPalindrome) {
		System.out.println(s + " Is palindrome");
	}
	}

}
