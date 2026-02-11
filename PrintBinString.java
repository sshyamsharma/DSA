public class PrintBinString {
    public static void PrintbinaryString(int n,int lastplace,String str){
        //base case
        if(n==0){
            System.out.println(str);
            return;
        }
        //kaam
        PrintbinaryString(n-1,0,str+ "0");
        if(lastplace==0){
            PrintbinaryString(n-1,1, str+ "1");
        }

        
    }
    public static void main(String[] args) {
        PrintbinaryString(3, 0, "");
    }
    
}
