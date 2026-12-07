import java.util.Arrays;
class BinarySearch
{
    public static void main(String args[])
    {
        int a[]={23,13,3,43,1};
        int key=6;
        Arrays.sort(a);
        System.out.println(key+"Found in array"+ Arrays.binarySearch(a, key));
        
    }
}