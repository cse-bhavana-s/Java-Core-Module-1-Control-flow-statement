class Example1{
	public static void main(String[] args) {
		System.out.println("Display even and odd digit separately from 1-10");
		System.out.println("-----------------------------------------------");
		System.out.print("Even Numbers: ");
		for (int i=1;i<=10 ;i++ ) {
			if(i%2 == 0){
				System.out.print(" "+i);
			}
		}
		System.out.println();
		System.out.print("Odd Numbers: ");
		for (int i=1;i<=10 ;i++ ) {
			if(i%2 != 0){
				System.out.print(" "+i);
			}
		}
	}
}