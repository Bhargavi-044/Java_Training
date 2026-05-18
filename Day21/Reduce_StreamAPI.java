package Day21;

import java.util.Arrays;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.stream.Stream;


public class Reduce_StreamAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> l=Arrays.asList(1,2,3,4,5,6);
		Stream<Integer> s1 =l.stream();
		
		
		Stream<Integer> s2 =s1.filter( i-> i%2==0);
		Stream<Integer>s3=s2.map(n->n*2);
		
			
		int r=s3.reduce(0, (n, k)->n+k);//after adding the value, we store it in one value, hence declared r
		System.out.println(r);

	}

}
