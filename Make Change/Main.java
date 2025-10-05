public class Main {

    public static void main(String[] args) {
        try {
            Customer c=new Customer("Hasnain", 101, 1000, 450);
           System.out.println(c);
        } catch (Exception e) {
            System.out.println("errror");
        }
    }
}