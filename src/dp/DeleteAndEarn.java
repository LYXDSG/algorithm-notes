package dp;


/*LC 740
* */
public class DeleteAndEarn {
    public int deleteAndEarn(int[] nums){
        int maxVal=0;
        for(int x: nums){
            if(x>maxVal) maxVal=x;
        }
        int [] points = new int[maxVal+1];
        for(int i = 0; i< nums.length; i++){
            points[nums[i]]+= nums[i];
        }
        if(points.length<3) return points[maxVal];
        int[] dp = new int[maxVal+1];
        dp[1]= points[1];
        dp[2]=Math.max(points[1], points[2]);
        for(int i = 3; i < points.length; i++){
            dp[i]=Math.max(dp[i-1],dp[i-2]+ points[i]);
        }
        return dp[maxVal];
    }
    public static void main(String[] args){
        DeleteAndEarn da =new DeleteAndEarn();
        int[] nums = {2,2,3,3,3,4};
        System.out.println(da.deleteAndEarn(nums));
    }
}
