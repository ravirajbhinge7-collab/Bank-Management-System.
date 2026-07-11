package demo.java;
import java.util.ArrayList;

public class arraylist {

	public static void main(String[] args) {
		
		
		ArrayList list=new ArrayList();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add(10);
		list.add(20);
		list.add(50);
		
		
		System.out.println(list);
		int a=10;
		int counter=0;
		for(int i=0;i<list.size();i++)
		{
			if(list.get(i).equals(a))
			{
				counter++;
			}
			if(counter==2)
			{
				System.out.println("index:"+i);
			}
		}
	}
}

				
		
		
		
		
		
		
	
		
		
		
		
	

		
		
		
		
		
	
	




