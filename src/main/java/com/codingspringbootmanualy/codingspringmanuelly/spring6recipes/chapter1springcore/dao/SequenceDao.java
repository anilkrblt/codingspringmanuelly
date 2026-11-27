package com.codingspringbootmanualy.codingspringmanuelly.spring6recipes.chapter1springcore.dao;

public interface SequenceDao {
    Sequence getSequence(String sequenceId);

    int getNextValue(String sequenceId);
}
