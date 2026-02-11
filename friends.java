public class friends {
    public static int FriendsPairing(int n){
        //base case
        if(n==1||n==2){
            return n;
        }

        //kaam


        //choice
        //single
        int fnm1=FriendsPairing(n-1);

        //pair
        int fnm2=FriendsPairing(n-2);
        int pairWays=(n-1)*fnm2;

        //totways
        int totways=fnm1+pairWays;
        return totways;
    }
    public static void main(String[] args) {
        int n=2;
        System.out.println(FriendsPairing(n));
    }
    
}
