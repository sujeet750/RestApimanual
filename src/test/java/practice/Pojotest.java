package practice;

public class Pojotest 
{
      private String name;
      private String email;
      private String gender;
      private String status;
      
      public Pojotest(String name,String email,String gender,String status)
      {
         this.name=name;
         this.email=email;
         this.gender=gender;
         this.status=status;
         
      }
      
      public void setname(String name)
      {
    	  this.name=name;
      }
      public String getname()
      {
    	  return name;
      }
      public void setemail(String email)
      {
    	  this.email=email;
      }
      public String getemail()
      {
    	  return email;
      }
      public void setgender(String gender)
      {
    	  this.gender=gender;
      }
      public String getgender()
      {
    	  return gender;
      }
      public void setstatus(String status)
      {
    	  this.status=status;
      }
      public String getstatus()
      {
    	  return status;
      }
      
      
}
