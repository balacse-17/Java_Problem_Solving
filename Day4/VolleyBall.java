package Day4;

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            int a = 0;
            int b = 0;
            char server = 'A';
            for(int i=0;i<n;i++){
                if(server=='A' && s.charAt(i)=='A'){
                    a++;
                }
                else if(server=='A' && s.charAt(i)=='B'){
                    server = 'B';
                }
                else if(server=='B' && s.charAt(i)=='B'){
                    b++;
                }
                else if(server=='B' && s.charAt(i)=='A'){
                    server = 'A';
                }
            }
            System.out.println(a+" "+b);
        }
        scanner.close();
    }
}
