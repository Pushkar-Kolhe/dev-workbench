package c07_PredefinedFunctionalInterface;

public class PredefinedFunction {

    public static void main(String[] args) {

        interface Processor {
            int process(int number);  // this is abstract method
        }
        // 01. Traditional Way
        class Square implements Processor {
            @Override
            public int process(int number) {
                return number * number;
            }
        }
        Processor square = new Square();
        System.out.println("Traditional Way :" + square.process(10));

        //02. Anonymous Class
        Processor square2 = new Square() {
            @Override
            public int process(int number) {
                return number * number;
            }
        };
        System.out.println("Anonymous Class" + square2.process(20));


        // 03. Lambda Expression
        Processor LambdaCube = number -> number * number * number;
        System.out.println("Traditional Way :" + LambdaCube.process(10));

        //04. Method Reference

        Processor MethodReference = PredefinedFunction::Cube1;
        System.out.println("Method Reference " + MethodReference.process(20));
    }

    public static int Cube1(int number)

    {
        return number * number * number;
    }
}



