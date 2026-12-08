package com.example.demo.entity;

import java.util.List;

public class ProductAnalysis {
    private String category;
    private List<String> features;
    private List<String> targetAudience;
    private List<String> pros;
    private List<String> cons;

    public ProductAnalysis() {
    }

    public ProductAnalysis(String category, List<String> features, List<String> targetAudience, List<String> pros, List<String> cons) {
        this.category = category;
        this.features = features;
        this.targetAudience = targetAudience;
        this.pros = pros;
        this.cons = cons;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<String> getFeatures() {
        return features;
    }

    public void setFeatures(List<String> features) {
        this.features = features;
    }

    public List<String> getTargetAudience() {
        return targetAudience;
    }

    public void setTargetAudience(List<String> targetAudience) {
        this.targetAudience = targetAudience;
    }

    public List<String> getPros() {
        return pros;
    }

    public void setPros(List<String> pros) {
        this.pros = pros;
    }

    public List<String> getCons() {
        return cons;
    }

    public void setCons(List<String> cons) {
        this.cons = cons;
    }
}
