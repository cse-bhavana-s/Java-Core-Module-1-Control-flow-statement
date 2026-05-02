class Example4{
	public static void main(String[] args) {
		System.out.println("Display digits,even and odd digit separately from number");
		System.out.println("-----------------------------------------------");
		int n = 12345;
		System.out.println("number: "+n);
		System.out.print("Digits: ");
		for (int t=n;t>0 ;t=t/10 ) {
			System.out.print(t%10);
		}
		System.out.println();
		System.out.print("Even Digits: ");
		for (int t=n;t>0 ;t=t/10 ) {
			int rem = t%10;
			if (rem%2 == 0) {
				System.out.print(" "+rem);
			}
		}
		System.out.println();
		System.out.print("Odd Digits: ");
		for (int t=n;t>0 ;t=t/10 ) {
			int rem = t%10;
			if (rem%2 != 0) {
				System.out.print(" "+rem);
			}
		}
	}
}