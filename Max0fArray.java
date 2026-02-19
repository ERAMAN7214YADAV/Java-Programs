// import java.util.Scanner;
public class Max0fArray {
    public static void main(String[] args) {
        int [] arr={5,20,25,1,0,91,92,90,3};
        // Scanner sc = new Scanner(System.in);
        // for(int i=0; i<5; i++){
        //     arr[i] = sc.nextInt();
        // }
        // for(int i=0; i<5; i++){
        //     System.out.print(arr[i]+" ");
        // }
        int max = arr[0];
        for(int i=0; i<arr.length-1;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println(max);
    }
}


