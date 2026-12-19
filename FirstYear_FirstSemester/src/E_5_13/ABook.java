package E_5_13;
/**
 * This is an abstract class Information about the common part of the books
 *@author NguyenVanThai
 *ID:2611130213
 */
public abstract class ABook {
	/**
	 * properties
	 */
	protected String title;
	protected String nameAuthor;
	protected double price;      // giá gốc
	protected int publishYear;
	/**
	 * constructor
	 * @param title
	 * @param nameAuthor
	 * @param price
	 * @param publishYear
	 */
	public ABook(String title, String nameAuthor, double price, int publishYear) {
		this.title = title;
		this.nameAuthor = nameAuthor;
		this.price = price;
		this.publishYear = publishYear;
	}
	/**
	 * Check whether the given object is a book with the same title, author, price and publish year
	 * @param obj
	 * @return result--(boolean)
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof ABook))
			return false;
		else {
			ABook that = (ABook) obj;
			return this.title.equals(that.title) &&
					this.nameAuthor.equals(that.nameAuthor) &&
					this.price == that.price &&
					this.publishYear == that.publishYear;
		}
	}
	/**
	 * Compute the sale price of this book (each subclass defines it)
	 * @return salePrice--(double)
	 */
	public abstract double salePrice();
	/**
	 * Check whether this book is cheaper than the other book (compare sale prices)
	 * @param other
	 * @return isCheaper--(boolean)
	 * Example:
	 * Paperback p1 = new Paperback("Java Basics", "Felleisen", 30.0, 2005);
	 * SaleBook s1 = new SaleBook("A Little Java", "Friedman", 40.0, 1998);
	 * s1.cheaperThan(p1) => true
	 * p1.cheaperThan(s1) => false
	 */
	public boolean cheaperThan(ABook other) {
		return this.salePrice() < other.salePrice();
	}
	/**
	 * Check whether this book was written by the same author as the other book
	 * @param other
	 * @return isSame--(boolean)
	 * Example:
	 * Paperback p1 = new Paperback("Java Basics", "Felleisen", 30.0, 2005);
	 * HardcoverBook h1 = new HardcoverBook("How to Design Programs", "Felleisen", 100.0, 2001);
	 * p1.sameAuthor(h1) => true
	 * p1.sameAuthor(new SaleBook("A Little Java", "Friedman", 40.0, 1998)) => false
	 */
	public boolean sameAuthor(ABook other) {
		return this.nameAuthor.equals(other.nameAuthor);
	}
	/**
	 * Check whether this book was written by the given author
	 * @param nameAuthor
	 * @return result--(boolean)
	 * Example:
	 * ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
	 * b1.isAuthor("Daniel Defoe") => true
	 * b1.isAuthor("Joseph Conrad") => false
	 */
	public boolean isAuthor(String nameAuthor) {
		return this.nameAuthor.equals(nameAuthor);
	}
	/**
	 * Check whether this book's title comes before or is the same as the other book's title alphabetically
	 * @param that
	 * @return result--(boolean)
	 * Example:
	 * ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
	 * ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
	 * b2.hasTitleBefore(b1) => true
	 * b1.hasTitleBefore(b2) => false
	 */
	public boolean hasTitleBefore(ABook that) {
		return this.title.compareTo(that.title) <= 0;
	}
}