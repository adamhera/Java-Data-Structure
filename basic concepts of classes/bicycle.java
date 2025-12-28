//basic concepts of classes

public class bicycle{
	//Data member
	private String ownerName;

	//Method
	//Constructor: intialzes the data member
	public bicycle() {
		ownerName = "Unknown";
	}

	//returns the name of this bicycle's owner
	public String getOwnerName(){
		return ownerName;
	}

	//Assign the name of this bicycle's owner
	public void setOwnerName(String name) {
		ownerName =  name;
	}
}
