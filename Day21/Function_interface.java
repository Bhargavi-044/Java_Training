package Day21;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;



public class Function_interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l=Arrays.asList(1,2,3,4,5);
		Consumer<Integer> obj = (i)->System.out.println(i);
		l.forEach(obj);

	}

}
