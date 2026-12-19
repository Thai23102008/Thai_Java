package E_5_14;
/**
 * This is an interface Information about the list of locations
 *@author NguyenVanThai
 *ID:2611130213
 */
public interface ILoLocation {
	/**
	 * Append the given list of locations to the end of this list
	 * @param that
	 * @return combinedList--(ILoLocation)
	 */
	public ILoLocation append(ILoLocation that);
}