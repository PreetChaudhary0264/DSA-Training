public class gridGame {
    static int n,m;
    public static void main(String[] args) {
        int[][] grid = new int[n][m];
        int ans = solve(0,0,grid);
        System.out.println(ans);
    }
    public static int solve(int i,int j,int[][] grid){
        if(i == n-1 && j == m-1)return 1;
        if(i < 0 || j < 0 || i >= n || j >= n)return 0;

        int down = solve(i+1,j,grid);
        int right = solve(i,j+1,grid);
        return down + right;
    }
}
