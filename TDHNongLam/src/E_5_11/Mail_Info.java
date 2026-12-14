package E_5_11;
/**
 * This is a class Information about the mail message
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Mail_Info {
	/**
	 * properties
	 */
	private String name;
	private Date date;
	private String content;
	/**
	 * constructor
	 * @param name
	 * @param date
	 * @param content
	 */
	public Mail_Info(String name, Date date, String content) {
		this.name = name;
		this.date = date;
		this.content = content;
	}
	/**
	 * Check whether the date of this mail is earlier than the date of the given mail
	 * @param that
	 * @return result--(boolean)
	 * Example:
	 * Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
	 * Mail_Info m2 = new Mail_Info("Thai", new Date(25, 10, 2000), "tam biet");
	 * m2.hasDateLower(m1) => true
	 * m1.hasDateLower(m2) => false
	 */
	public boolean hasDateLower(Mail_Info that) {
		if(this.date.islow(that.date)) {
			return true;
		}
		else {
			return false;
		}
	}
	/**
	 * Check whether the given object is a mail with the same sender, date and content
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
	 * m1.equals(new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao")) => true
	 * m1.equals(new Mail_Info("Thai", new Date(23, 10, 2008), "hello")) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Mail_Info))
			return false;
		else {
			Mail_Info that = (Mail_Info) obj;
			return this.name.equals(that.name)&&
					this.date.equals(that.date)&&
					this.content.equals(that.content);
		}
	}
	/**
	 * Produce the text of this mail with the sender, the date and the content
	 * @return text--(String)
	 * Example:
	 * Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
	 * m1.toString() => "nguoi gui :Thai,vao ngay 23/10/2008,noi dung :xin chao"
	 */
	@Override
	public String toString() {
		return "nguoi gui :"+this.name +",vao ngay "+this.date +",noi dung :"+this.content;
	}
}