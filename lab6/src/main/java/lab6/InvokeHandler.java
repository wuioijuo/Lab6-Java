package lab6;

import java.lang.reflect.Method;

/**
 * Обработчик аннотации {@link Invoke}.
 * Находит отмеченные методы переданного объекта и вызывает их с помощью Reflection API.
 */
public class InvokeHandler {

    /**
     * Создаёт обработчик аннотации {@link Invoke}.
     */
    public InvokeHandler() {
    }

    /**
     * Находит все объявленные в классе объекта методы с аннотацией {@link Invoke}
     * и автоматически вызывает каждый из них.
     *
     * @param object объект, методы которого необходимо проверить и вызвать
     * @throws ReflectiveOperationException если не удалось получить доступ к методу
     *                                      или вызвать его через Reflection API
     * @throws NullPointerException если вместо объекта передан null
     */
    public static void invoke(Object object) throws ReflectiveOperationException {
        Method[] methods = object.getClass().getDeclaredMethods();

        for (Method method : methods) {
            if (method.isAnnotationPresent(Invoke.class)) {
                method.invoke(object);
            }
        }
    }
}