public class Patterns {
    public static void main(String[] args) {
        int n = 10;
        // tableWithNums(n);
        // simplePractice(n);
        // simplePractice2(n);
        // simplePractice3(n);
        // simplePractice4(n);
        // printPattern(n);
        // simplePractice5(n);
        // simplePractice6(n);
        // simplePractice7(n);
        // simplePractice8(n);
        // simplePractice9(n);
        // simplePractic10(n);
        // simplePractic11(n);
        // simplePractic12(n);
        simplePractic14(n);
    }
     private static void tableWithNums(int n){
        System.out.println("% program");
        for (int i = 0; i < n+1; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print((i+j)%n+1+" ");
            }
            System.out.println();
        }
     }
     private static void simplePractice(int n){
        System.out.println("square filled with *");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
     }
     private static void simplePractice2(int n){
        System.out.println("left triangle");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
     }
     private static void simplePractice3(int n){
        System.out.println("square only it having * in corner");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if(i == 0 || i == n-1 || j ==0 ||j == n-1){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
     }
    //  private static void simplePractice4(int n){
    //     System.out.println("number pyramid");
    //     int i,j;
    //     for (i = 0; i <n; i++) {
    //         for (j = 0; j <n-i; j++) {
    //             System.out.print("  ");
    //         }
    //         for(j = 0;j<i;j++){
    //             System.out.print("* ");
    //         }
    //          System.out.println();
    //     }
    //  }
    private static void simplePractice4(int n){
        int i, j;
        for(i=0;i<n;i++){
            for(j = 0; j < n-i;j++){
                System.out.print("  ");
            }
            for(j = i ; j > 0 ; j--){
                System.out.print("* ");
            }
            for(j = 1;j<i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

     private static void simplePractice9(int n){
        int i,j;
        for (i = 0; i< n; i++) {
            for (j = 0; j < (n-i); j++) {
                System.out.print("  ");
            }
            for(j = i;  j > 0; j--){
                System.out.print(j+" ");
            }
            for(j = 1 ; j < i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
     }
     
     private static void simplePractice5(int n){
        System.out.println("number increasing pyramid");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(i+" ");
            }
            System.out.println();
        }
     }
     private static void simplePractice6(int n){
        System.out.println("number increasing pyramid");
        for (int i = n; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print(j+1+" ");
            }
            System.out.println();
        }
     }
     private static void simplePractice7(int n){
        System.out.println("Number-Changing Pyramid Pattern");
        int count = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(count+++"  ");
            }
            System.out.println();
        }
     }

     private static void simplePractice8(int n){
        System.out.println("Zero-One Triangle Pattern");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((i+j)%2+" ");
            }
            System.out.println();
        }
     }
     private static void simplePractic10(int n){
        System.out.println("Rohmbus");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
     }
     private static void simplePractic11(int n){
        System.out.println("Diamond pyramid");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print("  ");
            }
            for (int j = i; j > 0; j--) {
                System.out.print("* ");
            }
            for (int j = 1; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = n-2; i > 0; i--) {
            for (int j = 0; j < n-i; j++) {
                System.out.print("  ");
            }
            for (int j = i; j > 0; j--) {
                System.out.print("* ");
            }
            for (int j = 1; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
     }

     private static void simplePractic12(int n){
        System.out.println("butterfly");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= 2*n; j++) {
                if (j>i&&j<2*n-i) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
        for (int i = n; i >= 0 ; i--) {
            for (int j = 0; j <=2*n; j++) {
                if (j>i&&j<2*n-i) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
     }

     private static void simplePractic13(int n){
        System.out.println("right triangle");
        for (int i = n; i>0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
     }

     private static void simplePractic14(int n){
        System.out.println("reverse r t");
        for (int i = n; i > 0; i--) {
            for (int j = 0; j < n-i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j <i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
     }
     
    }