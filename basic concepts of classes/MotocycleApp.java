class MotocycleApp{

	public static void main(String[]args){
		motocycle moto1, moto2;
		String owner1, owner2;

		//create an object and assign values
		moto1 = new motocycle();
		moto1.setOwnerName("Adam hera"); //moto1. is void method

		moto2 = new motocycle();
		moto2.setOwnerName("Taksuria"); //moto2. is void method

		//Output the information
		owner1 = moto1.getOwnerName();
		owner2 = moto2.getOwnerName(); // moto1. and moto2. is return method

		System.out.println(owner1 + " owns a motocycle");
		System.out.println(owner2 + " also a motocycle");
	}
}

