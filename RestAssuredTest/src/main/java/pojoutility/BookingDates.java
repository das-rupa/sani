package pojoutility;

public class BookingDates {

	   public String firstname;
	    public String lastname;
	    public int totalprice;
	    public boolean depositpaid;
	    public BookingDates1 bookingdates;
	    public String additionalneeds;
	    
	    public BookingDates() {}

		public BookingDates(String firstname, String lastname, int totalprice, boolean depositpaid,
				BookingDates1 bookingdates, String additionalneeds) {
			super();
			this.firstname = firstname;
			this.lastname = lastname;
			this.totalprice = totalprice;
			this.depositpaid = depositpaid;
			this.bookingdates = bookingdates;
			this.additionalneeds = additionalneeds;
		}

		public String getFirstname() {
			return firstname;
		}

		public void setFirstname(String firstname) {
			this.firstname = firstname;
		}

		public String getLastname() {
			return lastname;
		}

		public void setLastname(String lastname) {
			this.lastname = lastname;
		}

		public int getTotalprice() {
			return totalprice;
		}

		public void setTotalprice(int totalprice) {
			this.totalprice = totalprice;
		}

		public boolean isDepositpaid() {
			return depositpaid;
		}

		public void setDepositpaid(boolean depositpaid) {
			this.depositpaid = depositpaid;
		}

		public BookingDates1 getBookingdates() {
			return bookingdates;
		}

		public void setBookingdates(BookingDates1 bookingdates) {
			this.bookingdates = bookingdates;
		}

		public String getAdditionalneeds() {
			return additionalneeds;
		}

		public void setAdditionalneeds(String additionalneeds) {
			this.additionalneeds = additionalneeds;
		}
	    
	    
}
