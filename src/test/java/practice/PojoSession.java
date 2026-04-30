package practice;

public class PojoSession 
{
	private String name;
	private String email;
	private String status;
	private String gender;
	
	PojoSession(String name , String email, String status , String gender)
	{
		this.name=name;
		this.email=email;
		this.status=status;
		this.gender=gender;
	}
		
		public void set_name(String name)
		{
			this.name=name;
		}
		public String get_name()
		{
			return name;
		}
		public void set_email(String name)
		{
			this.email=email;
		}
		public String get_email()
		{
			return name;
		}
		public void set_status(String name)
		{
			this.status=status;
		}
		public String get_status()
		{
			return name;
		}
		public void set_gender(String name)
		{
			this.gender=gender;
		}
		public String get_gender()
		{
			return name;
		}
	

}
