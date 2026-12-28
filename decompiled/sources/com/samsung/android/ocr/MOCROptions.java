package com.samsung.android.ocr;

/* JADX INFO: loaded from: classes2.dex */
public class MOCROptions {
    private final boolean detectTables;
    private final boolean disableLineProcessing;
    private final int engineSpec;
    private final boolean filterIcons;
    private final boolean forceLang;
    private final boolean getCharResult;
    private final int imageType;
    private final int languageMode;
    private final int numThreads;
    private final int ocrMode;
    private final boolean optimizeCpu;
    private final boolean useBeamSearch;

    public static class Builder {
        private boolean useBeamSearch = false;
        private boolean disableLineProcessing = false;
        private boolean optimizeCpu = false;
        private boolean getCharResult = false;
        private boolean forceLang = false;
        private int numThreads = 4;
        private boolean filterIcons = true;
        private boolean detectTables = true;
        private int languageMode = MOCRConstants.MOCRLanguageMode.Auto.getValue();
        private int ocrMode = MOCRConstants.MOCRSTRBackbone.Auto.getValue();
        private int engineSpec = MOCRConstants.MOCRSpec.HighAccuracy.getValue();
        private int imageType = MOCRConstants.MOCRImageType.Generic.getValue();

        public MOCROptions build() {
            return new MOCROptions(this, 0);
        }

        public Builder setDetectTables(boolean z9) {
            this.detectTables = z9;
            return this;
        }

        public Builder setDisableLineProcessing(boolean z9) {
            this.disableLineProcessing = z9;
            return this;
        }

        public Builder setEngineSpec(int i11) {
            this.engineSpec = i11;
            return this;
        }

        public Builder setFilterIcons(boolean z9) {
            this.filterIcons = z9;
            return this;
        }

        public Builder setForceLang(boolean z9) {
            this.forceLang = z9;
            return this;
        }

        public Builder setGetCharResult(boolean z9) {
            this.getCharResult = z9;
            return this;
        }

        public Builder setImageType(int i11) {
            this.imageType = i11;
            return this;
        }

        public Builder setLanguageMode(int i11) {
            this.languageMode = i11;
            return this;
        }

        public Builder setNumThreads(int i11) {
            this.numThreads = i11;
            return this;
        }

        public Builder setOptimizeCpu(boolean z9) {
            this.optimizeCpu = z9;
            return this;
        }

        public Builder setSTRBackbone(int i11) {
            this.ocrMode = i11;
            return this;
        }

        public Builder setUseBeamSearch(boolean z9) {
            this.useBeamSearch = z9;
            return this;
        }
    }

    public /* synthetic */ MOCROptions(Builder builder, int i11) {
        this(builder);
    }

    public int getEngineSpec() {
        return this.engineSpec;
    }

    public int getImageType() {
        return this.imageType;
    }

    public int getLanguageMode() {
        return this.languageMode;
    }

    public int getNumThreads() {
        return this.numThreads;
    }

    public int getSTRBackbone() {
        return this.ocrMode;
    }

    public boolean isDetectTables() {
        return this.detectTables;
    }

    public boolean isDisableLineProcessing() {
        return this.disableLineProcessing;
    }

    public boolean isFilterIcons() {
        return this.filterIcons;
    }

    public boolean isForceLang() {
        return this.forceLang;
    }

    public boolean isGetCharResult() {
        return this.getCharResult;
    }

    public boolean isOptimizeCpu() {
        return this.optimizeCpu;
    }

    public boolean isUseBeamSearch() {
        return this.useBeamSearch;
    }

    private MOCROptions(Builder builder) {
        this.useBeamSearch = builder.useBeamSearch;
        this.disableLineProcessing = builder.disableLineProcessing;
        this.optimizeCpu = builder.optimizeCpu;
        this.getCharResult = builder.getCharResult;
        this.forceLang = builder.forceLang;
        this.numThreads = builder.numThreads;
        this.filterIcons = builder.filterIcons;
        this.detectTables = builder.detectTables;
        this.languageMode = builder.languageMode;
        this.ocrMode = builder.ocrMode;
        this.engineSpec = builder.engineSpec;
        this.imageType = builder.imageType;
    }
}
