import java.util.List;
import java.util.ArrayList;

public class CollectionsArrayList {
    public static void main(String[] args) {
        List<Integer> ar = new ArrayList<>();

        ar.add(10);
        ar.add(20);
        ar.add(30);
        ar.add(40);
        ar.add(50);
        ar.add(2, 25);
        ar.addAll(ar);
        System.out.println(ar);

        System.out.println(ar.get(2));
        System.out.println(ar.contains(30));
        System.out.println(ar.indexOf(30));
        System.out.println(ar.lastIndexOf(30));
        System.out.println(ar.isEmpty());
        System.out.println(ar.size());

        ar.set(2, 35);
        System.out.println(ar);

        ar.remove(2);
        ar.remove(Integer.valueOf(40));
        System.out.println(ar);

        List<Integer> b = new ArrayList<>();
        b.add(100);
        b.add(200);
        ar.addAll(b);
        System.out.println(ar);

        ar.removeAll(b);
        System.out.println(ar);

        ar.retainAll(b);
        System.out.println(ar);

        ar.clear();
        System.out.println(ar);
        System.out.println(ar.isEmpty());

        ar.add(10);
        ar.add(20);
        ar.add(30);
        ar.add(40);
        ar.add(50);

        ArrayList<Integer> arrayList = (ArrayList<Integer>) ar;
        arrayList.trimToSize();
        System.out.println(arrayList);

        ArrayList<Integer> c = (ArrayList<Integer>) arrayList.clone();
        System.out.println(c);

        System.out.println(ar.toString());
        System.out.println(ar.equals(c));
        System.out.println(ar.hashCode());

        Object[] arr = ar.toArray();
        for (Object x : arr)
            System.out.println(x);
    }
}