import java.util.*;
public class seating{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long facto=1;
        for(int i=1;i<n;i++){
            facto=facto*i;

        }
        long answer=2 * facto;
        System.out.println(answer);
    }

}