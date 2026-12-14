package onki1nam1;

import junit.framework.TestCase;

public class IListTest extends TestCase {

	public void testConstructor() {
		Lecturer gv1 = new Lecturer("An", "ThS", "Khoa CNTT");
		Lecturer gv2 = new Lecturer("Bình", "TS", "Khoa CNTT");
		Lecturer gv3 = new Lecturer("Chi", "ThS", "Khoa CNTT");
		Lecturer gv4 = new Lecturer("Dũng", "ThS", "Khoa CNTT");

		Course c1 = new Course("C001", "Java", 3, 3000000, gv1);
		Course c2 = new Course("C002", "Database", 3, 3500000, gv2);
		Course c3 = new Course("C003", "AI", 4, 5000000, gv3);
		Course c4 = new Course("C004", "Web Programming", 3, 3200000, gv1);
		Course c5 = new Course("C005", "Data Mining", 4, 4800000, gv4);

		IList mt = new MTList();
		IList l1 = new ConsList(c5, mt);
		IList l2 = new ConsList(c4, l1);
		IList l3 = new ConsList(c3, l2);
		IList l4 = new ConsList(c2, l3);
		new ConsList(c1, l4);
	}

	public void testIsExpensive() {
		Course c1 = new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c3 = new Course("C003", "AI", 4, 5000000, new Lecturer("Chi", "ThS", "Khoa CNTT"));

		assertTrue(c1.isExpensive(2500000));
		assertFalse(c1.isExpensive(3000000));
		assertFalse(c1.isExpensive(3500000));
		assertTrue(c3.isExpensive(4500000));
	}

	public void testHasMoreCreditThan() {
		Course c1 = new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c3 = new Course("C003", "AI", 4, 5000000, new Lecturer("Chi", "ThS", "Khoa CNTT"));

		assertTrue(c3.hasMoreCreditThan(3));
		assertFalse(c1.hasMoreCreditThan(3));
		assertFalse(c1.hasMoreCreditThan(4));
		assertTrue(c1.hasMoreCreditThan(2));
	}

	public void testSameLecturer() {
		Course c1 = new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c2 = new Course("C002", "Database", 3, 3500000, new Lecturer("Bình", "TS", "Khoa CNTT"));
		Course c4 = new Course("C004", "Web Programming", 3, 3200000, new Lecturer("An", "ThS", "Khoa CNTT"));

		assertTrue(c1.sameLecturer(c4));
		assertTrue(c1.sameLecturer(c1));
		assertFalse(c1.sameLecturer(c2));
		assertFalse(c2.sameLecturer(c4));
	}

	public void testHowManyCoursesByCredits() {
		Course c1 = new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c2 = new Course("C002", "Database", 3, 3500000, new Lecturer("Bình", "TS", "Khoa CNTT"));
		Course c3 = new Course("C003", "AI", 4, 5000000, new Lecturer("Chi", "ThS", "Khoa CNTT"));
		Course c4 = new Course("C004", "Web Programming", 3, 3200000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c5 = new Course("C005", "Data Mining", 4, 4800000, new Lecturer("Dũng", "ThS", "Khoa CNTT"));

		IList mt = new MTList();
		IList l1 = new ConsList(c1, mt);
		IList only4 = new ConsList(c3, new ConsList(c5, mt));
		IList all = new ConsList(c1, new ConsList(c2, new ConsList(c3,
				new ConsList(c4, new ConsList(c5, mt)))));

		assertEquals(mt.howManyCoursesByCredits(), 0);
		assertEquals(l1.howManyCoursesByCredits(), 1);
		assertEquals(only4.howManyCoursesByCredits(), 0);
		assertEquals(all.howManyCoursesByCredits(), 3);
		System.out.println(all);
	}

	public void testGetCoursesByLecturerDegree() {
		Course c1 = new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c2 = new Course("C002", "Database", 3, 3500000, new Lecturer("Bình", "TS", "Khoa CNTT"));
		Course c3 = new Course("C003", "AI", 4, 5000000, new Lecturer("Chi", "ThS", "Khoa CNTT"));
		Course c4 = new Course("C004", "Web Programming", 3, 3200000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c5 = new Course("C005", "Data Mining", 4, 4800000, new Lecturer("Dũng", "ThS", "Khoa CNTT"));

		IList mt = new MTList();
		IList all = new ConsList(c1, new ConsList(c2, new ConsList(c3,
				new ConsList(c4, new ConsList(c5, mt)))));

		assertEquals(mt.getCoursesByLecturerDegree("ThS"), mt);
		assertEquals(all.getCoursesByLecturerDegree("TS"), new ConsList(c2, mt));
		assertEquals(all.getCoursesByLecturerDegree("ThS"),
				new ConsList(c1, new ConsList(c3, new ConsList(c4, new ConsList(c5, mt)))));
		assertEquals(all.getCoursesByLecturerDegree("PGS"), mt);
	}

	public void testMinTuitionFee() {
		Course c1 = new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c2 = new Course("C002", "Database", 3, 3500000, new Lecturer("Bình", "TS", "Khoa CNTT"));
		Course c3 = new Course("C003", "AI", 4, 5000000, new Lecturer("Chi", "ThS", "Khoa CNTT"));
		Course c4 = new Course("C004", "Web Programming", 3, 3200000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c5 = new Course("C005", "Data Mining", 4, 4800000, new Lecturer("Dũng", "ThS", "Khoa CNTT"));

		IList mt = new MTList();
		IList one = new ConsList(c3, mt);
		IList minMiddle = new ConsList(c3, new ConsList(c1, new ConsList(c2, mt)));
		IList minEnd = new ConsList(c3, new ConsList(c2, new ConsList(c1, mt)));
		IList all = new ConsList(c1, new ConsList(c2, new ConsList(c3,
				new ConsList(c4, new ConsList(c5, mt)))));

		assertEquals(mt.minTuitionFee(), 0.0, 0.01);
		assertEquals(one.minTuitionFee(), 5000000.0, 0.01);
		assertEquals(minMiddle.minTuitionFee(), 3000000.0, 0.01);
		assertEquals(minEnd.minTuitionFee(), 3000000.0, 0.01);
		assertEquals(all.minTuitionFee(), 3000000.0, 0.01);
	}

	public void testInsertByTuitionAsc() {
		Course c1 = new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c2 = new Course("C002", "Database", 3, 3500000, new Lecturer("Bình", "TS", "Khoa CNTT"));
		Course c3 = new Course("C003", "AI", 4, 5000000, new Lecturer("Chi", "ThS", "Khoa CNTT"));
		Course c4 = new Course("C004", "Web Programming", 3, 3200000, new Lecturer("An", "ThS", "Khoa CNTT"));

		IList mt = new MTList();
		IList s1 = new ConsList(c2, mt);
		IList s2 = new ConsList(c1, new ConsList(c3, mt));

		assertEquals(mt.insertByTuitionAsc(c1), new ConsList(c1, mt));
		assertEquals(s1.insertByTuitionAsc(c1), new ConsList(c1, new ConsList(c2, mt)));
		assertEquals(s1.insertByTuitionAsc(c3), new ConsList(c2, new ConsList(c3, mt)));
		assertEquals(s2.insertByTuitionAsc(c4), new ConsList(c1, new ConsList(c4, new ConsList(c3, mt))));
	}

	public void testSortByTuitionAsc() {
		Course c1 = new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c2 = new Course("C002", "Database", 3, 3500000, new Lecturer("Bình", "TS", "Khoa CNTT"));
		Course c3 = new Course("C003", "AI", 4, 5000000, new Lecturer("Chi", "ThS", "Khoa CNTT"));
		Course c4 = new Course("C004", "Web Programming", 3, 3200000, new Lecturer("An", "ThS", "Khoa CNTT"));
		Course c5 = new Course("C005", "Data Mining", 4, 4800000, new Lecturer("Dũng", "ThS", "Khoa CNTT"));

		IList mt = new MTList();
		IList one = new ConsList(c3, mt);
		IList all = new ConsList(c1, new ConsList(c2, new ConsList(c3,
				new ConsList(c4, new ConsList(c5, mt)))));
		IList reversed = new ConsList(c3, new ConsList(c5, new ConsList(c2,
				new ConsList(c4, new ConsList(c1, mt)))));
		IList sorted = new ConsList(c1, new ConsList(c4, new ConsList(c2,
				new ConsList(c5, new ConsList(c3, mt)))));

		assertEquals(mt.sortByTuitionAsc(), mt);
		assertEquals(one.sortByTuitionAsc(), one);
		assertEquals(all.sortByTuitionAsc(), sorted);
		assertEquals(reversed.sortByTuitionAsc(), sorted);
		assertEquals(sorted.sortByTuitionAsc(), sorted);
	}

	public void testEquals() {
		Lecturer gv1 = new Lecturer("An", "ThS", "Khoa CNTT");
		Course c1 = new Course("C001", "Java", 3, 3000000, gv1);
		IList mt = new MTList();
		IList l1 = new ConsList(c1, mt);

		assertEquals(gv1, new Lecturer("An", "ThS", "Khoa CNTT"));
		assertFalse(gv1.equals(new Lecturer("Bình", "TS", "Khoa CNTT")));
		assertEquals(c1, new Course("C001", "Java", 3, 3000000, new Lecturer("An", "ThS", "Khoa CNTT")));
		assertEquals(mt, new MTList());
		assertEquals(l1, new ConsList(c1, new MTList()));
		assertFalse(mt.equals(l1));
	}
}