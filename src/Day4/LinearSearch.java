package Day4;

public class LinearSearch {
	public static int lin_search(int num[], int key) {
		for(int i=0; i<num.length; i++) {
			if(num[i] == key) {
				return i;
			}
		}
			return -1;
		}
	
		public static void main(String[] args) {
			int[] num = {2,6,8,12,15,20};
			int key = 15;
			int pos = lin_search(num,key);
			if(pos!= -1) {
				System.out.println("Key Found At Index = "+pos);
			}
			else
			{
				System.out.println("Ket Not Found In The Array = "+pos);
			}
			
		}
	}


