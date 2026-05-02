class SwitchStatement{
	public static void main(String[] args) {
		System.out.println("Start");
		int x = 2;
		switch(x){
		case 1: System.out.println("Statement-1");
			break;
		case 2: System.out.println("Statement-2");
			break;
		case 3: System.out.println("Statement-3");
			break;
		default: System.out.println("Statement-4");
			break;
		}
		System.out.println("Stop");
	}
}