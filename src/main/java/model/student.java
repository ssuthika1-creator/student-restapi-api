package model;

public class student {
	private int id;
    private String name;
    private String course;
    private String dept;
    private String city;
    private String clgname;
    private int fees;

    public student() {}

    public student(int id, String name, String course,String dept,String city,String clgname,int fees) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.dept=dept;
        this.city=city;
        this.clgname=clgname;
        this.fees=fees;
    }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getClgname() {
		return clgname;
	}

	public void setClgname(String clgname) {
		this.clgname = clgname;
	}

	public int getFees() {
		return fees;
	}

	public void setFees(int fees) {
		this.fees = fees;
	}
    
	}


