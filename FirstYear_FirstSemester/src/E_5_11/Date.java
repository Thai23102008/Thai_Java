package E_5_11;
/**
 * This is a class Information about the date
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Date {
	/**
	 * properties
	 */
	private int day;
	private int month;
	private int year;
	/**
	 * constructor
	 * @param day
	 * @param month
	 * @param year
	 */
	public Date(int day, int month, int year) {
		this.day = day;
		this.month = month;
		this.year = year;
	}
	/**
	 * Check whether this date is earlier than the given date
	 * @param that
	 * @return result--(boolean)
	 * Example:
	 * Date d1 = new Date(23, 10, 2008);
	 * Date d2 = new Date(25, 10, 2000);
	 * d2.islow(d1) => true
	 * d1.islow(d2) => false
	 */
	public boolean islow(Date that) {
		if(this.year<that.year) {
			return true;
		}
		else {
			if(this.year==that.year && this.month<that.month) {
				return true;
			}
			else {
				if(this.year==that.year && this.month==that.month && this.day<that.day) {
					return true;
				}
				else {
					return false;
				}
			}
		}
	}
	/**
	 * Check whether the given object is a date with the same day, month and year
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * Date d1 = new Date(23, 10, 2008);
	 * d1.equals(new Date(23, 10, 2008)) => true
	 * d1.equals(new Date(24, 10, 2008)) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Date))
			return false;
		else {
			Date that = (Date) obj;
			return this.day==that.day&&
					this.month==that.month&&
					this.year==that.year;
		}
	}
	/**
	 * Produce the text of this date in the form day/month/year
	 * @return text--(String)
	 * Example:
	 * Date d1 = new Date(23, 10, 2008);
	 * Date d2 = new Date(5, 1, 2000);
	 * d1.toString() => "23/10/2008"
	 * d2.toString() => "5/1/2000"
	 */
	@Override
	public String toString() {
		return this.day+"/"+this.month+"/"+this.year;
	}
}