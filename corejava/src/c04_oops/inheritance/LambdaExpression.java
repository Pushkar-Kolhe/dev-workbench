package c04_oops.inheritance;
public class LambdaExpression {
    @FunctionalInterface
    interface Method1 {
        void method1();
    }

    public static void main(String[] args) {
        Method1 ref = new Method1() {
            @Override
            public void method1() {
                System.out.println("method1");
            }
        };
        ref.method1();
    }
}
