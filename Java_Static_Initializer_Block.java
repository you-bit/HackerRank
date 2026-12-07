import java.util.*;

public class Java_Static_Initializer_Block {
    static int B;
    static int H;
    static boolean b=true;
    static {
            Scanner sc = new Scanner(System.in);
            B = sc.nextInt();
            H = sc.nextInt();
            sc.close();
            
            if( B<=0 || H<=0){
                b = false;
                System.out.println("java.lang.Exception: Breadth and height must be positive");
            }
        }
        

    public static void main(String[] args) {
        
        if(b){
            int area = B*H;
            System.out.println(area);
        }
        
    }
}