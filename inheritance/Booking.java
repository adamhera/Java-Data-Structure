class Booking
  {  private String person;    // eg: Zawawi Abd. Wahab
    private String room_no;    // eg: A425
    private int hour, minute;    // eg: 14 35 for 2:35pm
    protected int day, month, year;   // eg : 22 7 2004

    //default constructor
    public Booking(String nm,String room,int hr,int min)
    {
		person = nm;
		room_no = room;
		hour = hr;
		minute = min;
	}
	//storer
    public void set_booking(String nm,String room,int hr,int min)
    {
		person = nm;
		room_no = room;
		hour = hr;
		minute = min;
	}

    // retrievers
    public String theperson() { return person;}
    public String theroom() { return room_no;}
    public int thehour() {return hour;}
    public int theminute () {return minute;}


  }