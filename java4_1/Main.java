public class Main {
    public static void main(String[] args) {
        Family family = new Family(5);

        Parent parent = new Parent();
        Child child = new Child();
        GrandChild grandChild = new GrandChild();

        family.add(parent);
        family.add(child);
        family.add(grandChild);
        family.add(new Child());

        family.displayAll();

        family.countMembers();

        System.out.println("\n Удаление ");
        family.pop();
        family.displayAll();

        System.out.println(" Добавление,если уже есть 5 ");
        family.add(new Parent());
        family.add(new Parent());
        family.add(new Parent()); 
    }
}