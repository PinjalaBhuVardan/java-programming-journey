class sort{

    public static void main(String args[])
{
    int arr[]={1,3,2,4,56,8};
 
    int max=arr[0];
    for(int i=1;i<arr.length;i++){
        if(max<arr[i]){
            max=arr[i];
        }
    }
    System.out.println(max);
}
}



