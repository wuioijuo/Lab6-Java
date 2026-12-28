package lab6;

import java.lang.annotation.*;

/**
 * Аннотация для хранения списка классов, которые требуется проверить.
 * Может применяться к классам и другим аннотациям
 * и доступна во время выполнения программы.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
public @interface Validate {

    /**
     * Возвращает массив классов, указанных для проверки.
     *
     * @return массив объектов Class, представляющих проверяемые типы
     */
    Class<?>[] value();
}