public class MultiBranch {
    public static void main(String[] args) {
        tree(5);
    }
    static void tree(int num){
        if(num <= 0)return;
        System.out.println("Pre Call" + num);
        tree(num-1);
        System.out.println("Between Call" + num);
        tree(num-2);
        System.out.println("Post Call" + num);
    }
}
