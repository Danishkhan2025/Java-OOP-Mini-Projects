interface A {
    void meth1();
    void meth2();
      default void meth3(){
        System.out.println("may or may not override");

      }

}

class B implements A {

    @Override
    public void meth1() {

        System.out.println(" classB  meth1()");
    }

    @Override
    public void meth2() {
        System.out.println("classB meth2()");
    }

}

class C implements A {
    public void meth1() {
        System.out.println(" classC meth1()");

    }

    public void meth2() {
        System.out.println(" classC  meth1()");

    }
}

public class defaultmethodsinterface {
    public static void main(String[] args) {

        B b = new B();
        b.meth1();
        b.meth2();
        // calling of default method without implements and override
        b.meth3();

        C c = new C();
        c.meth1();
        c.meth2();
        c.meth3();
    }

}
