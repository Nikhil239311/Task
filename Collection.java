package hi;

import java.util.ArrayList;

public class Collection {

	public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
 
        names.add("Nikhil");
        names.add("Sutar");
        names.add("Sushant");
        names.add("Amit");
        names.add("Suresh");
 
        for (String name : names) {
            if (name.startsWith("S")) {
                System.out.println(name);
            }
        }
    }
}
