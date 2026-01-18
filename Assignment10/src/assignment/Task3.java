package assignment;


	import java.util.Scanner;

	public class Task3 {
		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);
			// declare 2D array 
			System.out.println("Enter size of array");
			int size=sc.nextInt();
			boolean isId=true;
			
			int [][]arr = new int[size][size];
			
			
			// initialize
			System.out.println("Enter Elements");
			for(int r = 0 ; r < size ; r++) {
				for(int c=0; c<size ;c++) {
					arr[r][c] = sc.nextInt();
					
					if(r==c && arr[r][c]!=1 ) {
						isId=false;
						
					}
					if(r!=c && arr[r][c]!=0) {
						isId=false;
					}
					
				}
			}
			if(isId) {
				System.out.println("yess");
			}
			else System.out.println("no");
			
		}
	}