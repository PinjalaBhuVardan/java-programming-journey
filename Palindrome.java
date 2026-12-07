public class Palindrome{
    public static void main(String[] args) {
        String s="pavan";
        String e="" ;
        for(int i=s.length()-1;i>=0;i--){
            e=e+s.charAt(i);
        }
        if(s.equals(e)){
            System.out.println("palindrome");
        }else{
            System.out.println("Not palindrome");
        }
        
    }
   
}