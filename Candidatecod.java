import java.util.*;

public class CandidateCode {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n =sc.nextInt();
        
        int[] next=new int[n+1];
        for(int i=1;i<=n;i++) {
             next[i]=sc.nextInt();
        }
        
        boolean[] visited =new boolean[n+1];
        int cycleCount=0;
        
        for(int i=1;i<=n;i++){
           if(!visited[i]){
           cycleCount++;
           int j=i;
           while(!visited[j]){
                visited[j]=true;
                j=next[j];
          }
        }
    }
    System.out.println(cycleCount);
}
}    