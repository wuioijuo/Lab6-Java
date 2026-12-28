package lab6;

import java.lang.annotation.*;

/**
 * Аннотация для указания класса, который считается типом по умолчанию.
 * Может применяться к классам и полям и доступна во время выполнения программы.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface Default {

    /**
     * Возвращает класс, указанный в качестве типа по умолчанию.
     *
     * @return класс по умолчанию
     */
    Class<?> value();
}