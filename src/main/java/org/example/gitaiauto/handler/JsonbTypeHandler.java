package org.example.gitaiauto.handler;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;
import org.postgresql.util.PGobject;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 处理 PostgreSQL jsonb 类型的 TypeHandler
 * 支持 Java 对象（如 List、Map、String）与 jsonb 的相互转换
 */
@MappedTypes({Object.class})  // 可处理任意 Java 对象，也可以指定具体类型如 List.class
public class JsonbTypeHandler extends BaseTypeHandler<Object> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, Object parameter, JdbcType jdbcType) throws SQLException {
        PGobject jsonObject = new PGobject();
        jsonObject.setType("jsonb");
        // 将 Java 对象转为 JSON 字符串（这里使用 Jackson，你可以换成 Fastjson 等）
        String jsonString = null;
        try {
            jsonString = new com.fasterxml.jackson.databind.ObjectMapper().writeValueAsString(parameter);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        jsonObject.setValue(jsonString);
        ps.setObject(i, jsonObject);
    }

    @Override
    public Object getNullableResult(ResultSet rs, String columnName) throws SQLException {
        String jsonString = rs.getString(columnName);
        if (jsonString == null) return null;
        // 反序列化为 Java 对象，这里以 Object 为例，你可以根据实际类型转换
        return parseJson(jsonString);
    }

    @Override
    public Object getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        String jsonString = rs.getString(columnIndex);
        if (jsonString == null) return null;
        return parseJson(jsonString);
    }

    @Override
    public Object getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        String jsonString = cs.getString(columnIndex);
        if (jsonString == null) return null;
        return parseJson(jsonString);
    }

    private Object parseJson(String jsonString) {
        // 这里需要根据你的业务需求反序列化为具体类型（如 List<String> 或 Map）
        // 示例：使用 Jackson 转为 Object（可转为 Map）
        try {
            return new com.fasterxml.jackson.databind.ObjectMapper().readValue(jsonString, Object.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse JSON: " + jsonString, e);
        }
    }
}