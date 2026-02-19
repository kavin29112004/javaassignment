package assesment;

import java.util.*;
class reverse{
	public static void main(String [] arrgs) {
		Scanner sc = new Scanner(System.in);
		int arr[] = new int[5];
		int rev[] = new int[5];
		for(int i = 0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int j=0;
		for(int i = (arr.length-1);i>=0;i--) {
			rev[i]=arr[j];
			j++;
		}
		for (int i = 0;i<arr.length;i++){
			System.out.print(rev[i]);
		}
		sc.close();
	}
}