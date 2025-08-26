import java.util.*;
public class MinimumSteps {
    public static int solve(int n,int target){
        if(n==target) return 0;
        if(n>target+3000 || n<target-3000) return (int)1e9;

        if(n<target){
            return 1+solve(n+3,target);
        }else{
            return 1+solve(n-2,target);
        }
    }
    public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     int n=sc.nextInt();   
     int target=sc.nextInt();
     int ans=solve(n,target);
     System.out.println(ans>1e9 ? -1 : ans);
    }
}
