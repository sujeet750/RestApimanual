package pojodserialize;

public class Productpojo 
{
	
	private int id;
	private String title;
	private double price;
	private String description;
	private String category;
	private String image;
	
	public Productpojo(int id,String title,double price,String description,String category,String image)
	{
		this.id=id;
		this.title=title;
		this.price=price;
		this.description=description;
		this.category=category;
		this.image=image;
	}
	public void setid(int id)
	{
		this.id=id;
	}
	public int getid()
	{
		return id;
	}
	public void setprice(double price)
	{
		this.price=price;
	}
	public double getprice()
	{
		return price;
	}
	public void setdesc(String description)
	{
		this.description=description;
	}
	public String getdesc()
	{
		return description;
	}
	public void secategory(String category)
	{
		this.category=category;
	}
	public String getcategory()
	{
		return category;
	}
	public void setimage(String image)
	{
		this.image=image;
	}
	public String getimage()
	{
		return image;
	}
	//Nested inner class
	private static class Rating
	{
		private float rate;
		private int count;
		
		public Rating(float rate, int count)
		{
			this.rate=rate;
			this.count=count;
		}
		public void setrate(float rate)
		{
			this.rate=rate;
		}
		public float getrate()
		{
			return rate;
		}
		public void setcount(int count)
		{
			this.count=count;
		}
		public int getcount()
		{
			return count;
		}
		
	}

}
