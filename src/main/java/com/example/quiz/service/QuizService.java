package com.example.quiz.service;

import com.example.quiz.model.Option;
import java.util.*;

public class QuizService {
    public static boolean isAnswerCorrect(List<Option> options, List<Long> selected) {
        Set<Long> correct = new HashSet<>();
        Set<Long> chosen = new HashSet<>(selected);
        for (Option o : options) if (o.isCorrect) correct.add(o.id);
        return chosen.equals(correct);
    }
}
