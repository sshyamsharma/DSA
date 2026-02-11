public class lastoccurance {
    public static int Last_Occr(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
       int isfound=Last_Occr(arr, key, i+1);
       if(isfound==-1&&arr[i]==key){
        return i;
       }
       return isfound;
    }
    public static void main(String[]args){
        int arr[]={8,3,6,9,5,10,2,5,3};
        System.out.println(Last_Occr(arr, 4,0 ));
    }
    
}
