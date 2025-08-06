import java.util.Scanner;

public class Recursion {

    public void demo(int n)
    {
        System.out.println(n);
        n--;
        if (n>=0)
        {
           demo(n) ;
        }
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();
        Recursion r =new Recursion();
        r.demo(n);
    }
}
