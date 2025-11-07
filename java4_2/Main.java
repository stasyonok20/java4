public class Main {
    public static void main(String[] args) {
        ComplexNumber number1 = new ComplexNumber(3.0, 4.0);
        
        System.out.println("Комплексное число: " + number1);

        double modulus1 = number1.calculateModulus();
        System.out.println("Модуль числа: " + modulus1);

        ComplexNumber number2 = new ComplexNumber(5.0, -12.0);
        
        System.out.println("Комплексное число: " + number2);

        double modulus2 = number2.calculateModulus();
        System.out.println("Модуль числа: " + modulus2);
        
        number1.setReal(6.0);
        number1.setImaginary(8.0);
        
        System.out.println("Новое комплексное число: " + number1);
        
        double newModulus = number1.calculateModulus();
        System.out.println("Модуль: " + newModulus);
    }
}