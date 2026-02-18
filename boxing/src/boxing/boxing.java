package boxing;

public class boxing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 89;
		Integer b = Integer.valueOf(a);    //explicit boxing
		System.out.println(b);             //primitive to wrapper class
		
		int c = 01;
		Integer ob= c;                     //auto boxing
		System.out.println(ob);
		
		Integer d = Integer.valueOf(8);   //explicit unboxing
		int e = d.intValue();            //converting to wrapper class to int
		System.out.println(e);

		Integer f = 9;
		int g = f;
		System.out.println(g);           //auto unboxing
		
		String h = "8f";               //string to float (primitive)
		float num = Float.parseFloat(h);
		System.out.println(num);
		
		Integer r = 69;                 //string to class
		String n = r.toString();
		System.out.println(n);
		
		int x = 130 ;                   //Explicit type-casting
		byte y = (byte) x;
		System.out.println(y);
		
		int j = 170;                   //implicit int to float
		float z = j;
		System.out.println(z);
		
		long l = 12345L;               //explicit long to byte
		byte s = (byte) l;
		System.out.println(s);
		
		float m = 3.14f;               //float to int
		int k = (int) m;
		System.out.print(k);
	}

}
