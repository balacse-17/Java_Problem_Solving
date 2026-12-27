package Day9;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-->0){
		    int n = sc.nextInt();
		    int k = sc.nextInt();
		    k=k%n;
		    int[] arr = new int[n];
		    for(int i=0;i<n;i++){
		        arr[i] = sc.nextInt();
		    }
		    int[] rot = new int[n];
		    int top = 0;
		    for(int i=k;i<n;i++){
		        rot[top++] = arr[i];
		    }
		    for(int i=0;i<k;i++){
		        rot[top++]=arr[i];
		    }
		    for(int i=0;i<n;i++){
		        System.out.print(rot[i]+" ");
		    }
		    System.out.println();
		}
        sc.close();
	}
}
