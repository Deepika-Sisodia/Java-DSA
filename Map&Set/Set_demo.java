import java.util.*;

public class Set_demo{
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(31);
        set.add(7);
        set.add(-3);
        set.add(11);
        set.add(39);
        set.add(80);
        System.out.println(set);
        System.out.println(set.contains(1));
        System.out.println(set.remove(11));
        System.out.println(set);

        TreeSet<Integer> set1 = new TreeSet<>(); //doesn't preserve order //null allowed as a key
		//add
		set1.add(70);
		set1.add(79);
		set1.add(78);
		set1.add(75);
		System.out.println(set1);

		
		LinkedHashSet<Integer> set2 = new LinkedHashSet<>(); //doesn't preserve order //null allowed as a key
		//add
		set2.add(70);
		set2.add(79);
		set2.add(78);
		set2.add(75);
		System.out.println(set2);

        for(int x:set) {  //for-each
			System.out.print(x+" ");
		}
		System.out.println();
		for(int x:set1) {  //for-each
			System.out.print(x+" ");
		}
		System.out.println();
		for(int x:set2) {  //for-each
			System.out.print(x+" ");
		}
		System.out.println();
    }
}