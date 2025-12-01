package comparator;

public class AgeComparator implements PersonComparator {

        public Integer compare(Person p1, Person p2) {
            Integer val1=p1.getAge();
            Integer val2=p2.getAge();
            Integer diff= val1-val2;
            return (diff<0 ? -1 : (diff>0 ? 1 :0));
        }

}
