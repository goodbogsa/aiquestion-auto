package org.example.gitaiauto.ai.parser;

public abstract class QuestionParseTemplate<T> {
    /**
     * 模板方法：解析问题的标准流程
     *
     * @param result 生成的结果集
     * @return 解析结果对象
     */
    public abstract T parseQuestionInsertDB(String result,Long userId);

}
