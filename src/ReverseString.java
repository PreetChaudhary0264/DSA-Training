public class ReverseString {
    public static void main(String[] args) {

    }
    static String reverse(String str){
        if(str.length() == 0){
            return "";
        }
        String oldResult = reverse(str.substring(1));
        char newResult = str.charAt(0);
        return oldResult+newResult;
    }
}
