import java.util.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		sc.nextLine();
		while(t-- >0){
		    String feedBack = sc.nextLine();
		    boolean isGood = false;
		    for(int i=3;i<=feedBack.length();i++){
		        String subString = feedBack.substring(i-3,i);
		        if(subString.equals("010") || subString.equals("101")){
		            isGood = true;
		            break;
		        }
		    }
		    if(isGood){
		        System.out.println("Good");
		    }
		    else{
		        System.out.println("Bad");
		    }
		}
        sc.close();
	}
}
