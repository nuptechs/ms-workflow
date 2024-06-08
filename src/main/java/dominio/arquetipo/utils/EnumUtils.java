package dominio.arquetipo.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

public class EnumUtils {

    public static SimpleEntry of(Integer id, String descricao) {
        return new SimpleEntry(id, descricao);
    }

    @AllArgsConstructor
    @Getter
    @Setter
    public static class SimpleEntry {
        private Integer id;
        private String descricao;
    }
}
