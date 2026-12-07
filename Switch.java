
import java.util.*;
class Switch
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a choice:");
        String choice =s.nextLine();
        switch(choice)
        {
            case "m":
            System.out.println("monday");
            break;
            case "t":
            System.out.println("tuesday");
            break;
            case "w":
            System.out.println("wednesday");
            break;
            case "th":
            System.out.println("thursday");
            break;
            case "f":
            System.out.println("friday");
            break;
            case "s":
            System.out.println("saturday");
            break;
            case "su":
            System.out.println("sunday");
            break;
        }
    }
}