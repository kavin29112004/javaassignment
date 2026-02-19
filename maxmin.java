package assesment;

import java.util.*;
class maxmin{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arr[] = new int[5];
		int max,min;
		for(int i = 0;i<5;i++) {
			arr[i]=sc.nextInt();
		}
		max=min=arr[0];
		for(int i = 0;i<5;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}
			if(min>arr[i]) {
				min=arr[i];
			}
		}
		System.out.println("Greater element"+max);
		System.out.println("Smaller element"+min);
		sc.close();
	}
}