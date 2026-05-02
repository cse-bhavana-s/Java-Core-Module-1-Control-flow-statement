class Example3{
	public static void main(String[] args) {
		System.out.println("Display uppercase vowels in forward series,lowercase consonants in backward series");
		System.out.println("-----------------------------------------------");
		System.out.print("Uppercase Vowels in forward series: ");
		char uc='A';
		while(uc <= 'Z'){
			if((uc=='A')||(uc=='E')||(uc=='I')||(uc=='O')||(uc=='U')){
				System.out.print(" "+uc);
			}	
			uc++;
		}
		System.out.println();
		System.out.print("Lowercase consonants in backward series: ");
		char lc='z';
		while(lc >= 'a'){
			if((lc!='u')&&(lc!='o')&&(lc!='i')&&(lc!='e')&&(lc!='a')){
				System.out.print(" "+lc);
			}	
			lc--;
		}
	}
}