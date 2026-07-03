package packagemaker;

public class File1 {
    public void addition() {
        System.out.println("Sum is 15");
    }

    public int exponents(int base, int power) {
        int ans = 1;
        for (int i = 1; i <= power; i++) {
            ans *= base;
        }
        return ans;
    }
}
