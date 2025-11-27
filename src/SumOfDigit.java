public class SumOfDigit {
    public static void main(String[] args) {
        int ans = sumOfDigit(123,0);
        sum(123,0);
        System.out.println(ans);
    }
    public static int sumOfDigit(int num,int sum){

        if(num == 0)return sum;
        int mod = num % 10;
        return sumOfDigit(num/10,sum+mod);
    }
    public static void sum(int num,int sum){

        if(num == 0) {
            System.out.println(sum);
            return;
        }
        int mod = num % 10;
        sum(num/10,sum+mod);
    }
}
