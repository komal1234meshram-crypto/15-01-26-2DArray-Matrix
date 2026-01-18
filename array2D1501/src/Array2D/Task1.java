package Array2D;
import java.util.Scanner;

public class Task1 {
	 public static void main(String[] args) {
		 //count even odd element present in array

	        Scanner sc = new Scanner(System.in);
	    
	        int[][] arr = new int[2][2];

	        int even = 0, odd = 0;

	        for (int r = 0; r < 2; r++) {
	            for (int c = 0; c < 2; c++) {
	                arr[r][c] = sc.nextInt();
	            }
	        }

	        for (int r = 0; r < 2; r++) {
	            for (int c = 0; c < 2; c++) {
	                if (arr[r][c] % 2 == 0)
	                    even++;
	                else
	                    odd++;
	            }
	        }
	        System.out.println("Even = " + even);
	        System.out.println("Odd = " + odd);

	        sc.close();
	    }
}