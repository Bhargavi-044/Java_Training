package Day21;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class All_in_one_StreanAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l=Arrays.asList(1,2,3,4,5,6);
		int r =l.stream().filter( i-> i%2==0).map(n->n*2).reduce(0, (n, k)->n+k);//after adding the value, we store it in one value, hence declared r
		System.out.println(r);
	}

}
