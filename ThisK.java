class Z
{
int x,y;
static int z=5;
static void f1()
{
System.out.println("parents fun1");
}

}
class A extends Z
{
private int x,y; //instance var
static int z=8;
void setData(int x,int y)
{
super.x=x;
super.y=y;
}
void display()
{
System.out.println(super.x);
System.out.println(super.y);
System.out.println(A.z);

}

}
class ThisK
{
public static void main(String args[])
{
A a1=new A();
a1.f1();
a1.setData(4,5);
a1.display();
}


}