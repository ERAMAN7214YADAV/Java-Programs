public class SecondMaxinArray {
     public static void main(String[] args) {
        int [] arr={5,20,25,1,0,91,92,90,3};
        int max = arr[0];
        int SecondMax=arr[0];
        for(int i=0; i<arr.length-1;i++){
            if(arr[i]>max){
                 SecondMax=max;
                 max=arr[i];
            }
            else if(arr[i]>SecondMax && arr[i]<max){
                SecondMax=arr[i];
            }
        }
        System.out.println(SecondMax);
    }
}
