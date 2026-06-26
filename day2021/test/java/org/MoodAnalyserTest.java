package org;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoodAnalyserTest {

    @Test
    public void givenSadMood_ShouldReturnSad() throws MoodAnalysisException{
        MoodAnalyser analyser =
                new MoodAnalyser("I am in Sad Mood");

        assertEquals("SAD",
                analyser.analyseMood());
    }

    @Test
    public void givenHappyMood_ShouldReturnHappy() throws MoodAnalysisException {
        MoodAnalyser analyser =
                new MoodAnalyser("I am in Happy Mood");

        assertEquals("HAPPY",
                analyser.analyseMood());
    }
    @Test
    public void givenAnyMood_ShouldReturnHappy() throws MoodAnalysisException {
        MoodAnalyser analyser =
                new MoodAnalyser("I am in Any Mood");

        assertEquals("HAPPY",
                analyser.analyseMood());
    }
    @Test
    public void givenEmptyMood_ShouldThrowException() throws MoodAnalysisException{

        MoodAnalyser analyser =
                new MoodAnalyser("");

        MoodAnalysisException exception =
                assertThrows(
                        MoodAnalysisException.class,
                        () -> analyser.analyseMood()
                );

        assertEquals(
                "Mood should not be empty",
                exception.getMessage()
        );
        assertEquals(MoodAnalysisException.ExceptionType.ENTERED_EMPTY,exception.type);
    }

    @Test
    public void givenNullMood_ShouldThrowException() throws MoodAnalysisException {

        MoodAnalyser analyser =
                new MoodAnalyser(null);

        MoodAnalysisException exception =
                assertThrows(
                        MoodAnalysisException.class,
                        () -> analyser.analyseMood()
                );

        assertEquals(
                "Mood should not be null",
                exception.getMessage()
        );
        assertEquals(
                MoodAnalysisException.ExceptionType.ENTERED_NULL,exception.type
        );
    }

}