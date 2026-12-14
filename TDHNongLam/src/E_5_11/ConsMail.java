package E_5_11;
/**
 * This is a class Information about the list of mail messages that has at least one mail
 *@author NguyenVanThai
 *ID:2611130213
 */
public class ConsMail implements IListMailMessage {
	/**
	 * properties
	 */
	private Mail_Info first;
	private IListMailMessage rest;
	/**
	 * constructor
	 * @param first
	 * @param rest
	 */
	public ConsMail(Mail_Info first, IListMailMessage rest) {
		this.first = first;
		this.rest = rest;
	}
	/**
	 * Produce a new list of the mails of this list sorted by date, from the earliest to the latest
	 * @return sortedList--(IListMailMessage)
	 * Example:
	 * Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
	 * Mail_Info m2 = new Mail_Info("Thai", new Date(25, 10, 2000), "tam biet");
	 * IListMailMessage l = new ConsMail(m1, new ConsMail(m2, new MTMail()));
	 * l.sortByDate() => new ConsMail(m2, new ConsMail(m1, new MTMail()))
	 */
	@Override
	public IListMailMessage sortByDate() {
		return this.rest.sortByDate().insertInByDate(this.first);   // sắp xếp phần còn lại rồi chèn first vào đúng chỗ
	}
	/**
	 * Insert the given mail into this list (already sorted by date) keeping the order
	 * @param e
	 * @return sortedList--(IListMailMessage)
	 * Example:
	 * Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
	 * Mail_Info m2 = new Mail_Info("Thai", new Date(25, 10, 2000), "tam biet");
	 * IListMailMessage l = new ConsMail(m1, new MTMail());
	 * l.insertInByDate(m2) => new ConsMail(m2, new ConsMail(m1, new MTMail()))
	 */
	@Override
	public IListMailMessage insertInByDate(Mail_Info e) {
		if(e.hasDateLower(this.first)) {
			return new ConsMail(e, this);
		}
		else {
			return new ConsMail(this.first,this.rest.insertInByDate(e));
		}
	}
	/**
	 * Check whether the given object is a list with the same mails in the same order
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
	 * IListMailMessage l = new ConsMail(m1, new MTMail());
	 * l.equals(new ConsMail(m1, new MTMail())) => true
	 * l.equals(new MTMail()) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof ConsMail))
			return false;
		else {
			ConsMail that = (ConsMail) obj;
			return this.first.equals(that.first)&&
					this.rest.equals(that.rest);
		}
	}
	/**
	 * Produce the text of this list, each mail is on its own line
	 * @return text--(String)
	 * Example:
	 * Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
	 * IListMailMessage l = new ConsMail(m1, new MTMail());
	 * l.toString() => "nguoi gui :Thai,vao ngay 23/10/2008,noi dung :xin chao\n"
	 */
	@Override
	public String toString() {
		return this.first + "\n" +this.rest;
	}
}