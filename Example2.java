class Example2{
	public static void main(String[] args) {
		System.out.println("Display digits,uppercase,lowercase alphabets");
		System.out.println("-----------------------------------------------");
		System.out.print("Digits: ");
		for ( char ch='0';ch <= '9' ;ch++ ) {
				System.out.print(" "+ch);
		}
		System.out.println();
		System.out.print("Uppercase alphabets: ");
		char uc='A';
		while(uc <= 'Z'){
				System.out.print(" "+uc);
				uc++;
		}
		System.out.println();
		System.out.print("Lowercase alphabets: ");
		char lc='a';
		do{
				System.out.print(" "+lc);
				lc++;
		}while(lc <= 'z');
    }
}