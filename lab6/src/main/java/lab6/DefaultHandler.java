package lab6;

import java.lang.reflect.AnnotatedElement;

/**
 * Обработчик аннотации {@link Default}.
 * Получает аннотацию у класса или поля и выводит имя указанного в ней класса.
 */
public class DefaultHandler {

    /**
     * Создаёт обработчик аннотации {@link Default}.
     */
    public DefaultHandler() {
    }

    /**
     * Выводит полное имя класса, указанного в аннотации {@link Default}.
     * Если аннотация на переданном элементе отсутствует,
     * выводит соответствующее сообщение.
     *
     * @param element элемент программы (например, класс или поле),
     *                который нужно проверить
     * @throws NullPointerException если вместо элемента передан null
     */
    public static void print(AnnotatedElement element) {
        Default annotation = element.getAnnotation(Default.class);

        if (annotation == null) {
            System.out.println("Аннотация @Default не найдена");
        } else {
            System.out.println(annotation.value().getName());
        }
    }
}