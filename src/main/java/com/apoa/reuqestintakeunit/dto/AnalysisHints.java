package com.apoa.reuqestintakeunit.dto;

public class AnalysisHints {
    private boolean containsFileOperation;
    private boolean containsCodeGeneration;
    private boolean containsSystemInteraction;
    private String riskLevel;
    private String complexity;
    private boolean requiresMultiStepWorkflow;

    private Flags flags;

    public AnalysisHints(boolean containsFileOperation,
                         boolean containsCodeGeneration,
                         boolean containsSystemInteraction,
                         String riskLevel,
                         String complexity,
                         boolean requiresMultiStepWorkflow,
                         Flags flags) {
        this.containsFileOperation = containsFileOperation;
        this.containsCodeGeneration = containsCodeGeneration;
        this.containsSystemInteraction = containsSystemInteraction;
        this.riskLevel = riskLevel;
        this.complexity = complexity;
        this.requiresMultiStepWorkflow = requiresMultiStepWorkflow;
        this.flags = flags;
    }

    public static class Flags {
        private boolean aggressive;
        private boolean slangDetected;
        private boolean unsafeContent;

        public Flags(boolean aggressive, boolean slangDetected, boolean unsafeContent) {
            this.aggressive = aggressive;
            this.slangDetected = slangDetected;
            this.unsafeContent = unsafeContent;
        }

        public boolean isAggressive() {
            return aggressive;
        }

        public void setAggressive(boolean aggressive) {
            this.aggressive = aggressive;
        }

        public boolean isSlangDetected() {
            return slangDetected;
        }

        public void setSlangDetected(boolean slangDetected) {
            this.slangDetected = slangDetected;
        }

        public boolean isUnsafeContent() {
            return unsafeContent;
        }

        public void setUnsafeContent(boolean unsafeContent) {
            this.unsafeContent = unsafeContent;
        }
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
    public Flags getFlags() {
        return flags;
    }
    public void setFlags(Flags flags) {
        this.flags = flags;
    }
}
