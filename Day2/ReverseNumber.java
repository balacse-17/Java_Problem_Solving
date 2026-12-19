package Day2;
import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		for(int i=0;i<t;i++){
		    int n = sc.nextInt();
		    int rev = 0;
		    int x = 0;
		    while(n!=0){
		        x = n%10;
		        rev = (rev*10) + x;
		        n/=10;
		    }
		    System.out.println(rev);
		}
        sc.close();
	}
}
