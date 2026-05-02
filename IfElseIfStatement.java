class IfElseIfStatement{
	public static void main(String[] args) {
		int a = 10, b =20, c=35;
		System.out.println("Value of a: "+a);
		System.out.println("Value of b: "+b);
		System.out.println("Value of c: "+c);
		if((a > b) && (a > c)){
			System.out.println(a+" is greatest");
		}
		else if((b > a) && (b > c)){
			System.out.println(b+" is greatest");
		}
		else{
			System.out.println(c+" is greatest");
		}
	}
}