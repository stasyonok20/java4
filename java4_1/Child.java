public class Child extends Parent {

    public Child() {
    }

    @Override
    public void display() {
        System.out.println("Это ребенок");
    }

    @Override
    public String getInfo() {
        return "Класс: Child";
    }
}