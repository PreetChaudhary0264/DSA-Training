public class Armstrong {
    public static int count = 0;
    public static void main(String[] args) {
        isArmstrong(1000);
        System.out.println(count);
    }
    public static void isArmstrong(int range){
       if(range == 0)return;
       int totalDigits = calDigits(range);
       if(checkArm(range,range,0,totalDigits))count++;
       isArmstrong(range-1);
    }
    public static boolean checkArm(int num,int storedNum,int sum,int totalDigits){
        if(num == 0){
            return (sum == storedNum);
        }
        int digit = num % 10;
        int summ = calSum(digit,totalDigits,1);
        return checkArm(num/10,storedNum,sum+summ,totalDigits);
    }
    public static int calSum(int num,int count,int sum){
        if(count == 0)return sum;
        return calSum(num,count-1,sum * num);
    }
    public static int calDigits(int num){
        int len = String.valueOf(num).length();
        return len;
    }
}
