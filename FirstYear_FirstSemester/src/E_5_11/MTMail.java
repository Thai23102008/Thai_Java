package E_5_11;

public class MTMail implements IListMailMessage {

	@Override
	public IListMailMessage sortByDate() {
		// TODO Auto-generated method stub
		return new MTMail();
	}

	@Override
	public IListMailMessage insertInByDate(Mail_Info e) {
		// TODO Auto-generated method stub
		return new ConsMail(e, new MTMail());
	}
	@Override
	public boolean equals(Object obj) {
		// TODO Auto-generated method stub
		if (obj == null || !(obj instanceof MTMail))
			return false;
		else {
			return true;
		}
	}
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "";
	}
	

}
