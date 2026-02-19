public class MinOfArray {
    public static void main(String[] args) {
        int [] arr={5,20,25,1,0,91,92,90,3};
        int min = arr[0];
        for(int i=0; i<arr.length-1;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(min);
    }
}

