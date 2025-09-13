package OopsConcepts;

public class MinmumSales {
	public static void main(String[] args) {
		int[] sales= {120,340,560,230,999};
		int max_sales = Integer.MIN_VALUE;
		int min_sales = Integer.MAX_VALUE;
		for(int i = 0;i<sales.length; i++) {
			if(sales[i]< min_sales) 
			{
				min_sales=sales[i];
			}
			 	
		}
		System.out.println("Min_Sale="+min_sales);
		
	}

}
