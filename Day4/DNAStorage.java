package Day4;

import java.util.*;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();

            for(int i=0;i<n;i+=2){
                String temp = s.substring(i,i+2);
                if(temp.trim().equals("00")){
                    System.out.print("A");
                }
                else if(temp.trim().equals("01")){
                    System.out.print("T");
                }
                else if(temp.trim().equals("10")){
                    System.out.print("C");
                }
                else if(temp.trim().equals("11")){
                    System.out.print("G");
                }
            }
            System.out.println();
        }
        scanner.close();
    }
}

