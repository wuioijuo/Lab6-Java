package lab6;

/**
 * Обработчик аннотации {@link Two}.
 * Извлекает и выводит значения её обязательных свойств.
 */
public class TwoHandler {

    /**
     * Создаёт обработчик аннотации {@link Two}.
     */
    public TwoHandler() {
    }

    /**
     * Выводит значения свойств first и second аннотации {@link Two}.
     * Если аннотация на классе отсутствует, выводит соответствующее сообщение.
     *
     * @param type класс, у которого необходимо проверить аннотацию @Two
     * @throws NullPointerException если вместо класса передан null
     */
    public static void print(Class<?> type) {
        Two annotation = type.getAnnotation(Two.class);

        if (annotation == null) {
            System.out.println("Аннотация @Two не найдена");
        } else {
            System.out.println("first = " + annotation.first());
            System.out.println("second = " + annotation.second());
        }
    }
}