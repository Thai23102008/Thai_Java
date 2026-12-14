package E_5_13;
/**
 * This is a test program about discount bookstore and list of books
 *@author NguyenVanThai
 *ID:2611130213
 */
import junit.framework.TestCase;

public class ILoBookTest extends TestCase {
	/**
	 * testing for constructor
	 */
	public void testConstructor() {
		/**
		 * test class HardcoverBook, Paperback, SaleBook
		 */
		ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
		ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
		ABook b3 = new SaleBook("Beach Music", "Pat Conroy", 9.50, 1996);
		ABook b4 = new Paperback("Moll Flanders", "Daniel Defoe", 12.00, 1722);
		/**
		 * Example 1: Empty book list
		 * Example 2: A list with one book (Robinson Crusoe)
		 * Example 3: A list with three books (Beach Music, Heart of Darkness, Robinson Crusoe)
		 */
		ILoBook mt = new MTLoBook();
		ILoBook l1 = new ConsLoBook(b1, mt);
		ILoBook l2 = new ConsLoBook(b2, l1);
		ILoBook l3 = new ConsLoBook(b3, l2);
		new ConsLoBook(b4, l3);
	}
	/**
	 * testing for methods of ABook and its subclasses
	 */
	public void testABookMethod() {
		ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
		ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
		ABook b3 = new SaleBook("Beach Music", "Pat Conroy", 9.50, 1996);
		ABook b4 = new Paperback("Moll Flanders", "Daniel Defoe", 12.00, 1722);
		/**
		 * salePrice
		 */
		assertEquals(b1.salePrice(), 12.40, 0.01);    
		assertEquals(b2.salePrice(), 12.80, 0.01);    
		assertEquals(b3.salePrice(), 4.75, 0.01);     
		/**
		 * cheaperThan
		 */
		assertTrue(b1.cheaperThan(b2));                
		assertFalse(b2.cheaperThan(b1));
		assertTrue(b3.cheaperThan(b1));
		assertFalse(b1.cheaperThan(b1));
		/**
		 * sameAuthor
		 */
		assertTrue(b1.sameAuthor(b4));
		assertFalse(b1.sameAuthor(b2));
		/**
		 * isAuthor
		 */
		assertTrue(b1.isAuthor("Daniel Defoe"));
		assertFalse(b1.isAuthor("Joseph Conrad"));
		/**
		 * hasTitleBefore
		 */
		assertTrue(b3.hasTitleBefore(b2));             // "Beach Music" < "Heart of Darkness"
		assertTrue(b2.hasTitleBefore(b1));             // "Heart of Darkness" < "Robinson Crusoe"
		assertFalse(b1.hasTitleBefore(b2));
		assertTrue(b1.hasTitleBefore(new HardcoverBook("Robinson Crusoe", "Other", 10.0, 2000)));   // trùng tên sách
		/**
		 * equals
		 */
		assertEquals(b1, new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719));
		assertFalse(b1.equals(new Paperback("Robinson Crusoe", "Daniel Defoe", 15.50, 1719)));      // khác loại sách
		assertFalse(b1.equals(b2));
	}
	/**
	 * testing for thisAuthor method
	 */
	public void testThisAuthor() {
		ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
		ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
		ABook b3 = new SaleBook("Beach Music", "Pat Conroy", 9.50, 1996);
		ABook b4 = new Paperback("Moll Flanders", "Daniel Defoe", 12.00, 1722);
		ILoBook mt = new MTLoBook();
		ILoBook l1 = new ConsLoBook(b1, mt);
		ILoBook l4 = new ConsLoBook(b4, new ConsLoBook(b3, new ConsLoBook(b2, l1)));
		assertEquals(mt.thisAuthor("Daniel Defoe"), new MTLoBook());              // danh sách rỗng
		assertEquals(l1.thisAuthor("Daniel Defoe"), l1);                          // 1 quyển, khớp tác giả
		assertEquals(l1.thisAuthor("Pat Conroy"), new MTLoBook());                // 1 quyển, không khớp
		assertEquals(l4.thisAuthor("Daniel Defoe"),
				new ConsLoBook(b4, new ConsLoBook(b1, new MTLoBook())));          // giữ nguyên thứ tự
		assertEquals(l4.thisAuthor("Joseph Conrad"),
				new ConsLoBook(b2, new MTLoBook()));
		assertEquals(l4.thisAuthor("Unknown"), new MTLoBook());                   // không có sách nào khớp
	}
	/**
	 * testing for insertInTitleOrder method
	 */
	public void testInsertInTitleOrder() {
		ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
		ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
		ABook b3 = new SaleBook("Beach Music", "Pat Conroy", 9.50, 1996);
		ABook b4 = new Paperback("Moll Flanders", "Daniel Defoe", 12.00, 1722);
		ILoBook mt = new MTLoBook();
		ILoBook sorted1 = new ConsLoBook(b2, mt);                                 // [Heart of Darkness]
		ILoBook sorted2 = new ConsLoBook(b3, new ConsLoBook(b1, mt));             // [Beach Music, Robinson Crusoe]
		assertEquals(mt.insertInTitleOrder(b1), new ConsLoBook(b1, mt));          // chèn vào danh sách rỗng
		assertEquals(sorted1.insertInTitleOrder(b3),
				new ConsLoBook(b3, new ConsLoBook(b2, mt)));                      // chèn vào đầu
		assertEquals(sorted1.insertInTitleOrder(b1),
				new ConsLoBook(b2, new ConsLoBook(b1, mt)));                      // chèn vào cuối
		assertEquals(sorted2.insertInTitleOrder(b4),
				new ConsLoBook(b3, new ConsLoBook(b4, new ConsLoBook(b1, mt))));  // chèn vào giữa
	}
	/**
	 * testing for sortByTitle method
	 */
	public void testSortByTitle() {
		ABook b1 = new HardcoverBook("Robinson Crusoe", "Daniel Defoe", 15.50, 1719);
		ABook b2 = new Paperback("Heart of Darkness", "Joseph Conrad", 12.80, 1902);
		ABook b3 = new SaleBook("Beach Music", "Pat Conroy", 9.50, 1996);
		ABook b4 = new Paperback("Moll Flanders", "Daniel Defoe", 12.00, 1722);
		ILoBook mt = new MTLoBook();
		ILoBook l1 = new ConsLoBook(b1, mt);
		ILoBook l4 = new ConsLoBook(b4, new ConsLoBook(b3, new ConsLoBook(b2, l1)));
		ILoBook sorted = new ConsLoBook(b3, new ConsLoBook(b2, new ConsLoBook(b4, new ConsLoBook(b1, mt))));
		assertEquals(mt.sortByTitle(), new MTLoBook());                           // danh sách rỗng
		assertEquals(l1.sortByTitle(), l1);                                       // 1 quyển
		assertEquals(l4.sortByTitle(), sorted);                                   // chưa sắp xếp -> đã sắp xếp
		assertEquals(sorted.sortByTitle(), sorted);                               // đã sắp xếp rồi thì giữ nguyên
	}
}