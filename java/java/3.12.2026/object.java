class main{
    public int a;
    void display(){
        System.out.print(a);
    }

}
class object{
    static public void main(String[] args)
    {
        main obj=new main();
        obj.a=10;
        obj.display();
    }
}