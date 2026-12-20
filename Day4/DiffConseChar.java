package Day4;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int t = sc.nextInt();
	    sc.nextLine();
	    while(t-- > 0){
	        int n = sc.nextInt();
	        sc.nextLine();
	        String str = sc.nextLine();
	        char[] arr = str.toCharArray();
	        int c = 0;
	        for(int i=1;i<n;i++){
	            if(arr[i]==arr[i-1]){
	                c++;
	            }
	        }
	        System.out.println(c);
	    }
        sc.close();
	}
}

