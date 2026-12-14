package E_5_13;
/**
 * This is a class Information about the list of books that has at least one book
 *@author NguyenVanThai
 *ID:2611130213
 */
public class ConsLoBook implements ILoBook {
	/**
	 * properties
	 */
	private ABook first;
	private ILoBook rest;
	/**
	 * constructor
	 * @param first
	 * @param rest
	 */
	public ConsLoBook(ABook first, ILoBook rest) {
		this.first = first;
		this.rest = rest;
	}
	/**
	 * Check whether the given object is a list with the same books in the same order
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
	 * ILoBook l1 = new ConsLoBook(b1, new MTLoBook());
	 * l1.equals(new ConsLoBook(b1, new MTLoBook())) => true
	 * l1.equals(new MTLoBook()) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof ConsLoBook))
			return false;
		else {
			ConsLoBook that = (ConsLoBook) obj;
			return this.first.equals(that.first) &&
					this.rest.equals(that.rest);
		}
	}
	/**
	 * Produce the list of books in this list that were written by the given author
	 * @param nameAuthor
	 * @return authorBooks--(ILoBook)
	 * Example:
	 * ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
	 * ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
	 * ILoBook l2 = new ConsLoBook(b2, new ConsLoBook(b1, new MTLoBook()));
	 * l2.thisAuthor("Daniel Defoe") => new ConsLoBook(b1, new MTLoBook())
	 * l2.thisAuthor("Pat Conroy") => new MTLoBook()
	 */
	@Override
	public ILoBook thisAuthor(String nameAuthor) {
		if (this.first.isAuthor(nameAuthor)) {
			return new ConsLoBook(this.first, this.rest.thisAuthor(nameAuthor));
		}
		else {
			return this.rest.thisAuthor(nameAuthor);
		}
	}
	/**
	 * Sort this list of books by title in alphabetical order
	 * @return sortedList--(ILoBook)
	 * Example:
	 * ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
	 * ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
	 * ILoBook l2 = new ConsLoBook(b1, new ConsLoBook(b2, new MTLoBook()));
	 * l2.sortByTitle() => new ConsLoBook(b2, new ConsLoBook(b1, new MTLoBook()))
	 */
	@Override
	public ILoBook sortByTitle() {
		return this.rest.sortByTitle().insertInTitleOrder(this.first);  
	}
	/**
	 * Insert the given book into this sorted list, keeping alphabetical order by title
	 * @param e
	 * @return sortedList--(ILoBook)
	 * Example:
	 * ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
	 * ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
	 * ILoBook l1 = new ConsLoBook(b1, new MTLoBook());
	 * l1.insertInTitleOrder(b2) => new ConsLoBook(b2, new ConsLoBook(b1, new MTLoBook()))
	 */
	@Override
	public ILoBook insertInTitleOrder(ABook e) {
		if (e.hasTitleBefore(this.first)) {
			return new ConsLoBook(e, this);
		}
		else {
			return new ConsLoBook(this.first, this.rest.insertInTitleOrder(e));
		}
	}
}