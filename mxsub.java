import java.util.*;
public class mxsub{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }
        int tempstart=0;
        int start=0;
        int end=0;
        int maxsum=arr[0];
        int currsum=arr[0];
        for(int i=1;i<n;i++){
            if(currsum+arr[i]>arr[i]){
                currsum=currsum+arr[i];

            }
            else{
                currsum=arr[i];
                tempstart=i;
            }
            if(currsum>maxsum){
                maxsum=currsum;
                start=tempstart;
                end=i;
            }

        }
        System.out.print(maxsum);
        for(int i=start;i<=end;i++){
            System.out.println(arr[i]+" ");
        }


    }
}