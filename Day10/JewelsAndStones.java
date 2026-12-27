import java.util.*;
class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		sc.nextLine();
		while(t-- >0){
		    String jewel = sc.nextLine();
		    String stone = sc.nextLine();
		    HashSet<Character> jewelset = new HashSet<>();
		    for(int i=0;i<jewel.length();i++){
		        jewelset.add(jewel.charAt(i));
		    }
		    int count = 0;
		    for(int i=0;i<stone.length();i++){
		        if(jewelset.contains(stone.charAt(i))){
		            count++;
		        }
		    }
		    System.out.println(count);
		}
        sc.close();
	}
}
