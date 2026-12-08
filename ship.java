import java.util.*;
public class ship {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        int arr1[]=new int[t];
        int arr2[]=new int[t];

        for(int i=0;i<t;i++){
            arr1[i]=sc.nextInt();


        }
        for(int j=0;j<t;j++){
            arr2[j]=sc.nextInt();

            
        }

        int max=0;
        int sum=0;

        for(int i=0;i<t;i++){
            sum=sum+arr1[i]-arr2[i];
            max=Math.max(sum,max);
        }
        System.out.println(sum+arr1[t-1]);

        
    }

    
}
