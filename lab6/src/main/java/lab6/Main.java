package lab6;

/**
 * Главный класс программы.
 * Создаёт демонстрационный объект и последовательно показывает работу всех шести аннотаций.
 */
public class Main {

    /**
     * Создаёт экземпляр главного класса программы.
     */
    public Main() {
    }

    /**
     * Точка входа в программу. Запускает обработчики аннотаций
     * {@code @Invoke}, {@code @Default}, {@code @ToString},
     * {@code @Validate}, {@code @Two} и {@code @Cache}.
     *
     * @param args аргументы командной строки; в данной программе не используются
     * @throws ReflectiveOperationException если при поиске или вызове методов
     *                                      через Reflection API возникает ошибка
     */
    public static void main(String[] args) throws ReflectiveOperationException {
        Example example = new Example();

        System.out.println("ЛАБОРАТОРНАЯ РАБОТА № 6");
        System.out.println("Вариант 3");

        System.out.println("\nЗадание 1. @Invoke");
        InvokeHandler.invoke(example);

        System.out.println("\nЗадание 2. @Default");
        System.out.print("Тип по умолчанию для класса: ");
        DefaultHandler.print(Example.class);
        System.out.print("Тип по умолчанию для поля course: ");
        DefaultHandler.print(Example.class.getDeclaredField("course"));

        System.out.println("\nЗадание 3. @ToString");
        System.out.println(ToStringHandler.create(example));

        System.out.println("\nЗадание 4. @Validate");
        ValidateHandler.print(Example.class);

        System.out.println("\nЗадание 5. @Two");
        TwoHandler.print(Example.class);

        System.out.println("\nЗадание 6. @Cache");
        CacheHandler.print(Example.class);
    }
}