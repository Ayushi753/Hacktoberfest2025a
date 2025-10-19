import java.util.*;
class PresentInArray {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any number");
        int a[]=new int [5];
        for(int x=0; x<5; x++)
        {
            a[x]=sc.nextInt();
        }
        System.out.println("Enter any number");
        int n=sc.nextInt();
        int flag=0;
        for( int x=0; x<5; x++)
        {
            if (a[x]==n)
            {
              flag=1;
              break;
            }
        }
        if (flag==1)
        {
            System.out.println("number is prsent");
        }
        else 
        {
            System.out.println("number is not present");
        }


    }  
}
