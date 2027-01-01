public interface demo2 {
    //  ANONYMOUS CLASS

    abstract void Burger();

    abstract void Capachino();
}

public static void main(String[] args) {
    demo2 A1 = new demo2() {
        @Override
        public void Burger() {
            System.out.println("I eat Burger ");

        }

        @Override
        public void Capachino() {
            System.out.println("I drink Capachino");

        }

    };
    A1.Burger();
    A1.Capachino(); // Calling Method
}
