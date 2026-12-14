package E_5_13;
/**
 * This is a class Information about the empty list of books
 *@author NguyenVanThai
 *ID:2611130213
 */
public class MTLoBook implements ILoBook {
	/**
	 * Check whether the given object is an empty list of books
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * ILoBook mt = new MTLoBook();
	 * mt.equals(new MTLoBook()) => true
	 * mt.equals(new ConsLoBook(new Paperback("Beach Music", "Pat Conroy", 9.50, 1996), mt)) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof MTLoBook))
			return false;
		else {
			return true;
		}
	}
	/**
	 * Produce an empty list (there is no book of the given author in an empty list)
	 * @param nameAuthor
	 * @return authorBooks--(ILoBook)
	 * Example:
	 * ILoBook mt = new MTLoBook();
	 * mt.thisAuthor("Daniel Defoe") => new MTLoBook()
	 */
	@Override
	public ILoBook thisAuthor(String nameAuthor) {
		return new MTLoBook();
	}
	/**
	 * Produce a new empty list (there is nothing to sort)
	 * @return sortedList--(ILoBook)
	 * Example:
	 * ILoBook mt = new MTLoBook();
	 * mt.sortByTitle() => new MTLoBook()
	 */
	@Override
	public ILoBook sortByTitle() {
		return new MTLoBook();
	}
	/**
	 * Insert the given book into this empty list, the result has only that book
	 * @param e
	 * @return sortedList--(ILoBook)
	 * Example:
	 * ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
	 * ILoBook mt = new MTLoBook();
	 * mt.insertInTitleOrder(b1) => new ConsLoBook(b1, new MTLoBook())
	 */
	@Override
	public ILoBook insertInTitleOrder(ABook e) {
		return new ConsLoBook(e, new MTLoBook());
	}
}