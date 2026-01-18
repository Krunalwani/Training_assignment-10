package assignment;


	import java.util.Scanner;

	public class Task1 {
		public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);
			// declare 2D array -> Initialize it -> display
			System.out.println("Enter size of array");
			int size=sc.nextInt();
			
			int [][]arr = new int[size][size];
			int odd=0,even=0;
			
			// initialize
			System.out.println("Enter Elements");
			for(int r = 0 ; r < size ; r++) {
				for(int c=0; c<size ;c++) {
					arr[r][c] = sc.nextInt();
				}
			}
			
			
			// display
			for(int r = 0 ; r < size ; r++) { // rows
				for(int c=0; c<size ;c++) { // column
					if(arr[r][c]%2!=0) {
						odd++;
				}
					if(arr[r][c]%2==0) {
						even++;
				}
				
			}
			
			sc.close();
		}	
			System.out.println("odd:"+odd);
			System.out.println("even:"+even);
	}

}
