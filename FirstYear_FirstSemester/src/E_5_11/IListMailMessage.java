package E_5_11;
/**
 * This is an interface Information about the list of mail messages
 *@author NguyenVanThai
 *ID:2611130213
 */
public interface IListMailMessage {
	/**
	 * Produce a new list of the mails of this list sorted by date, from the earliest to the latest
	 * @return sortedList--(IListMailMessage)
	 */
	public IListMailMessage sortByDate();
	/**
	 * Insert the given mail into this list (already sorted by date) keeping the order
	 * @param e
	 * @return sortedList--(IListMailMessage)
	 */
	public IListMailMessage insertInByDate(Mail_Info e);
}