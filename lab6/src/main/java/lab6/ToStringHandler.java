package lab6;

import java.lang.reflect.Field;

/**
 * Обработчик аннотации {@link ToString}.
 * Формирует строковое представление объекта с учётом настроек отображения его полей.
 */
public class ToStringHandler {

    /**
     * Создаёт обработчик аннотации {@link ToString}.
     */
    public ToStringHandler() {
    }

    /**
     * Создаёт строковое представление объекта, включая только разрешённые
     * аннотациями поля.
     * Если у поля есть собственная аннотация {@link ToString},
     * используется её значение.
     * Иначе применяется значение аннотации класса.
     *
     * @param object объект, для которого необходимо сформировать строковое представление
     * @return строка с именем класса и значениями полей, разрешённых для отображения
     * @throws NullPointerException если вместо объекта передан null
     * @throws RuntimeException если не удалось получить доступ к значению одного из полей
     */
    public static String create(Object object) {
        Class<?> type = object.getClass();
        ToString classAnnotation = type.getAnnotation(ToString.class);

        StringBuilder result = new StringBuilder(type.getSimpleName() + "{");
        boolean first = true;

        for (Field field : type.getDeclaredFields()) {
            ToString fieldAnnotation = field.getAnnotation(ToString.class);

            boolean show;
            if (fieldAnnotation != null) {
                show = fieldAnnotation.value() == Mode.YES;
            } else {
                show = classAnnotation != null
                        && classAnnotation.value() == Mode.YES;
            }

            if (show) {
                try {
                    field.setAccessible(true);

                    if (!first) {
                        result.append(", ");
                    }

                    result.append(field.getName())
                          .append("=")
                          .append(field.get(object));

                    first = false;
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        return result.append("}").toString();
    }
}