class LargerRoom extends Booking{
  private String authorizedPerson;
  //normal constructor
  public LargerRoom(String nm,String room,int hr,int min, String ap)
  {
	  set_booking(nm, room, hr, min);
	  authorizedPerson = ap;
  }


  //retriever
  public String getTheauthorizedperson() {return authorizedPerson;}

  public String toString ()
  {
	  String info = "\nName: "+ theperson();
	  info += "\nRoom number: "+ theroom();
	  info += "\nBooking time: "+thehour()+" "+theminute();
	  info += "\nDesignation: "+ authorizedPerson;
	  return info;
  }


}
