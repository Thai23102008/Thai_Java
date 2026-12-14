package E_5_14;

import junit.framework.TestCase;

public class MouthTest extends TestCase {
	/**
	 * testing for constructor
	 */
	public void testConstructor() {
		ARiver s = new Source(new Location(1, 1, "s"), 120.0);
		ARiver t = new Source(new Location(1, 5, "t"), 50.0);
		ARiver u = new Source(new Location(3, 7, "u"), 100.0);
		ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
		ARiver a = new Confluence(new Location(5, 5, "a"), 30.0, b, u);
		new Mouth(new Location(7, 5, "m"), a);
	}
	/**
	 * testing for methods of Location and ILoLocation
	 */
	public void testLocationAndLoLocationMethod() {
		Location ls = new Location(1, 1, "s");
		Location lt = new Location(1, 5, "t");
		assertEquals(ls.distanceTo(lt), 4.0, 0.01);
		assertEquals(ls.distanceTo(new Location(4, 5, "p")), 5.0, 0.01);
		assertTrue(ls.isWithin(new Location(4, 5, "p"), 5.0));     // đúng bằng bán kính
		assertFalse(ls.isWithin(new Location(4, 5, "p"), 4.9));
		assertEquals(ls, new Location(1, 1, "s"));
		assertFalse(ls.equals(new Location(1, 1, "other")));
		ILoLocation mt = new MTLocation();
		ILoLocation l1 = new ConsLocation(ls, mt);
		ILoLocation l2 = new ConsLocation(lt, mt);
		assertEquals(mt.append(l1), l1);
		assertEquals(l1.append(l2), new ConsLocation(ls, new ConsLocation(lt, mt)));
	}
	/**
	 * testing for sources method
	 */
	public void testSources() {
		ARiver s = new Source(new Location(1, 1, "s"), 120.0);
		ARiver t = new Source(new Location(1, 5, "t"), 50.0);
		ARiver u = new Source(new Location(3, 7, "u"), 100.0);
		ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
		ARiver a = new Confluence(new Location(5, 5, "a"), 30.0, b, u);
		Mouth m = new Mouth(new Location(7, 5, "m"), a);
		assertEquals(s.sources(), 1);
		assertEquals(b.sources(), 2);
		assertEquals(a.sources(), 3);
		assertEquals(m.sources(), 3);
	}
	/**
	 * testing for onRiver method
	 */
	public void testOnRiver() {
		ARiver s = new Source(new Location(1, 1, "s"), 120.0);
		ARiver t = new Source(new Location(1, 5, "t"), 50.0);
		ARiver u = new Source(new Location(3, 7, "u"), 100.0);
		ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
		ARiver a = new Confluence(new Location(5, 5, "a"), 30.0, b, u);
		Mouth m = new Mouth(new Location(7, 5, "m"), a);
		assertTrue(m.onRiver(new Location(7, 5, "m")));            // tại mouth
		assertTrue(m.onRiver(new Location(5, 5, "a")));            // tại confluence
		assertTrue(m.onRiver(new Location(1, 1, "s")));            // tại source
		assertTrue(b.onRiver(new Location(1, 5, "t")));
		assertFalse(b.onRiver(new Location(3, 7, "u")));           // không thuộc nhánh b
		assertFalse(m.onRiver(new Location(9, 9, "x")));           // ngoài hệ thống sông
	}
	/**
	 * testing for length method
	 */
	public void testLength() {
		ARiver s = new Source(new Location(1, 1, "s"), 120.0);
		ARiver t = new Source(new Location(1, 5, "t"), 50.0);
		ARiver u = new Source(new Location(3, 7, "u"), 100.0);
		ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
		ARiver a = new Confluence(new Location(5, 5, "a"), 30.0, b, u);
		Mouth m = new Mouth(new Location(7, 5, "m"), a);
		assertEquals(s.length(), 120.0, 0.01);
		assertEquals(b.length(), 230.0, 0.01);                     // 60 + 120 + 50
		assertEquals(a.length(), 360.0, 0.01);                     // 30 + 230 + 100
		assertEquals(m.length(), 360.0, 0.01);
	}
	/**
	 * testing for withinRadius method
	 */
	public void testWithinRadius() {
		ARiver s = new Source(new Location(1, 1, "s"), 120.0);
		ARiver t = new Source(new Location(1, 5, "t"), 50.0);
		ARiver u = new Source(new Location(3, 7, "u"), 100.0);
		ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
		ARiver a = new Confluence(new Location(5, 5, "a"), 30.0, b, u);
		Mouth m = new Mouth(new Location(7, 5, "m"), a);
		assertTrue(m.withinRadius(new Location(1, 3, "p"), 2.0));  // cách t và s đúng 2.0
		assertTrue(m.withinRadius(new Location(5, 6, "p"), 1.0));  // cách confluence a là 1.0
		assertFalse(m.withinRadius(new Location(7, 5, "p"), 1.0)); // gần mouth (7, 5) nhưng cách a = 2.0 > 1.0
		assertFalse(m.withinRadius(new Location(20, 20, "p"), 5.0));
	}
	/**
	 * testing for maxLength method
	 */
	public void testMaxLength() {
		ARiver s = new Source(new Location(1, 1, "s"), 120.0);
		ARiver t = new Source(new Location(1, 5, "t"), 50.0);
		ARiver u = new Source(new Location(3, 7, "u"), 100.0);
		ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
		ARiver a = new Confluence(new Location(5, 5, "a"), 30.0, b, u);
		Mouth m = new Mouth(new Location(7, 5, "m"), a);
		ARiver longBranch = new Confluence(new Location(5, 5, "a"), 150.0, b, u);
		assertEquals(t.maxLength(), 50.0, 0.01);
		assertEquals(b.maxLength(), 120.0, 0.01);
		assertEquals(m.maxLength(), 120.0, 0.01);                  // đoạn dài nhất là nguồn s (120)
		assertEquals(longBranch.maxLength(), 150.0, 0.01);         // đoạn dài nhất là hợp dòng (150)
	}
	/**
	 * testing for confluences method
	 */
	public void testConfluences() {
		ARiver s = new Source(new Location(1, 1, "s"), 120.0);
		ARiver t = new Source(new Location(1, 5, "t"), 50.0);
		ARiver u = new Source(new Location(3, 7, "u"), 100.0);
		ARiver b = new Confluence(new Location(3, 3, "b"), 60.0, s, t);
		ARiver a = new Confluence(new Location(5, 5, "a"), 30.0, b, u);
		Mouth m = new Mouth(new Location(7, 5, "m"), a);
		assertEquals(s.confluences(), 0);
		assertEquals(b.confluences(), 1);
		assertEquals(a.confluences(), 2);
		assertEquals(m.confluences(), 2);
	}
	/**
	 * testing for locations method
	 */
	public void testLocations() {
		Location ls = new Location(1, 1, "s");
		Location lt = new Location(1, 5, "t");
		Location lu = new Location(3, 7, "u");
		Location lb = new Location(3, 3, "b");
		Location la = new Location(5, 5, "a");
		Location lm = new Location(7, 5, "m");
		ARiver s = new Source(ls, 120.0);
		ARiver t = new Source(lt, 50.0);
		ARiver u = new Source(lu, 100.0);
		ARiver b = new Confluence(lb, 60.0, s, t);
		ARiver a = new Confluence(la, 30.0, b, u);
		Mouth m = new Mouth(lm, a);
		ILoLocation mt = new MTLocation();
		assertEquals(s.locations(), new ConsLocation(ls, mt));
		assertEquals(b.locations(), new ConsLocation(lb, new ConsLocation(ls, new ConsLocation(lt, mt))));
		assertEquals(m.locations(), new ConsLocation(lm,
				new ConsLocation(la, new ConsLocation(lb,
						new ConsLocation(ls, new ConsLocation(lt,
								new ConsLocation(lu, mt)))))));
	}
}


