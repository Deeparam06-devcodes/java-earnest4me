
public class JavaBasics {

    public static void main(String[] args) {
        int a = 25;
        int b = 10;
        int age = 20;
        int studentAge = 21;
        String name = "Deepa";
        double eg = 95.43;
        char c = 'R';
        boolean value = true;
        String firstName = "Deepa";
        String lastName = "Ramki";
        System.out.println("Concatenation opn result is:" + (firstName + lastName));
        System.out.println(age);
        System.out.println(studentAge);
        System.out.println(name);
        System.out.println(eg);
        System.out.println(c);
        System.out.println(value);
        System.out.println("Additon result is:" + (a + b));
        System.out.println("Subtraction result is:" + (a - b));
        System.out.println("Multiple result is:" + (a * b));
        System.out.println("Div result is:" + (a / b));
        System.out.println("Modulo - remainder  result is:" + (a % b));
        //Number + Number = Addition
        //Number + String = Concatenation

        //Eg input:
        int price = 100;
        int quantity = 3;

        System.out.println(price + quantity + " items");
        System.out.println("Total: " + price * quantity);
        System.out.println("Total: " + (price + quantity));

    }
}
