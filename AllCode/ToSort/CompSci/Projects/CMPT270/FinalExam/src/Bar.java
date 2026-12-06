public class Bar extends Foo {
    private Integer w;

    public Bar(){
        w=4;
    }

    public void doSomethingFoo(){
        x=6;
    }

    public void doSomethingElse(){
        System.out.println("Howdy");
    }

    public void doSomethingBar(){
        super.doSomethingElse();
    }

    public Integer getW(){
        return w;
    }
}
