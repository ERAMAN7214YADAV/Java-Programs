import java.util.Scanner;
public class Column_Wise_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = 3;
        int col = 3;
        int [][]arr = new int[row][col];
        for(int r=0; r<row;r++){
            for(int c =0; c<col; c++){
                arr[r][c]=sc.nextInt();
            }
        }
         for(int c =0; c<col; c++){
            int sum =0;
            for(int r=0; r<row;r++){
                sum = sum+arr[r][c];
            }
              System.out.println("Sum of Column "+c+ " is "+":"+sum);
        }
        
    }
}