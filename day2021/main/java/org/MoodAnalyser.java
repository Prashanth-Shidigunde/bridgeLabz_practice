package org;

public class MoodAnalyser {
    private String message;
    public MoodAnalyser(String message){
        this.message=message;
    }
    public String analyseMood() throws MoodAnalysisException{
        if(message==null){
            throw new MoodAnalysisException(MoodAnalysisException.ExceptionType.ENTERED_NULL,"Mood should not be null");
        }
        if(message.length()==0){
            throw new MoodAnalysisException(MoodAnalysisException.ExceptionType.ENTERED_EMPTY,"Mood should not be empty");
        }
        if(message.toLowerCase().contains("sad")){
            return "SAD";
        }
        return "HAPPY";
    }
}
