package Day4;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
	public static int binarysearch(int[] num, int key1) {
		int n = num.length;
		int left = 0;
		int right = n-1;

		while(left<right) {
			int mid = (left+right)/2;
		    if(num[mid]==key1) { 
			return mid;
		}
		else if(num[mid]>key1)
		{
			left =mid=1;
		}else if(num[mid]<key1)
		{
			right=mid-1;
		}
	}
		    return -1;
}
	
	
	

	public static void main(String[] args) {
		int num[] = {20,3,2,10,5,6};
		Arrays.sort(num);
		System.out.println(Arrays.toString(num));
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Key to Search");
		int key = sc.nextInt();
		int pos = binarysearch(num,key);
		System.out.println("Position = "+pos);
	}

}

