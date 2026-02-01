import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        Scanner xy=new Scanner(System.in);
        int a=xy.nextInt();
        for (int b=1;b<a;b++){
            int n=xy.nextInt();
            int count=0;
            for(int div=2;div*div<=n;div++){
                if(n%div==0){
                    count++;
                    break;
                }
            }
            if(count==0){
                System.out.println("The number is a prime number");
            }else{
                System.out.println("The number is not a prime number");
           }     
        }
        xy.close();
    }
}           