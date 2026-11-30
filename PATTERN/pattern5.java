public class pattern5 {
    static void pattern5(int n) {
        for (int i = n; i >0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main (String[] args){
        pattern5(4);
    }
}
