public class Factorial {
    public static void main(String[] args) {
        int ans = petersion(145,0);
        System.out.println(ans == 145 ? "True" : "False");
    }
    public static int petersion(int num,int sum){
        if(num == 0)return sum;
        int digit = num % 10;
        int sum2 = (digit == 1) ? 1 : 0;
        while(digit > 1){
            sum2 += (digit * digit-1);
            digit--;
        }
        return petersion(num/10,sum+sum2);
    }
}
