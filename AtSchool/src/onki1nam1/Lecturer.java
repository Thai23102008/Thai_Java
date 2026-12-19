package onki1nam1;

public class Lecturer {
	private String name;
	private String degree;
	private String faculty;
	/**
	 * @param name
	 * @param degree
	 * @param faculty
	 */
	public Lecturer(String name, String degree, String faculty) {
		this.name = name;
		this.degree = degree;
		this.faculty = faculty;
	}
	
	@Override
	public String toString() {
		return "Lecturer [name=" + name + ", degree=" + degree + ", faculty=" + faculty + "]";
	}

	public boolean equals(Object obj) {
		if(obj == null || !(obj instanceof Lecturer))
			return false;
		else {
			Lecturer that = (Lecturer) obj;
			return this.name.equals(that.name)&&
					this.degree.equals(that.degree)&&
					this.faculty.equals(that.faculty);
		}

}

	public boolean sameLecturer(Lecturer that) {
		// TODO Auto-generated method stub
		return this.name.equals(that.name)&&
				this.degree.equals(that.degree)&&
				this.faculty.equals(that.faculty);
	}

	public boolean isDegree(String degree) {
		// TODO Auto-generated method stub
		return this.degree.equals(degree);
	}

}
