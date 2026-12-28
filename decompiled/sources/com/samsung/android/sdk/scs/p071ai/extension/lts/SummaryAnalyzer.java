package com.samsung.android.sdk.scs.p071ai.extension.lts;

/* JADX INFO: loaded from: classes2.dex */
public class SummaryAnalyzer {
    private double compressionHigh;
    private double compressionLow;
    private double coverageHigh;
    private double coverageLow;
    private double densityHigh;
    private double densityLow;
    private final SummaryReportGenerator mReportGenerator;

    public SummaryAnalyzer(SummaryReportGenerator summaryReportGenerator) {
        this.coverageLow = 0.33d;
        this.coverageHigh = 0.67d;
        this.densityLow = 1.0d;
        this.densityHigh = 2.0d;
        this.compressionLow = 2.5d;
        this.compressionHigh = 5.0d;
        if (summaryReportGenerator == null) {
            throw new IllegalArgumentException("SummaryReportGenerator cannot be null");
        }
        this.mReportGenerator = summaryReportGenerator;
    }

    public SummaryAnalysisResult analyze(String str, String str2) {
        if (str == null || str2 == null) {
            throw new NullPointerException("Source text and summary text cannot be null");
        }
        SummaryScores summaryScoresEvaluate = evaluate(str, str2);
        return new SummaryAnalysisResult(summaryScoresEvaluate, classifyStyle(summaryScoresEvaluate), interpretCoverage(summaryScoresEvaluate.coverage), interpretDensity(summaryScoresEvaluate.density), interpretCompression(summaryScoresEvaluate.compression));
    }

    public SummaryStyle classifyStyle(SummaryScores summaryScores) {
        String strInterpretCoverage = interpretCoverage(summaryScores.coverage);
        String strInterpretDensity = interpretDensity(summaryScores.density);
        String strInterpretCompression = interpretCompression(summaryScores.compression);
        if (strInterpretCoverage.equals("High") && strInterpretDensity.equals("High") && !strInterpretCompression.equals("High")) {
            return SummaryStyle.EXTRACTIVE;
        }
        return (strInterpretCoverage.equals("Low") && strInterpretDensity.equals("Low") && strInterpretCompression.equals("High")) ? SummaryStyle.ABSTRACTIVE : SummaryStyle.MIXED;
    }

    public SummaryScores evaluate(String str, String str2) {
        return new SummaryScores(SummaryEvaluator.calculateCoverage(str, str2), SummaryEvaluator.calculateDensity(str, str2), SummaryEvaluator.calculateCompression(str, str2));
    }

    public String generateSummaryReport(SummaryScores summaryScores) {
        return this.mReportGenerator.generateReport(summaryScores, interpretCoverage(summaryScores.coverage), interpretDensity(summaryScores.density), interpretCompression(summaryScores.compression), classifyStyle(summaryScores));
    }

    public String interpretCompression(double d11) {
        if (d11 < this.compressionLow) {
            return "Low";
        }
        return d11 < this.compressionHigh ? "Medium" : "High";
    }

    public String interpretCoverage(double d11) {
        if (d11 < this.coverageLow) {
            return "Low";
        }
        return d11 < this.coverageHigh ? "Medium" : "High";
    }

    public String interpretDensity(double d11) {
        if (d11 < this.densityLow) {
            return "Low";
        }
        return d11 < this.densityHigh ? "Medium" : "High";
    }

    public String generateSummaryReport(String str, String str2) {
        if (str != null && str2 != null) {
            return generateSummaryReport(evaluate(str, str2));
        }
        throw new NullPointerException("Source text and summary text cannot be null");
    }

    public SummaryAnalyzer(SummaryReportGenerator summaryReportGenerator, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.coverageLow = 0.33d;
        this.coverageHigh = 0.67d;
        this.densityLow = 1.0d;
        this.densityHigh = 2.0d;
        this.compressionLow = 2.5d;
        this.compressionHigh = 5.0d;
        if (summaryReportGenerator != null) {
            this.mReportGenerator = summaryReportGenerator;
            this.coverageLow = d11;
            this.coverageHigh = d12;
            this.densityLow = d13;
            this.densityHigh = d14;
            this.compressionLow = d15;
            this.compressionHigh = d16;
            return;
        }
        throw new IllegalArgumentException("SummaryReportGenerator cannot be null");
    }
}
