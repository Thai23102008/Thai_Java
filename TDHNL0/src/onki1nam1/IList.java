package onki1nam1;

public interface IList {
	public int howManyCoursesByCredits();
	public IList getCoursesByLecturerDegree(String degree);
	public double minTuitionFee();
	public double minHelper(double minCurrent);
	public IList sortByTuitionAsc();
	public IList insertByTuitionAsc(Course e);
}