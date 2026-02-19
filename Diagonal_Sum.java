import java.util.Scanner;
public class Diagonal_Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = 3;
        int col = 3;
        int sum=0;
        int [][]arr = new int[row][col];
        for(int r=0; r<row;r++){
            for(int c =0; c<col; c++){
                arr[r][c]=sc.nextInt();
            }
        }
         for(int r=0; r<row;r++){
            for(int c =0; c<col; c++){
               if(r==c){
                sum=sum+arr[r][c];
               }

            }
        }
            System.out.println("Diagonal Sum is: "+sum);
    }
}

