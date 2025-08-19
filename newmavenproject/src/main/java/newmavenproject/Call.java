package newmavenproject;

public class Call {

	public static void main(String[] args) {
	try
	{
		int a[]= {1,2,3};
		System.out.println(a[4]);
	int num=50/0;
	System.out.println(num);
	}
	catch(ArithmeticException e)
	{
		System.out.println("division by zero not possible" );
		System.out.println("possible");	
	}
	/*catch(ArrayIndexOutOfBoundsException e)
	{
		System.out.println("index out of bound");
	}*/
	catch(Exception e)
	{
		System.out.println("exception"+e);
	}
	finally
	{
		
			System.out.println("inside finally block");
		}
	
	System.out.println("hello");
		
		
		
		// TODO Auto-generated method stub

	}

}
