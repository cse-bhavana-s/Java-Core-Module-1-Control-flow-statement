class Example5{
	public static void main(String[] args) {
		System.out.print("Display digits sum & product,even digit sum & product ");
		System.out.println("and odd digit sum & product separately from number");
		System.out.println("-----------------------------------------------");
		int n = 12345, rem = 0;
		System.out.println("number: "+n);
		int digitsum = 0, digitproduct = 1;
		int evensum = 0, evenproduct = 1;
		int oddsum = 0, oddproduct = 1;
		for(int t=n;t>0;t=t/10){
            rem=t%10;
            digitsum += rem;
            digitproduct *= rem;
        }
        System.out.println("digit sum: "+digitsum);
        System.out.println("digit product: "+digitproduct);
        for(int t=n;t>0;t=t/10){
            rem=t%10;
            if(rem % 2 == 0)
            {
                evensum += rem;
                evenproduct *= rem;
            }
        }
        System.out.println("even digit sum: "+evensum);
        System.out.println("even digit product: "+evenproduct);
        for(int t=n;t>0;t=t/10){
            rem=t%10;
            if(rem % 2 != 0)
            {
                oddsum += rem;
                oddproduct *= rem;
            }
        }
        System.out.println("odd digit sum: "+oddsum);
        System.out.println("odd digit product: "+oddproduct);

	}
}