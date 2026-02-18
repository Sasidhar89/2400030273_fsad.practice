package linearSearch;

public class LinearSearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int key = sc.nextInt();
		boolean found = false;

		for (int i = 0; i < n; i++) {
		    if (arr[i] == key) {
		        found = true;
		        break;
		    }
		}
		System.out.println(found ? "Found" : "Not Found");


	}

}
