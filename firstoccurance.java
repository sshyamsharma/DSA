public class firstoccurance {
    public static int First_occur(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return First_occur(arr,key, i+1);

    }
    public static void main(String[]args){
        int arr[]={8,3,6,9,5,10,2,5,3};
        int key=8;
        System.out.println(First_occur(arr, key,0));
    }
}
