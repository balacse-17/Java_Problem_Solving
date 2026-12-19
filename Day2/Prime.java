package Day2;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int t = sc.nextInt();
	    for(int j=0;j<t;j++){
	        int n = sc.nextInt();
	        boolean bool = true;
	        if(n==1){
	            System.out.println("no");
	            continue;
	        }
	        for(int i=2;i<n;i++){
	            if(n%i==0){
	                bool = false;
	                break;
	            }
	        }
	        if(bool){
	            System.out.println("yes");
	        }
	        else{
	            System.out.println("no");
	        }
	    }
        sc.close();
	}
}
