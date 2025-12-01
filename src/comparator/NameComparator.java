package comparator;

public class NameComparator implements PersonComparator {

    @Override
    public Integer compare(Person p1, Person p2) {
        String val1=p1.getName();
        String val2=p2.getName();
        Integer diff= val1.length()-val2.length();
        return (diff<0 ? -1 : (diff>0 ? 1 :0));
    }
}
