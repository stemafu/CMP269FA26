
public class BetterArrayDriver {

	public static void main(String[] args) {
		
		BetterArray<Integer> list = new BetterArray<Integer>();
		
		list.add(90);
		list.add(50);
		list.add(30);
		list.add(100);
		list.add(5);
		list.add(120);
		System.out.println("The list contains " + list.size() + " elements");
		
		for(int i = 0; i < list.size(); i++) {
			System.out.println("The value at index " + i + " is " + list.get(i));
		}
		
		

	}

}
