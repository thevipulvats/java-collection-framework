package com.engineeringdigest.collectionframework.functionalprogramming;

import java.util.function.Function;
import java.util.function.Predicate;

public class Composition {

    public static void main(String[] args) {

        //Predicate Composition
        Predicate<String> startWith = (text) -> text.startsWith("S");
        Predicate<String> endsWith = (text) -> text.endsWith("i");
        Predicate<String> startWithAndEndsWith = startWith.and(endsWith);
        Predicate<String> startWithOrEndsWith = startWith.or(endsWith);
        String intro = "Sumit Sirohi";
        String end = "Hello my name is Tri";
        Boolean resultAnd = startWithAndEndsWith.test(intro);
        Boolean resultOr = startWithOrEndsWith.test(end);
        System.out.println(resultOr);
        System.out.println(resultAnd);

        //Function Composition
        Function<Integer, Integer> multiply = (value) -> value * 2;
        Function<Integer, Integer> add      = (value) -> value + 3;

        Function<Integer, Integer> addThenMultiply = multiply.compose(add); //add before multiply
        Function<Integer, Integer> multiplyThenAdd = multiply.andThen(add); //multiply then add

        Integer result1 = addThenMultiply.apply(3);
        Integer result2 = multiplyThenAdd.apply(3);

        System.out.println(result1);
        System.out.println(result2);
    }
}
