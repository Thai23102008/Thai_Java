package E_5_14;
/**
 * This is a class Information about the source of a river
 *@author NguyenVanThai
 *ID:2611130213
 */
public class Source extends ARiver {
	/**
	 * constructor
	 * @param location
	 * @param length
	 */
	public Source(Location location, double length) {
		super(location, length);
	}
	/**
	 * Check whether the given object is a source with the same location and length
	 * @param obj
	 * @return result--(boolean)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * s.equals(new Source(new Location(1, 1, "s"), 120.0)) => true
	 * s.equals(new Source(new Location(1, 5, "t"), 50.0)) => false
	 */
	@Override
	public boolean equals(Object obj) {
		if (obj == null || !(obj instanceof Source))
			return false;
		else {
			Source that = (Source) obj;
			return this.location.equals(that.location) &&
					this.length == that.length;
		}
	}
	/**
	 * Count the number of sources (a source itself is 1)
	 * @return count--(int)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * s.sources() => 1
	 */
	@Override
	public int sources() {
		return 1;
	}
	/**
	 * Check whether the given location matches this source's location
	 * @param loc
	 * @return isPart--(boolean)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * s.onRiver(new Location(1, 1, "s")) => true
	 * s.onRiver(new Location(3, 3, "b")) => false
	 */
	@Override
	public boolean onRiver(Location loc) {
		return this.location.equals(loc);
	}
	/**
	 * Compute the length of this source segment
	 * @return totalLength--(double)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * s.length() => 120.0
	 */
	@Override
	public double length() {
		return this.length;
	}
	/**
	 * Check whether the given location is within the given radius of this source
	 * @param loc
	 * @param radius
	 * @return isWithin--(boolean)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * s.withinRadius(new Location(4, 5, "p"), 5.0) => true
	 * s.withinRadius(new Location(4, 5, "p"), 4.0) => false
	 */
	@Override
	public boolean withinRadius(Location loc, double radius) {
		return this.location.isWithin(loc, radius);
	}
	/**
	 * Compute the longest segment length (only this source segment)
	 * @return maxLength--(double)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * s.maxLength() => 120.0
	 */
	@Override
	public double maxLength() {
		return this.length;
	}
	/**
	 * Count the number of confluences (a source has 0 confluences)
	 * @return count--(int)
	 * Example:
	 * ARiver s = new Source(new Location(1, 1, "s"), 120.0);
	 * s.confluences() => 0
	 */
	@Override
	public int confluences() {
		return 0;
	}
	/**
	 * Produce a list containing only this source's location
	 * @return locations--(ILoLocation)
	 * Example:
	 * Location ls = new Location(1, 1, "s");
	 * ARiver s = new Source(ls, 120.0);
	 * s.locations() => new ConsLocation(ls, new MTLocation())
	 */
	@Override
	public ILoLocation locations() {
		return new ConsLocation(this.location, new MTLocation());
	}
}