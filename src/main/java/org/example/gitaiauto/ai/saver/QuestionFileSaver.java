package org.example.gitaiauto.ai.saver;

public class QuestionFileSaver extends FileSaverTemplate{
    @Override
    protected void saveFiles(Object result, String baseDirPath) {
        writeToFile(baseDirPath, "question.txt", result.toString());
    }
}
