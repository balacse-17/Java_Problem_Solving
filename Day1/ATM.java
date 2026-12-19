import java.util.*;


class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		float f = sc.nextFloat();
		if(f>=n+0.5 && n%5==0){
		    System.out.printf("%.2f",f-(n+0.5));
		}
		else{
		    System.out.printf("%.2f",f);
		}
        sc.close();

	}
}
