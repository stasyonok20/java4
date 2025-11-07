import java.util.Arrays;

public class Family {

    private Parent[] members;
    private int count;

    public Family(int capacity) {
        members = new Parent[capacity];
        count = 0;
    }

    public void add(Parent member) {
        if (count < members.length) {
            members[count] = member;
            count++;
            System.out.println("Добавлен новый член семьи.");
        } else {
            System.out.println("Семья уже полная, добавление невозможно.");
        }
    }

    public void pop() {
        if (count > 0) {
            count--;
            members[count] = null;
            System.out.println("Последний добавленный член семьи удален.");
        } else {
            System.out.println("В семье никого нет, удаление невозможно.");
        }
    }

    public void displayAll() {
        System.out.println("\n Информация о семье ");
        for (int i = 0; i < count; i++) {
            members[i].display();
        }
        System.out.println("\n");
    }

    // Подсчет количества объектов каждого типа
    public void countMembers() {
        int parentCount = 0;
        int childCount = 0;
        int grandChildCount = 0;

        for (int i = 0; i < count; i++) {
            if (members[i] instanceof GrandChild) {
                grandChildCount++;
            } else if (members[i] instanceof Child) {
                childCount++;
            } else if (members[i] instanceof Parent) {
                parentCount++;
            }
        }
        System.out.println("Количество родителей: " + parentCount);
        System.out.println("Количество детей: " + childCount);
        System.out.println("Количество внуков: " + grandChildCount);
    }

    // Геттеры и сеттеры для доступа к полям
    public Parent[] getMembers() {
        return Arrays.copyOf(members, count);
    }

    public int getCount() {
        return count;
    }
}