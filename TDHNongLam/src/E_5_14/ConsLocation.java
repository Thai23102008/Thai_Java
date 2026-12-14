package E_5_14;
/**
 * This is a class Information about the list of locations that has at least one location
 *@author NguyenVanThai
 *ID:2611130213
 */
public class ConsLocation implements ILoLocation {
	/**
	 * properties
	 */
	private Location first;
	private ILoLocation rest;
	/**
	 * constructor
	 * @param first
	 * @param rest
	 */
	public ConsLocation(Location first, ILoLocation rest) {
		this.first = first;
		this.rest = rest;
	}
	/**
	 * Check whether the given object is a list with the same locations in the same order
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * Location s = new Location(1, 1, "s");
	 * ILoLocation l1 = new ConsLocation(s, new MTLocation());
	 * l1.equals(new ConsLocation(s, new MTLocation())) => true
	 * l1.equals(new MTLocation()) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof ConsLocation))
			return false;
		else {
			ConsLocation that = (ConsLocation) obj;
			return this.first.equals(that.first) &&
					this.rest.equals(that.rest);
		}
	}
	/**
	 * Append the given list of locations to the end of this list
	 * @param that
	 * @return combinedList--(ILoLocation)
	 * Example:
	 * Location s = new Location(1, 1, "s");
	 * Location t = new Location(1, 5, "t");
	 * ILoLocation l1 = new ConsLocation(s, new MTLocation());
	 * ILoLocation l2 = new ConsLocation(t, new MTLocation());
	 * l1.append(l2) => new ConsLocation(s, new ConsLocation(t, new MTLocation()))
	 */
	@Override
	public ILoLocation append(ILoLocation that) {
		return new ConsLocation(this.first, this.rest.append(that));
	}
}