package E_5_10;
/**
 * This is a test program about single shapes and overlapping composite shapes
 *@author NguyenVanThai
 *ID:2611130213
 */
import junit.framework.TestCase;

public class IShapeTest extends TestCase {
	/**
	 * testing for constructor
	 */
	public void testConstructor() {
		IShape s1 = new Square(new CartPt(4, 3), 40);
		IShape s2 = new Square(new CartPt(3, 4), 50);
		IShape c1 = new Circle(new CartPt(0, 0), 20);
		IShape c2 = new Circle(new CartPt(12, 5), 20);
		IShape u1 = new CompositeShape(s1, s2);
		IShape u2 = new CompositeShape(s1, c2);
		IShape u3 = new CompositeShape(c1, u1);
		new CompositeShape(u3, u2);
		new CompositeShape(s1, new CompositeShape(c1, s2));
	}
	/**
	 * testing for methods of CartPt
	 */
	public void testCartPtMethod() {
		CartPt p1 = new CartPt(3, 4);
		CartPt p2 = new CartPt(5, 12);
		assertEquals(p1.distanceToO(), 5.0, 0.01);
		assertEquals(p2.distanceToO(), 13.0, 0.01);
		assertEquals(new CartPt(6, 8).distanceTo(p1), 5.0, 0.01);
		assertEquals(p1.translate(2, 5), new CartPt(5, 9));
		assertEquals(p1.getX(), 3);
		assertEquals(p1.getY(), 4);
		assertEquals(p1, new CartPt(3, 4));
		assertFalse(p1.equals(p2));
	}
	/**
	 * testing for methods of ShapeUtils
	 */
	public void testShapeUtilsMethod() {
		assertTrue(ShapeUtils.between(5, 1, 10));
		assertTrue(ShapeUtils.between(1, 1, 10));
		assertTrue(ShapeUtils.between(10, 1, 10));
		assertFalse(ShapeUtils.between(0, 1, 10));
		assertFalse(ShapeUtils.between(11, 1, 10));
	}
	/**
	 * testing for area and perimeter of single shapes
	 */
	public void testSingleShapeAreaAndPerimeter() {
		ASingleShape d = new Dot(new CartPt(4, 3));
		ASingleShape s = new Square(new CartPt(4, 3), 30);
		ASingleShape c = new Circle(new CartPt(5, 5), 20);
		ASingleShape r = new Rectangle(new CartPt(3, 4), 5, 12);
		assertEquals(d.area(), 0.0, 0.01);
		assertEquals(s.area(), 900.0, 0.01);
		assertEquals(c.area(), 1256.64, 0.01);
		assertEquals(r.area(), 60.0, 0.01);
		assertEquals(d.perimeter(), 1.0, 0.01);
		assertEquals(s.perimeter(), 120.0, 0.01);
		assertEquals(c.perimeter(), 125.66, 0.01);
		assertEquals(r.perimeter(), 34.0, 0.01);
	}
	/**
	 * testing for distanceToO method
	 */
	public void testDistanceToO() {
		IShape s1 = new Square(new CartPt(4, 3), 40);         // cách gốc 5.0
		IShape s2 = new Square(new CartPt(3, 4), 50);         
		IShape c1 = new Circle(new CartPt(0, 0), 20);         
		IShape c2 = new Circle(new CartPt(12, 5), 20);        
		IShape u1 = new CompositeShape(s1, s2);           
		IShape u2 = new CompositeShape(s1, c2);              
		IShape u3 = new CompositeShape(c1, u1);             
		assertEquals(s1.distanceToO(), 5.0, 0.01);
		assertEquals(c2.distanceToO(), 13.0, 0.01);
		assertEquals(u1.distanceToO(), 5.0, 0.01);
		assertEquals(u2.distanceToO(), 5.0, 0.01);
		assertEquals(u3.distanceToO(), 0.0, 0.01);
	}
	/**
	 * testing for contains method
	 */
	public void testContains() {
		IShape s1 = new Square(new CartPt(30, 40), 30);       // x: [30, 60], y: [40, 70]
		IShape c1 = new Circle(new CartPt(40, 30), 15);       // tâm (40, 30), bán kính 15
		IShape d1 = new Dot(new CartPt(100, 100));
		IShape comp = new CompositeShape(c1, s1);
		IShape nested = new CompositeShape(d1, comp);
		assertTrue(comp.contains(new CartPt(35, 50)));       
		assertTrue(comp.contains(new CartPt(40, 30)));       
		assertTrue(comp.contains(new CartPt(40, 42)));       
		assertFalse(comp.contains(new CartPt(100, 100)));    
		assertTrue(nested.contains(new CartPt(100, 100)));   
	}
	/**
	 * testing for boundingBox method
	 */
	public void testBoundingBox() {
		IShape s1 = new Square(new CartPt(4, 3), 40);
		IShape s2 = new Square(new CartPt(3, 4), 50);
		IShape c1 = new Circle(new CartPt(0, 0), 20);
		IShape c2 = new Circle(new CartPt(12, 5), 20);
		IShape u1 = new CompositeShape(s1, s2);
		IShape u2 = new CompositeShape(s1, c2);
		IShape u3 = new CompositeShape(c1, u1);
		IShape u4 = new CompositeShape(u3, u2);
		assertEquals(s1.boundingBox(), new Rectangle(new CartPt(4, 3), 40, 40));
		assertEquals(s2.boundingBox(), new Rectangle(new CartPt(3, 4), 50, 50));
		assertEquals(c1.boundingBox(), new Rectangle(new CartPt(-20, -20), 40, 40));
		assertEquals(c2.boundingBox(), new Rectangle(new CartPt(-8, -15), 40, 40));
		assertEquals(u1.boundingBox(), new Rectangle(new CartPt(3, 3), 50, 51));
		assertEquals(u2.boundingBox(), new Rectangle(new CartPt(-8, -15), 52, 58));
		assertEquals(u3.boundingBox(), new Rectangle(new CartPt(-20, -20), 73, 74));
		assertEquals(u4.boundingBox(), new Rectangle(new CartPt(-20, -20), 73, 74));
	}
	
}