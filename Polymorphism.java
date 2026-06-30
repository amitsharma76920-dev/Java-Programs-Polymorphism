
class A
{
    void show(int x,int y)
    {
        System.out.println("sum " + (x+y));
    }

    void Show1(String x,String y)
    {
        System.out.println(x+y);
    }
}

class Polymorphism
{
    public static void main(String ar[])
    {
        A a1 = new A();
        a1.show(10,20);
        a1.Show1("ram","syam");
    }
}




















