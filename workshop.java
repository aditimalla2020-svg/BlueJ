
/**
 * Write a description of class workshop here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class workshop
{
    int age; 
    static int qty; 
    public static void main (String[] args)
    {
        //<className> <variable>= new <className>();
        int age= 18;
        workshop v1= new workshop(); // calling instance variable in static method
        System.out.println(v1.age);
        System.out.println(workshop.qty);
        System.out.println("third week");
    }
}