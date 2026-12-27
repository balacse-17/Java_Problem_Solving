//Complete this code or write your own from scratch
import java.util.*;

class Solution{
	public static void main(String []argh)
	{
		Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    HashMap<String, Integer> book = new HashMap<>();
    sc.nextLine();
    for(int i=0;i<n;i++){
      String name = sc.nextLine();
      int ph = sc.nextInt();
      sc.nextLine();
      book.put(name,ph);
    }
    while(sc.hasNext()){
      String name = sc.nextLine();
      if(book.containsKey(name)){
        System.out.println(name+"="+book.get(name));
      }
      else{
        System.out.println("Not found");
      }
    }
    sc.close();
	}
}



