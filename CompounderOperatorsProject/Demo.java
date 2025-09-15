
/**
 * Demonstrate the use of Java's compound operators
 *
 * @author (evan)
 * @version (9/15/25)
 */
public class Demo
{
    public static void main(String [] args) {
        //int a = 7;
        //int b = a++; //assignment operater happening before 
        //post increment so b=7 before a= 8
        
        //a++; means + 1  post increment 
        //++a; means + 1  pre increment
        
        //a--; means - 1, but value is assigned before subtraction happens
        //--a; means - 1
        
        //a *= 5; multiplies by 5
        //a /= 5 divides by 5
        //a += 5 subtracts by 5
        // a -= 5 adds by 5
        
        int a = 7;
        int b = 2;
        int c = 1;
        int d = ++a * b-- + c;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}