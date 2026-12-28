package lab6;

import java.lang.annotation.*;

/**
 * Аннотация для хранения двух обязательных значений:
 * строки и целого числа.
 * Применяется к классам и доступна во время выполнения программы.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Two {

    /**
     * Возвращает строковое значение аннотации.
     *
     * @return строковое значение свойства first
     */
    String first();

    /**
     * Возвращает целочисленное значение аннотации.
     *
     * @return целочисленное значение свойства second
     */
    int second();
}