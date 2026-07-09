import java.lang.reflect.Field;

public class Processing<T> implements Logging<T> {
    @Override
    public void log(T data) {
        Field[] fields = data.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                System.out.println(field.getName()+": "+ field.get(data));
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
