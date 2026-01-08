package com.example.myapplication.models;

import java.io.Serializable;
import java.util.List;
import com.google.gson.annotations.SerializedName;

public class Country implements Serializable {

    @SerializedName("name")
    public Name name;

    @SerializedName("capital")
    public List<String> capital;

    @SerializedName("region")
    public String region;

    @SerializedName("population")
    public long population;

    @SerializedName("flags")
    public Flags flags;

    public String getCommonName() {
        return name != null ? name.common : "N/A";
    }

    public String getCapitalName() {
        return (capital != null && !capital.isEmpty()) ? capital.get(0) : "N/A";
    }

    public String getFlagPngUrl() {
        return flags != null ? flags.png : null;
    }

    // --- Inner Classes for JSON Mapping ---

    public static class Name implements Serializable {
        @SerializedName("common")
        public String common;
        @SerializedName("official")
        public String official;
    }

    public static class Flags implements Serializable {
        @SerializedName("png")
        public String png;
        @SerializedName("svg")
        public String svg;
    }
}