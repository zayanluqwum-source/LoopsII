import java.util.Scanner;
class Main2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number to get the prime factors for:");
        int x=sc.nextInt();
        for(int div=2;div*div<=x;div++){
            while (x%div==0) {
                System.out.println(div+"");
                x=x/div;
            }
        }
        if (x!=1){
            System.out.println(x);
        }
        //close scanner
         sc.close();
    }
}