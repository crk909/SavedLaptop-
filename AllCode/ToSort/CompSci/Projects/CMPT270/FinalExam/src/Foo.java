public class Foo {
    Integer x;
    private Integer y;

    public Foo(){
        x= 1;
        y=2;
    }

    public Foo(int x1, int y1){
        x = x1;
        y = y1;
    }

    public void doSomethingFoo(){
        x=5;
    }

    public void doSomethingElse(){
        doSomethingFoo();
    }

    public Integer getY(){
        return y;
    }
}

