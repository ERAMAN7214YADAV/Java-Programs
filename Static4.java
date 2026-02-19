import java.util.Scanner;
public class Static4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y1 = sc.nextInt();
        int y2 = sc.nextInt();
        double distance1 = Math.sqrt(x1*x1+y1*y1);
        double distance2 = Math.sqrt(x1*x1+y1*y1);
        double closerDistance=Math.min(distance1,distance2);
        String orientation;
        if(x1==x2){
            orientation:"Vertical";  
        }
        else if(y1==y2){
            orientation:"Horizontal";
        }
        else{
            orientation:"Oblique";
        }
        System.out.println("Closer Distance: "+distance);
        System.out.println("Orientation: "+orientation);
    }
}
