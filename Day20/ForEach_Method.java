package Day20;

import java.util.Arrays;
import java.util.List;

public class ForEach_Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> obj=Arrays.asList(1,2,3,4,5);
		//System.out.println(obj);
		//List<Integer> obj1=Arrays.asList(9,7,5,3,1);
		//for(int i=0;i<5;i++)
		//{
		//System.out.println(obj1.get(i));
	//}
		obj.forEach(i->System.out.println(i));
		
	}
}
