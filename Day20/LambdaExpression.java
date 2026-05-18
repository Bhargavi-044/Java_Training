package Day20;
interface i1
{
	void demo(int i);
}
	
public class LambdaExpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		i1 obj=(int i)->System.out.println("Developers "+i);
		obj.demo(6);

	}

}
