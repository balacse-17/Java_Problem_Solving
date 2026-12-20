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
		    String str = sc.nextLine();
		    HashMap<Character,Integer> map1 = new HashMap<>();
		    HashMap<Character,Integer> map2 = new HashMap<>();
		    int l = 0;
		    int r = str.length()-1;
		    while(l<r){
		        map1.put(str.charAt(l),map1.getOrDefault(str.charAt(l),0)+1);
		        map2.put(str.charAt(r),map2.getOrDefault(str.charAt(r),0)+1);
		        l++;
		        r--;
		    }
		    if(map1.equals(map2)){
		        System.out.println("YES");
		    }else{
		        System.out.println("NO");
		    }
		}
        sc.close();
	}
}

