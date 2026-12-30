import java.util.*;
class palindromeStr{
public static void main(String[] args){
System.out.println("Enter String");
Scanner sc= new Scanner(System.in);
String  str=sc.next();
String org_str=str;
int leng=str.length();
String rev="";
System.out.println("length of given String is:"+leng);
for(int i=leng-1;i>=0;i--)
{
	rev=rev+str.charAt(i);
}
if(rev.equals(org_str))
{
	System.out.println("String is palindorme"+rev);
}
else
{
	System.out.println("not a palindrome string");
}
}
}

