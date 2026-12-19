package onki1nam1;

public class Course {
	private String courseID;
	private String title;
	private int credits;
	private double tuitionFee;
	private Lecturer lecturer;
	
	/**
	 * @param courseID
	 * @param title
	 * @param credits
	 * @param tuitionFee
	 * @param lecturer
	 */
	public Course(String courseID, String title, int credits, double tuitionFee, Lecturer lecturer) {
		this.courseID = courseID;
		this.title = title;
		this.credits = credits;
		this.tuitionFee = tuitionFee;
		this.lecturer = lecturer;
	}
	public boolean equals(Object obj) {
		if(obj == null || !(obj instanceof Course))
			return false;
		else {
			Course that = (Course) obj;
			return this.courseID.equals(that.courseID)&&
					this.title.equals(that.title)&&
					this.credits==that.credits&&
					this.tuitionFee==that.tuitionFee&&
					this.lecturer.equals(that.lecturer);
		}

}
	
	
	@Override
	public String toString() {
		return "Course [courseID=" + courseID + ", title=" + title + ", credits=" + credits + ", tuitionFee="
				+ tuitionFee + ", lecturer=" + lecturer + "]";
	}


	
	public boolean isExpensive(double money) {
		// TODO Auto-generated method stub
		return this.tuitionFee>money;
	}
	public boolean hasMoreCreditThan(double credit) {
		return this.credits>credit;
	}
	public boolean sameLecturer(Course that) {
		return this.lecturer.sameLecturer(that.lecturer);
		
	}
	public boolean rightCredit() {
		// TODO Auto-generated method stub
		return this.credits==3;
	}
	public boolean isDegree(String degree) {
		// TODO Auto-generated method stub
		return this.lecturer.isDegree(degree);
	}
	public double getTuition() {
		// TODO Auto-generated method stub
		return this.tuitionFee;
	}
	public boolean islargerTuitionFee(Course that) {
		// TODO Auto-generated method stub
		return this.tuitionFee>that.tuitionFee;
	}
}
