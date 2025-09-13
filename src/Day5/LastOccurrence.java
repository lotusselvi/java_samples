package Day5;

import java.util.Arrays;
import java.util.Scanner;

public class LastOccurrence {
	static int lastOccurence(int[] arr,int target) {
		int low =0,high = arr.length-1,result=-1;
		while (low<= high) {
			int mid =low+ (high-low)/2;
			if (arr[mid]==target) {
				result =mid;
				low= mid+1;
				
			}
			else if(arr[mid]<target) {
				low=mid+1;
				
			}
			else {
				high=mid-1;
				
			}
		}
		return result;
	}
	public static void main(String[] args) {
		int arr[] = {2,4,10,10,10,18,20};
		int target=10;
		int index = lastOccurence(arr,target);
		if(index !=-1) {
			System.out.println("last Occurence of " + target + " is at index: " +index);
		}
		else {
			System.out.println("element not found");
		}
	
		
	}

}


