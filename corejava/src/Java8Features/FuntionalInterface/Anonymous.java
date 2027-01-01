

public interface Anonymous1 {
    abstract void Sugar();
}

public static void main(String[] args) {
    Anonymous1 Call = new Anonymous1() {
        @Override
        public void Sugar() {
            System.out.println("I am Anonymous1 Class");


        }

    };  Call.Sugar();
}