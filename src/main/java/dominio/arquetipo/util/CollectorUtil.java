package dominio.arquetipo.util;

import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CollectorUtil {

    public static <T> Collector<T, ?, T> toSingleton() {
        return Collectors.collectingAndThen(
                Collectors.toList(),
                list -> {
                    if (list.size() > 1) {
                        T item1 = list.get(0);
                        T item2 = list.get(1);
                        throw new IllegalStateException(
                                "Can not collect to singleton (more than 1 item found):\n" +
                                item1.toString() + "\n" +
                                item2.toString());
                    }
                    if (list.isEmpty())
                        return (T)null;
                    return list.get(0);
                }
        );
    }
}
