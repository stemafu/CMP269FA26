import java.util.Iterator;

public class LinkedListDriver {

	public static void main(String[] args) {
		// Here I am creating an empty linkedlist object called list
		LinkedList<Integer> list = new LinkedList<Integer>();
		System.out.println("Size should return 0 " + list.size());
		list.add(90);
		list.add(40);
		list.add(50);
		list.add(75);
		
		System.out.println("Size should return 4 after adding 4 elements, size = " + list.size());
		list.add(105);
		System.out.println("Size should return 5 after adding 5 elements, size = " + list.size());

		System.out.println("get(0) should return 90 " + list.get(0));
		
		for(int i = 0; i < list.size(); i++) {
			System.out.println("get( " + i + " ) " + list.get(i));
		}
		
		System.out.println("replace(76, 2) should return 50 " + list.replace(76, 2));

		
		
		Iterator<Integer> it = list.iterator();
		
		
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		
		
		
		
		list.add(500, 0);
		System.out.println();
		for(int i = 0; i < list.size(); i++) {
			System.out.println("get( " + i + " ) " + list.get(i));
		}
		
		list.add(600, 6);
		System.out.println();
		for(int i = 0; i < list.size(); i++) {
			System.out.println("get( " + i + " ) " + list.get(i));
		}	
		
		list.add(35, 2);
		System.out.println();
		for(int i = 0; i < list.size(); i++) {
			System.out.println("get( " + i + " ) " + list.get(i));
		}	
		
		
		System.out.println("removed " + list.remove(0));
		
		System.out.println();
		for(int i = 0; i < list.size(); i++) {
			System.out.println("get( " + i + " ) " + list.get(i));
		}	
		
		
		System.out.println("removed " + list.remove(3));
		System.out.println();
		for(int i = 0; i < list.size(); i++) {
			System.out.println("get( " + i + " ) " + list.get(i));
		}	
		
		
		System.out.println("removed " + list.remove(5));
		System.out.println();
		for(int i = 0; i < list.size(); i++) {
			System.out.println("get( " + i + " ) " + list.get(i));
		}			
		
	}

}
