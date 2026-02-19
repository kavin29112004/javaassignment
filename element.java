package assesment;
import java.util.*;

class element {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   
        
       
        if (n >= 0 && n < arr.length) {
            System.out.println("Nth element = " + arr[n-1]);
        } else {
            System.out.println("Invalid index");
        }
        sc.close();
    }
}