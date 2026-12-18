public class basic {

    // 1. Solid Rectangle (Square)
    static void printSolidSquare(int n) {
        System.out.println("--- 1. Solid Square ---");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();
    }



    public static void main(String[] args) {
        int n = 5; 
        printSolidSquare(4);

    }
}