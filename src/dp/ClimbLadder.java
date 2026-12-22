package dp;
/*LC 70
* */
public class ClimbLadder {
    public int climbLadder(int n ){
        if(n<3) return n;
        int[] dp = new int[n+1];
        dp[1]=1;
        dp[2]=2;
        for(int i =3;i<n+1;i++){
            dp[i] = dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
    public static void main(String[] args){
        ClimbLadder cl = new ClimbLadder();
        System.out.println(cl.climbLadder(7));
    }
}
