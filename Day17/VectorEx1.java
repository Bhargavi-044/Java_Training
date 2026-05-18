package Day17;

import java.util.Vector;
import java.util.List;

public class VectorEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Integer> l=new Vector<>(); 
		l.add(10);
		l.add(20);
		l.add(30);
		System.out.println(l);
		l.add(2,12);
		System.out.println(l);
		l.addFirst(90);
		System.out.println(l);
		l.addLast(70);
		System.out.println(l);
		l.remove(0);
		System.out.println(l);
		//l.clear();
		//System.out.println(l);
	    System.out.println(l.get(2));
	    l.set(0, 15);
	    System.out.println(l);
	    System.out.println(l.size());
	    l.removeFirst();
	    System.out.println(l);
	    l.removeLast();
	    System.out.println(l);
	    System.out.println(l.isEmpty());
	    System.out.println(l.contains(80));
	    System.out.println(l.reversed());
	    System.out.println(l.equals(100));
	    
	   

	}



	}


