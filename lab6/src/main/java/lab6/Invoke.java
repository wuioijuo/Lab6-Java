package lab6;

import java.lang.annotation.*;

/**
 * Аннотация для пометки методов, которые должны вызываться автоматически.
 * Обработчик {@link InvokeHandler} находит отмеченные методы с помощью Reflection API.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Invoke {
}