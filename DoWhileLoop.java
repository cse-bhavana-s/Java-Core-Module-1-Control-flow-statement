class DoWhileLoop{
	public static void main(String[] args) {
		System.out.println("Displaying digits from 0-9 using do-while loop");
		char d = '0';
		do {
			System.out.print(d+" ");
			d++;
		}while (d <= '9');
		System.out.println();
	}
}