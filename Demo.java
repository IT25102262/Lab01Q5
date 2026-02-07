public class Demo{
	public static void main(String[] args){
		
		Calculator cal = new Calculator();

		int part1 = cal.multiply(3, 4);
		int part2 = cal.multiply(5, 7);
		int part3 = cal.add(part1, part2);
		int part4 = cal.square(part3);
		
		int part5 = cal.add(4, 7);
		int part6 = cal.add(8, 3);
		int part7 = cal.square(part5);
		int part8 = cal.square(part6);
		int part9 = cal.add(part7, part8);
		
		System.out.println("(3 * 4 + 5 * 7 ) ^ 2 = " + part4);
		System.out.print("(4 * 7) ^ 2 + (8 + 3) ^ 2 = " + part9);
		
	}
}
class Calculator{
	public static int add(int i, int m){
		return  i + m;
	} 
	public static int multiply(int i, int m){
		return  i * m;
	}
	public static int square(int i){
		return  i * i;
	}
	
}
	