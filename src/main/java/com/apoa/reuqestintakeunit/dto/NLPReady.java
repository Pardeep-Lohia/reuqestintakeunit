package com.apoa.reuqestintakeunit.dto;

import java.util.List;

public class NLPReady {
    private String[] tokens;
    private List<String> lemmatizedTokens;
    private boolean stopWordsRemoved;

    public NLPReady(String[] tokens2,
                    List<String> lemmatizedTokens,
                    boolean stopWordsRemoved) {
        this.tokens = tokens2;
        this.lemmatizedTokens = lemmatizedTokens;
        this.stopWordsRemoved = stopWordsRemoved;
    }
    // getters and setters
    public String[] getTokens() {
        return tokens;
    }
    public void setTokens(String[] tokens) {
        this.tokens = tokens;
    }
    public List<String> getLemmatizedTokens() {
        return lemmatizedTokens;
    }
    public void setLemmatizedTokens(List<String> lemmatizedTokens) {
        this.lemmatizedTokens = lemmatizedTokens;
    }
    public boolean isStopWordsRemoved() {
        return stopWordsRemoved;
    }
    public void setStopWordsRemoved(boolean stopWordsRemoved) {
        this.stopWordsRemoved = stopWordsRemoved;
    }
}

