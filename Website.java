import java.util.Scanner;
class Website{
public static void main(String args[])
{
Scanner s =new Scanner(System.in);
System.out.println("Enter website:");
String domain=s.nextLine();
String ext=domain.substring(domain.lastIndexOf(".")+1);
switch(ext)
{
case "com":System.out.println("commercial");
	break;
case "org":System.out.println("organizer");
	break;
case "net":System.out.println("Network");
	break;
default:System.out.println("Invalid");
}
}
}

