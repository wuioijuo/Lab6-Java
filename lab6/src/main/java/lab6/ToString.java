package lab6;

import java.lang.annotation.*;

/**
 * Аннотация, определяющая, какие поля объекта должны включаться
 * в его строковое представление.
 * Может применяться к классу и отдельным полям
 * и доступна во время выполнения программы.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.FIELD})
public @interface ToString {

    /**
     * Возвращает режим отображения.
     * По умолчанию используется {@link Mode#YES}.
     *
     * @return режим отображения: {@link Mode#YES} для включения поля
     *         или {@link Mode#NO} для его исключения
     */
    Mode value() default Mode.YES;
}