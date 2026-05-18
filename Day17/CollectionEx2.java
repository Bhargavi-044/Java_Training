package Day17;

import java.util.LinkedList;
import java.util.List;

public class CollectionEx2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> l=new LinkedList<>(); 
		l.add("Abhi");
		l.add("Afiya");
		l.add("Anu");
		System.out.println(l);
		l.add(2,"Anusha");
		System.out.println(l);
		l.addFirst("Arpitha");
		System.out.println(l);
		l.addLast("Arun");
		System.out.println(l);
		l.remove(0);
		System.out.println(l);
		//l.clear();
		//System.out.println(l);
	    System.out.println(l.get(2));
	    l.set(0, "Bharath");
	    System.out.println(l);
	    System.out.println(l.size());
	    l.removeFirst();
	    System.out.println(l);
	    l.removeLast();
	    System.out.println(l);
	    System.out.println(l.isEmpty());
	    System.out.println(l.contains("Bharath"));
	    System.out.println(l.reversed());
	    System.out.println(l.equals("Arun"));
	    
	   



	}

}
