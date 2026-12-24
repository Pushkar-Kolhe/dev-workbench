package c07_PredefinedFunctionalInterface;

import java.util.function.BiConsumer;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class demo1 {
    public static void main(String[] args) {
        class Student {
            int id;
            String name;

            Student(int id, String name) {
                this.id = id;
                this.name = name;
            }
        }
        Student student = new Student(21, "Pushkar");

        //01. Predicate
        Predicate<Student> p = s -> s.id > 100;
        /* p is reference of predicate */
        /*s is just Encapsulation temporary reference here */
        System.out.println("Predicate :" + p.test(student));

        //02. BiPredicate
        BiPredicate<Integer, Integer> isEven = (a, b) -> a % 2 == 0;
        System.out.println("BiPredicate isEven :" + isEven.test(14, 0));

        //03. Consumer
        Consumer<Integer> c = i -> System.out.println(i); //accepts i/p returns nothing
        c.accept(1);
        //04. BiConsumer
        BiConsumer<Integer, String> d = (num ,str) ->  System.out.println(num +" "+ str);
        d.accept(1, "Hello");



        }
    }

