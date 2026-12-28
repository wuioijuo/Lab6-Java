package lab6;

/**
 * Обработчик аннотации {@link Cache}.
 * Извлекает из класса список кешируемых областей и выводит его на экран.
 */
public class CacheHandler {

    /**
     * Создаёт обработчик аннотации {@link Cache}.
     */
    public CacheHandler() {
    }

    /**
     * Выводит названия областей, указанных в аннотации {@link Cache}.
     * Если аннотация отсутствует или содержит пустой массив,
     * выводит соответствующее сообщение.
     *
     * @param type класс, у которого необходимо проверить аннотацию @Cache
     * @throws NullPointerException если вместо класса передан null
     */
    public static void print(Class<?> type) {
        Cache annotation = type.getAnnotation(Cache.class);

        if (annotation == null || annotation.value().length == 0) {
            System.out.println("Список кешируемых областей пуст");
            return;
        }

        for (String region : annotation.value()) {
            System.out.println(region);
        }
    }
}