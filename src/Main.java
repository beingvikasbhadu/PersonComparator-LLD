import comparator.AgeComparator;
import comparator.NameComparator;
import comparator.Person;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            Person p1=new Person("johny",20);
            Person p2=new Person("Aman",30);
            Person p3=new Person("zebraji",10);
        List<Person> listOfPerson=new ArrayList<>();
        listOfPerson.add(p1);
        listOfPerson.add(p2);
        listOfPerson.add(p3);
//        System.out.println("Before:"+listOfPerson);
//        Collections.sort(listOfPerson, new AgeComparator()::compare);
//        System.out.println("After:"+listOfPerson);

        System.out.println("Before:"+listOfPerson);
        Collections.sort(listOfPerson, new NameComparator()::compare);
        System.out.println("After:"+listOfPerson);

    }
}