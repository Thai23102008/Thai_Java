package E_5_11;
/**
 * This is a test program about the list of mail messages
 *@author NguyenVanThai
 *ID:2611130213
 */
import junit.framework.TestCase;

public class IListMailMessageTest extends TestCase {
	/**
	 * testing for constructor
	 */
	public void testConstructor() {
		/**
		 * test class Date: 23/10/2008
		 */
		Date d1 = new Date(23, 10, 2008);
		new Date(25, 10, 2000);
		/**
		 * test class Mail_Info: Thai, 23/10/2008, xin chao
		 */
		Mail_Info m1 = new Mail_Info("Thai", d1, "xin chao");
		new Mail_Info("Thai", new Date(25, 10, 2000), "tam biet");
		/**
		 * test class MTMail and ConsMail
		 */
		IListMailMessage mt = new MTMail();
		IListMailMessage l1 = new ConsMail(m1, mt);
		new ConsMail(new Mail_Info("Thai", new Date(22, 10, 2026), "hello"), l1);
	}
	/**
	 * testing for methods of Date and Mail_Info class
	 */
	public void testDateAndMailInfoMethod() {
		Date d1 = new Date(23, 10, 2008);
		Date d2 = new Date(25, 10, 2000);
		Mail_Info m1 = new Mail_Info("Thai", d1, "xin chao");
		Mail_Info m2 = new Mail_Info("Thai", d2, "tam biet");
		/**
		 * Date: islow
		 */
		assertTrue(d2.islow(d1));     // năm nhỏ hơn dù ngày lớn hơn
		assertFalse(d1.islow(d2));
		assertTrue(new Date(23, 9, 2008).islow(d1));     // cùng năm, tháng nhỏ hơn
		assertTrue(new Date(22, 10, 2008).islow(d1));     // cùng năm, cùng tháng, ngày nhỏ hơn
		assertFalse(new Date(1, 1, 2030).islow(d1));     // năm lớn hơn thì không nhỏ hơn dù ngày, tháng nhỏ hơn
		assertFalse(d1.islow(new Date(23, 10, 2008)));     // bằng nhau thì không nhỏ hơn
		/**
		 * Date: equals
		 */
		assertEquals(d1, new Date(23, 10, 2008));
		assertFalse(d1.equals(new Date(24, 10, 2008)));
		assertFalse(d1.equals(new Date(23, 11, 2008)));
		assertFalse(d1.equals(new Date(23, 10, 2009)));
		
		/**
		 * Mail_Info: hasDateLower
		 */
		assertTrue(m2.hasDateLower(m1));
		assertFalse(m1.hasDateLower(m2));
		assertFalse(m1.hasDateLower(new Mail_Info("An", new Date(23, 10, 2008), "hi")));     // cùng ngày thì không nhỏ hơn
		/**
		 * Mail_Info: equals
		 */
		assertEquals(m1, new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao"));
		assertFalse(m1.equals(new Mail_Info("An", d1, "xin chao")));
		assertFalse(m1.equals(new Mail_Info("Thai", d2, "xin chao")));
		assertFalse(m1.equals(new Mail_Info("Thai", d1, "hello")));
		
	}
	/**
	 * testing for sortByDate method
	 */
	public void testSortByDate() {
		Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
		Mail_Info m2 = new Mail_Info("Thai", new Date(25, 10, 2000), "tam biet");
		Mail_Info m3 = new Mail_Info("Thai", new Date(22, 10, 2026), "hello");
		IListMailMessage mt = new MTMail();
		IListMailMessage one = new ConsMail(m1, mt);
		IListMailMessage sorted = new ConsMail(m2, new ConsMail(m1, new ConsMail(m3, mt)));
		assertEquals(mt.sortByDate(), new MTMail());     // danh sách rỗng
		assertEquals(one.sortByDate(), one);     // một thư
		assertEquals(sorted.sortByDate(), sorted);     // đã sắp xếp rồi thì giữ nguyên
		assertEquals(new ConsMail(m3, new ConsMail(m2, new ConsMail(m1, mt))).sortByDate(), sorted);     // thứ tự ngẫu nhiên
		assertEquals(new ConsMail(m3, new ConsMail(m1, new ConsMail(m2, mt))).sortByDate(), sorted);     // sắp xếp ngược hoàn toàn
		assertEquals(new ConsMail(m1, new ConsMail(m3, new ConsMail(m2, mt))).sortByDate(), sorted);
	}
	/**
	 * testing for insertInByDate method
	 */
	public void testInsertInByDate() {
		Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
		Mail_Info m2 = new Mail_Info("Thai", new Date(25, 10, 2000), "tam biet");
		Mail_Info m3 = new Mail_Info("Thai", new Date(22, 10, 2026), "hello");
		IListMailMessage mt = new MTMail();
		IListMailMessage l2 = new ConsMail(m2, new ConsMail(m3, mt));
		assertEquals(mt.insertInByDate(m1), new ConsMail(m1, mt));     // chèn vào danh sách rỗng
		assertEquals(l2.insertInByDate(m1), new ConsMail(m2, new ConsMail(m1, new ConsMail(m3, mt))));     // chèn vào giữa
		assertEquals(new ConsMail(m1, new ConsMail(m3, mt)).insertInByDate(m2), new ConsMail(m2, new ConsMail(m1, new ConsMail(m3, mt))));     // chèn vào đầu
		assertEquals(new ConsMail(m2, new ConsMail(m1, mt)).insertInByDate(m3), new ConsMail(m2, new ConsMail(m1, new ConsMail(m3, mt))));     // chèn vào cuối
	}
	/**
	 * testing for equals method
	 */
	public void testEquals() {
		Mail_Info m1 = new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao");
		Mail_Info m2 = new Mail_Info("Thai", new Date(25, 10, 2000), "tam biet");
		IListMailMessage mt = new MTMail();
		IListMailMessage l1 = new ConsMail(m1, mt);
		IListMailMessage l2 = new ConsMail(m2, l1);
		assertEquals(mt, new MTMail());
		assertEquals(l2, new ConsMail(new Mail_Info("Thai", new Date(25, 10, 2000), "tam biet"),
				new ConsMail(new Mail_Info("Thai", new Date(23, 10, 2008), "xin chao"), new MTMail())));
		assertFalse(mt.equals(l1));
		assertFalse(l1.equals(l2));
		assertFalse(l2.equals(new ConsMail(m1, new ConsMail(m2, mt))));     // đảo thứ tự
	}
	
	
}