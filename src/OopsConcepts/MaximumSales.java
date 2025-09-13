package OopsConcepts;

public class MaximumSales {
	public static void main(String[] args) {
		int[] sales= {120,340,560,230,999};
		int max_sales = Integer.MIN_VALUE;
		for(int i = 0;i<sales.length; i++) {
			if(sales[i]> max_sales) 
			{
				max_sales=sales[i];
			}
				
		}
		System.out.println("Max_Sale="+max_sales);
		
	}

}
