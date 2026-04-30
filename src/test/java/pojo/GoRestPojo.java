package pojo;

//pojo :-- plain old java object
//rules for creating pojo classes
//this class cannot never be child class
//this class is an independent class
//this class pure work on encapsulation concept
//1.private data member
//2.public getter and setters
//3.constructor

public class GoRestPojo 
{
	
	private String name;
	private String email;
	private String status;
	private String gender;
	
	public GoRestPojo(String name,String email,String gender,String status)
	{
		this.name=name;
		this.email=email;
		this.status=status;
		this.gender=gender;
	}
	public void SetName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void SetEmail(String email)
	{
		this.email=email;
	}
	public String getEmail()
	{
		return email;
	}
	public void SetStatus(String status)
	{
		this.status=status;
	}
	public String getStatus()
	{
		return status;
	}
	public void SetGender(String gender)
	{
		this.gender=gender;
	}
	public String Getgender()
	{
		return gender;
	}

}
