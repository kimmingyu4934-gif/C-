package 김민규;

public class ProgramBasic 
{
	public static void main(String[] args) throws Throwable
	{
		Rectangle r;
		
		r = new Rectangle();
	}
}

class Shape
{
	private int x, y;
	public Shape()//2
	{
		this(0,0);//3
		System.out.println("Shape 생성자");
	}
	public Shape(int xloc, int yloc)//5
	{
		x = xloc; y = yloc;
		System.out.println("Shape 유인 생성자");
	}
}

class Rectangle extends Shape
{
	private int width, height;
	public Rectangle()//1
	{
		this(0,0,0,0);//2
		System.out.println("Rectangle 생성자");
	}
	public Rectangle(int x, int y, int w, int h)//3
	{
		super(x,y);//4
		width = w; height = h;
		System.out.println("Rectangle 유인생성자");
	}
}
