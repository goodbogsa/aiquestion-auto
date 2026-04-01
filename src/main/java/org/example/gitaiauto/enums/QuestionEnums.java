package org.example.gitaiauto.enums;


import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum  QuestionEnums {

    SIMPLE_QUESTION("普通问题格式", "simple_question");
    private final String text;
    private final String value;

    QuestionEnums(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 枚举值的value
     * @return 枚举值
     */
    public static QuestionEnums getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (QuestionEnums anEnum : QuestionEnums.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}
