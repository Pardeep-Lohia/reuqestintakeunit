package com.apoa.reuqestintakeunit.dto;

public class AnalysisHints {
    private boolean containsFileOperation;
    private boolean containsCodeGeneration;
    private boolean containsSystemInteraction;
    private String riskLevel;
    private String complexity;
    private boolean requiresMultiStepWorkflow;

    public AnalysisHints(boolean containsFileOperation,
                         boolean containsCodeGeneration,
                         boolean containsSystemInteraction,
                         String riskLevel,
                         String complexity,
                         boolean requiresMultiStepWorkflow) {
        this.containsFileOperation = containsFileOperation;
        this.containsCodeGeneration = containsCodeGeneration;
        this.containsSystemInteraction = containsSystemInteraction;
        this.riskLevel = riskLevel;
        this.complexity = complexity;
        this.requiresMultiStepWorkflow = requiresMultiStepWorkflow;
    }
    // getters and setters
    public boolean isContainsFileOperation() {
        return containsFileOperation;
    }
    public void setContainsFileOperation(boolean containsFileOperation) {
        this.containsFileOperation = containsFileOperation;
    }
    public boolean isContainsCodeGeneration() {
        return containsCodeGeneration;
    }
    public void setContainsCodeGeneration(boolean containsCodeGeneration) {
        this.containsCodeGeneration = containsCodeGeneration;
    }
    public boolean isContainsSystemInteraction() {
        return containsSystemInteraction;
    }
    public void setContainsSystemInteraction(boolean containsSystemInteraction) {
        this.containsSystemInteraction = containsSystemInteraction;
    }
    public String getRiskLevel() {
        return riskLevel;
    }
    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
    public String getComplexity() {
        return complexity;
    }
    public void setComplexity(String complexity) {
        this.complexity = complexity;
    }
    public boolean isRequiresMultiStepWorkflow() {
        return requiresMultiStepWorkflow;
    }
    public void setRequiresMultiStepWorkflow(boolean requiresMultiStepWorkflow) {
        this.requiresMultiStepWorkflow = requiresMultiStepWorkflow;
    }
    
}