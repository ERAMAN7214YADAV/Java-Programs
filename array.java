import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] arr1={1,2,3,4,5,6};
        int n = 6;
        String [] arr3 = new String[n];
        for(int i=0; i<n; i++){
            arr3[i]=sc.nextLine();
        } 
        System.out.println("Names are: ");
        for(int i=0; i<n; i++){
            System.out.print(arr3[i]+" ");
        } 
        System.out.println("Size of the Array is: "+arr1.length);
        sc.close();
    }
}
