package Day2;

import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    Scanner sc = new Scanner(System.in);
	    int t = sc.nextInt();
	    for(int i=0;i<t;i++){
	        int num = sc.nextInt();
	        int sum = 0;
	        int x = 0;
	        boolean digit = false;
	        while(num!=0){
	            x = num%10;
	            if(!digit){
	                sum+=x;
	                digit = true;
	            }
	            num/=10;
	            if(num==0){
	                sum+=x;
	            }
	        }
	        System.out.println(sum);
	    }
        sc.close();
	}
}
