public class BitManupulationOperations {
    public static int GetithBit(int n, int i) {
        int bitMask = 1<<i;
        if ((n & bitMask) == 0) return 0; else return 1;
    }

    public static int SetithBit(int n , int i) {
        int bitMask = 1<<i;
        return n | bitMask;
    }

    public static int clearithBit(int n , int i) {
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static void main(String[] args) {
        int n = 16;
        int i = 2;
        System.out.println(GetithBit(n, i));
        System.out.println(SetithBit(n, i));
        System.out.println(clearithBit(10, 1));
    }
}
