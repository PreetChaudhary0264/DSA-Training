public class SearchAndReplace {
    static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) {
        searchAndReplace(0,"hello",'l','o');
        System.out.println(sb.toString());
    }
    public static void searchAndReplace(int idx,String str,char search,char replace){
        if(idx == str.length())return;

        char ch = str.charAt(idx);
        if(ch != search){
            sb.append(ch);
        }
        searchAndReplace(idx+1,str,search,replace);
    }
}
