//TOPIC - JAVA APP

public class motocycle {

	//Data members
	private String ownerName;

	//Constructor; initiaziles the data member
	//Default constructor
	public motocycle(){
		ownerName = "unkwown";
	}

	//Returns the name of this motocycle's owner
	public String getOwnerName(){
		return ownerName;
	}

	//Assigns the name of this motocycle's owner
	public void setOwnerName(String name){
		ownerName = name;
	}
}



