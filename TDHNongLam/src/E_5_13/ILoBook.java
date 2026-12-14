package E_5_13;
/**
 * This is an interface Information about the list of books
 *@author NguyenVanThai
 *ID:2611130213
 */
public interface ILoBook {
	/**
	 * Produce the list of books in this list that were written by the given author
	 * @param nameAuthor
	 * @return authorBooks--(ILoBook)
	 */
	public ILoBook thisAuthor(String nameAuthor);
	/**
	 * Sort this list of books by title in alphabetical order
	 * @return sortedList--(ILoBook)
	 */
	public ILoBook sortByTitle();
	/**
	 * Insert the given book into this sorted list, keeping alphabetical order by title
	 * @param e
	 * @return sortedList--(ILoBook)
	 */
	public ILoBook insertInTitleOrder(ABook e);
}