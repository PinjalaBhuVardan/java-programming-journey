import java.util.Scanner;
class Menu{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("MENU");
System.out.println("====");
System.out.println("ADD");
System.out.println("SUB");
System.out.println("MUL");
System.out.println("DIV");

System.out.println("Enter two numbers:");
int a=s.nextInt();
int b=s.nextInt();
System.out.println("Enter the option:");
String opt=s.next();
opt=opt.toUpperCase();
switch(opt){
case "ADD":System.out.println("Addition of given numbers:"+(a+b));
	   break;
case "SUB":System.out.println("Subtraction of given numbers:"+(a-b));
	   break; 
case "MUL":System.out.println("Multiplication of given numbers:"+(a*b));
	   break;
case "DIV":System.out.println("Division of given numbers:"+(a/b));
	   break;
default:System.out.println("Invalid");
	break;
}
}
}