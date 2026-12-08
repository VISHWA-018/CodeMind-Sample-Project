import java.util.*;
public class oddlen{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] arr=new String[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.next();
        }
        String longest="";
        for(String s:arr){
            if(s.length()%2!=0 && s.length()>longest.length()){
                longest=s;
                
            }
        }
       
        if(longest.isEmpty()){
                System.out.print("better luck next time");
            }
            else{
                System.out.println(longest);
            }
        }
        
    } 

