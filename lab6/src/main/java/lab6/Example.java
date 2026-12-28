package lab6;

/**
 * Демонстрационный класс, на котором размещены все шесть аннотаций лабораторной работы.
 * Используется для проверки работы обработчиков аннотаций.
 */
@Default(String.class)
@ToString
@Validate({String.class, Integer.class})
@Two(first = "Вариант", second = 3)
@Cache({"users", "orders"})
public class Example {

    /**
     * Создаёт демонстрационный объект с начальными значениями полей.
     */
    public Example() {
    }

    /**
     * Имя пользователя, отображаемое при формировании строкового представления объекта.
     */
    @SuppressWarnings("unused")
    private String name = "Vasya";

    /**
     * Номер курса; для этого поля указан тип по умолчанию Integer.
     */
    @Default(Integer.class)
    private int course = 2;

    /**
     * Пароль, исключённый из строкового представления объекта.
     */
    @ToString(Mode.NO)
    private String password = "12345";

    /**
     * Первый демонстрационный метод, отмеченный аннотацией {@link Invoke}.
     * Вызывается обработчиком {@link InvokeHandler} автоматически.
     */
    @Invoke
    public void firstMethod() {
        System.out.println("Вызван метод firstMethod");
    }

    /**
     * Второй демонстрационный метод без аннотации {@link Invoke}.
     * Не вызывается обработчиком {@link InvokeHandler} автоматически.
     */
    public void secondMethod() {
        System.out.println("Вызван метод secondMethod");
    }

    /**
     * Третий демонстрационный метод, отмеченный аннотацией {@link Invoke}.
     * Вызывается обработчиком {@link InvokeHandler} автоматически.
     */
    @Invoke
    public void thirdMethod() {
        System.out.println("Вызван метод thirdMethod");
    }
}