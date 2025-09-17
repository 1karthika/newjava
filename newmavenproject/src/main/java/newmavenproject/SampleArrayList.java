package newmavenproject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

public class SampleArrayList {
	
	
public static void main(String[] args) 
		{
			ArrayList a=new ArrayList();//non-generic collection
			ArrayList<String> a1=new ArrayList();//generic collection-preferable
			a1.add("Apple");//add-predefined method
			a1.add("Orange");
			ArrayList<String>a2=new ArrayList();
			LinkedList<String>a3=new LinkedList();//Same as Arraylist only difference is storage
			a2.addAll(a1);//addAll-add complete collection//adding a1 collections into a2
			System.out.println(a2);
			System.out.println(a2.size());//prints the size of array
			System.out.println(a2.get(0));//prints the value in the array's index position
			a2.clear();
			System.out.println(a2);//clears the values in the array
			System.out.println(a2.isEmpty());//based on the values in array are present or not
			//a1.remove(0);//removes the value in this index position
			//System.out.println(a1);
			//a1.remove("Orange");//removes the object from the ArrayList
			//System.out.println(a1);
			System.out.println(a1.indexOf("Apple"));//checks the index position
			a1.set(0,"Grapes");//replacing the value in index position 0
			System.out.println(a1);
			a2.removeAll(a1);//removes a1 collections from a2
			System.out.println(a2);
			System.out.println(a1.contains("Grapes"));//checks whether the given value is present in the ArrayList or not
			//to print the values from arraylist
			for(String k:a1)//to print the elements in list form
			{
			System.out.println(k);
			}
			Iterator i=a1.iterator();//same like looping statements. Can be used only in collections
			while(i.hasNext())
			{
				System.out.println(i.next());
			}
			HashSet<Integer> a4=new HashSet();//it filters duplicate elements from the array. Whereas in Arraylist Duplicate elements are possible
			a4.add(1);
			a4.add(3);
			a4.add(3);
			System.out.println(a4);
		}
	}
	//Arraylist-no fixed size, hence dynamic array.To store objects
	//from List Interface.
	//Generic and Non-generic collections
	//Linked List-no continous memory.Whereever space is available it will store there.
	//Difference-ArrayList-Dynamic array,Linked List-Non continous Array/storage
	
	
	


