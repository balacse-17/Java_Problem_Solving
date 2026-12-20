package Day3;

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            int[] b = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }

            for (int i = 0; i < n; i++) {
                b[i] = scanner.nextInt();
            }
            int amax = 0;
            int bmax = 0;
            int acount = 0;
            int bcount = 0;
            for(int i=0;i<n;i++){
                if(a[i]!=0){
                    acount++;
                }
                else{
                    if(acount>amax){
                        amax = acount;
                    }
                    acount=0;
                }
                if(b[i]!=0){
                    bcount++;
                }
                else{
                    if(bcount>bmax){
                        bmax = bcount;
                    }
                    bcount=0;
                }
            }
            if(amax<acount){
                amax = acount;
            }
            if(bmax<bcount){
                bmax = bcount;
            }
            if(amax > bmax){
                System.out.println("Om");
            }
            else if(amax < bmax){
                System.out.println("Addy");
            }
            else{
                System.out.println("Draw");
            }
        }
        scanner.close();
    }
}

