public class TilingProblem {
    public static int Tiling_problem(int n){
        //base case
        if(n==0||n==1){
            return 1;
        }
        //kaam
        //vertical choice
        int fnm1=Tiling_problem(n-1);

        //Horizonatl choice
        int fnm2=Tiling_problem(n-2);

        //total no.of ways
        int totways=fnm1+fnm2;   
        return totways;
    }
    public static void main(String[]args){
        System.out.println(Tiling_problem(4));
    }
    
}
