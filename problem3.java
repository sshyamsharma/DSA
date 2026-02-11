public class problem3 {
    //print the factorial of n natural number;
    public static int factorial(int n){
        if(n==0){
            return 1;
        }
        int f=factorial(n-1);
        f=n*f;
        return f;
    }
    //print the sum of first n natural number;
    public static int CalSum(int n){
        if(n==1){
            return 1;
        }
        int snm1=CalSum(n-1);
        int sn=n+snm1;
        return sn;
    }

    //print the fibannaci of nth term;
    public static int fib(int n){
        if(n==0||n==1){
            return n;
        }

        int fnm1=fib(n-1);
        int fnm2=fib(n-2);
        int fn=fnm1+fnm2;
        return fn;
    }

    //check the given array is sorted or not
    
    public static boolean isSorted(int arr[],int i){
        //base case
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        System.out.println(isSorted(arr, 0));
    }
    
}
