package assignment;


	import java.util.Scanner;

	public class Task2 {
		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);
			// declare 2D array -> Initialize it -> display
			System.out.println("Enter size of array");
			int size=sc.nextInt();
			
			int [][]arr = new int[size][size];
			int[] opele = new int[size];
			int max=0;
			
			// initialize
			System.out.println("Enter Elements");
			for(int r = 0 ; r < size ; r++) {
				for(int c=0; c<size ;c++) {
					arr[r][c] = sc.nextInt();
					if (arr[r][c] > opele[r]) {
	                    opele[r] = arr[r][c];
	                }
				}
			}
			 for (int r = 0; r < size; r++) {
		            System.out.print(opele[r] + " ");
		        }
}}