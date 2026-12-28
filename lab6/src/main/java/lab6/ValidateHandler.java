package lab6;

/**
 * Обработчик аннотации {@link Validate}.
 * Извлекает из класса список типов, указанных в аннотации,
 * и выводит их полные имена.
 */
public class ValidateHandler {

    /**
     * Создаёт обработчик аннотации {@link Validate}.
     */
    public ValidateHandler() {
    }

    /**
     * Выводит полные имена всех классов, перечисленных в аннотации {@link Validate}.
     * Если аннотация отсутствует, выводит соответствующее сообщение.
     *
     * @param type класс, у которого необходимо проверить аннотацию @Validate
     * @throws NullPointerException если вместо класса передан null
     */
    public static void print(Class<?> type) {
        Validate annotation = type.getAnnotation(Validate.class);

        if (annotation == null) {
            System.out.println("Аннотация @Validate не найдена");
            return;
        }

        for (Class<?> item : annotation.value()) {
            System.out.println(item.getName());
        }
    }
}