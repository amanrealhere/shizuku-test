package com.samsung.android.imagetranslation.util;

import com.samsung.android.imagetranslation.data.LttOcrResult;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
class LineWidthRule implements Rule {
    private static final double MAX_LINE_WIDTH_RATIO = 0.8d;
    private static final int MIN_LINE_COUNT = 2;

    /* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.LineWidthRule$1 */
    public class C27591 {
        double score = 0.0d;
        int multiLineBlockCount = 0;

        public C27591() {
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.imagetranslation.util.LineWidthRule$2 */
    public class C27602 {
        double value = 0.0d;

        public C27602() {
        }
    }

    public static class LineOutlierDetector {
        private double meanHeight;
        private double stdDeviation;

        public LineOutlierDetector(LttOcrResult.BlockInfo blockInfo) {
            this.meanHeight = 0.0d;
            this.stdDeviation = 0.0d;
            if (blockInfo.getLineInfo().size() > 2) {
                double meanHeight = getMeanHeight(blockInfo);
                this.meanHeight = meanHeight;
                this.stdDeviation = getStdDeviation(blockInfo, meanHeight);
            }
        }

        private static double getMeanHeight(LttOcrResult.BlockInfo blockInfo) {
            if (blockInfo.getLineInfo().isEmpty()) {
                return 0.0d;
            }
            return blockInfo.getLineInfo().stream().mapToInt(new C2774n()).average().orElse(0.0d);
        }

        private static double getStdDeviation(LttOcrResult.BlockInfo blockInfo, final double d11) {
            if (blockInfo.getLineInfo().isEmpty()) {
                return 0.0d;
            }
            return Math.sqrt((blockInfo.getLineInfo().stream().mapToDouble(new C2772l()).reduce(0.0d, new DoubleBinaryOperator() { // from class: com.samsung.android.imagetranslation.util.m
                @Override // java.util.function.DoubleBinaryOperator
                public final double applyAsDouble(double d12, double d13) {
                    return LineWidthRule.LineOutlierDetector.lambda$getStdDeviation$2(d11, d12, d13);
                }
            }) / ((double) blockInfo.getLineInfo().size())) - 1.0d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$getMeanHeight$0(LttOcrResult.LineInfo lineInfo) {
            return lineInfo.getRect().height();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ double lambda$getStdDeviation$1(LttOcrResult.LineInfo lineInfo) {
            return lineInfo.getRect().height();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ double lambda$getStdDeviation$2(double d11, double d12, double d13) {
            double d14 = d13 - d11;
            return (d14 * d14) + d12;
        }

        public boolean isOutlier(LttOcrResult.LineInfo lineInfo) {
            if (this.meanHeight == 0.0d) {
                return false;
            }
            return ((double) lineInfo.getRect().height()) > (this.stdDeviation * 1.25d) + this.meanHeight;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getScore$0(LttOcrResult.BlockInfo blockInfo) {
        return blockInfo.getLineInfo().size() >= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getScore$1(LineOutlierDetector lineOutlierDetector, LttOcrResult.LineInfo lineInfo) {
        return !lineOutlierDetector.isOutlier(lineInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$getScore$2(C27602 c27602, LttOcrResult.LineInfo lineInfo) {
        c27602.value += 1.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getScore$3(double d11, LttOcrResult.LineInfo lineInfo) {
        return ((double) lineInfo.getRect().width()) > d11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getScore$4(C27591 c27591, LttOcrResult.BlockInfo blockInfo) {
        final double maxLineWidth = ((double) BlockInfoUtil.getMaxLineWidth(blockInfo)) * MAX_LINE_WIDTH_RATIO;
        LineOutlierDetector lineOutlierDetector = new LineOutlierDetector(blockInfo);
        C27602 c27602 = new C27602();
        double dCount = blockInfo.getLineInfo().stream().filter(new C2768h(0, lineOutlierDetector)).peek(new C2764d(1, c27602)).filter(new Predicate() { // from class: com.samsung.android.imagetranslation.util.i
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LineWidthRule.lambda$getScore$3(maxLineWidth, (LttOcrResult.LineInfo) obj);
            }
        }).count();
        double d11 = c27591.score;
        double d12 = c27602.value;
        c27591.score = d11 + (d12 > 0.0d ? dCount / d12 : 0.0d);
        c27591.multiLineBlockCount++;
    }

    @Override // com.samsung.android.imagetranslation.util.Rule
    public double getScore(List<LttOcrResult.BlockInfo> list) {
        final C27591 c27591 = new C27591();
        list.stream().filter(new C2770j(0)).forEach(new Consumer() { // from class: com.samsung.android.imagetranslation.util.k
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.f17855a.lambda$getScore$4(c27591, (LttOcrResult.BlockInfo) obj);
            }
        });
        int i11 = c27591.multiLineBlockCount;
        if (i11 > 0) {
            return c27591.score / ((double) i11);
        }
        return 0.0d;
    }
}
