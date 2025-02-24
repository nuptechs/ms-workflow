package easynup.workflow.config;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

public class CustomPhysicalNamingStrategy extends PhysicalNamingStrategyStandardImpl {

    private static final String[] EXCLUDED_COLUMNS = {
            "createddate", "lastmodifieddate", "lastmodifiedby", "createdby"
    };

    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment context) {
        if (name == null) {
            return null;
        }

        // Converte o nome da tabela para snake_case
        String snakeCase = toSnakeCase(name.getText());
        return Identifier.toIdentifier(snakeCase);
    }

    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment context) {
        if (name == null) {
            return null;
        }

        String columnName = name.getText();

        for (String excluded : EXCLUDED_COLUMNS) {
            if (excluded.equalsIgnoreCase(columnName)) {
                return Identifier.toIdentifier(columnName);
            }
        }

        String snakeCase = toSnakeCase(columnName);
        return Identifier.toIdentifier(snakeCase);
    }

    private String toSnakeCase(String text) {
        StringBuilder result = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                if (result.length() > 0) {
                    result.append("_");
                }
                result.append(Character.toLowerCase(c));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
