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
	        int temp = 0;
	        while(num!=0){
	            temp = num%10;
	            sum+=temp;
	            num/=10;
	        }
	        System.out.println(sum);
	    }
        sc.close();
	}
}
