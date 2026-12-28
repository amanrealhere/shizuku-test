package com.samsung.android.sesl.extendImage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorSpace;
import android.graphics.ComposeShader;
import android.graphics.HardwareRenderer;
import android.graphics.Insets;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.SystemClock;
import android.util.Log;
import android.view.animation.PathInterpolator;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.cover.ScoverState;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
public class ExpandableDrawable extends Drawable {
    private static final boolean DEBUG_DETAILED_PERFORMANCE = false;
    private static final boolean DEBUG_DRAW_TIME = true;
    private static final boolean DEBUG_DRAW_TIME_TAG = false;
    private static final boolean DEBUG_EDGE_ANALYSIS = false;
    private static final boolean DEBUG_RECTS = false;
    public static final int DIRECTION_BOTTOM = 1;
    public static final int DIRECTION_LEFT = 2;
    public static final int DIRECTION_RIGHT = 3;
    public static final int DIRECTION_TOP = 0;
    private static final int DITHERING_LEVEL = 3;
    private static final int MAX_ANALYSIS_RETRY_COUNT = 3;
    private final String TAG;
    private int mAnalysisFailCount;
    private final RectF[] mAreaAnalysisRectFs;
    private final RectF[] mBlendRectFs;
    private int mBlurredBitmapHeight;
    private BitmapShader mBlurredBitmapShader;
    private final Matrix mBlurredBitmapShaderMatrix;
    private int mBlurredBitmapWidth;
    private int mCanvasHeight;
    private int mCanvasWidth;
    private final Paint mDebugPaint;
    private final RectF[] mGradientAnalysisRectFs;
    private final ExpandDrawInfo[] mGradientCaches;
    private boolean mHasLoadedAnalysisData;
    private final RectF mImageBoundsInView;
    private boolean mIsAnalyzing;
    private boolean mMutated;
    private boolean mNeedsColorAnalysis;
    private boolean mNeedsUpdateShaders;
    private final RectF[] mOutpaintingRectFs;
    private final RectF[] mOverlapDepthMaxRectFs;
    private volatile ExpandableConstantState mState;
    private final RectF mTempBoundsRectF;
    private final RectF mTempOutpaintingRectF;
    private final RectF mTempOutpaintingShaderRectF;
    private final RectF mTempOverlapRectF;
    private static final boolean WIDE_GAMUT_SUPPORTED = true;
    private static final boolean RENDER_NODE_BLUR_SUPPORTED = true;

    public static class EdgeColorGroup {
        private static final double EPSILON_S = 1.0E-4d;
        private int mStart;
        private int mEnd = 0;
        private int mLength = 0;
        private double mMaxL = 0.0d;
        private double mMaxA = 0.0d;
        private double mMaxB = 0.0d;
        private double mMinL = Double.MAX_VALUE;
        private double mMinA = Double.MAX_VALUE;
        private double mMinB = Double.MAX_VALUE;
        private double mSumL = 0.0d;
        private double mSumA = 0.0d;
        private double mSumB = 0.0d;
        private double mSumS = 0.0d;
        private double mMaxS = 0.0d;
        private double mMinS = Double.MAX_VALUE;
        private float mFirstH = -1.0f;
        private float mMaxShiftedH = 0.0f;
        private float mMinShiftedH = Float.MAX_VALUE;

        public EdgeColorGroup(int i11, double d11, double d12, double d13) {
            this.mStart = i11;
            add(i11, d11, d12, d13);
        }

        private double getAvgA() {
            return this.mSumA / ((double) this.mLength);
        }

        private double getAvgB() {
            return this.mSumB / ((double) this.mLength);
        }

        private double getAvgL() {
            return this.mSumL / ((double) this.mLength);
        }

        private double getAvgS() {
            return this.mSumS / ((double) this.mLength);
        }

        private double getRangeA() {
            return this.mMaxA - this.mMinA;
        }

        private double getRangeB() {
            return this.mMaxB - this.mMinB;
        }

        private float getRangeH() {
            if (this.mFirstH < 0.0f) {
                return 0.0f;
            }
            return this.mMaxShiftedH - this.mMinShiftedH;
        }

        private double getRangeL() {
            return this.mMaxL - this.mMinL;
        }

        private double getRangeS() {
            return this.mMaxS - this.mMinS;
        }

        public void add(int i11, double d11, double d12, double d13) {
            this.mEnd = i11;
            this.mLength = (i11 - this.mStart) + 1;
            this.mMaxL = Math.max(this.mMaxL, d11);
            this.mMinL = Math.min(this.mMinL, d11);
            this.mSumL += d11;
            this.mMaxA = Math.max(this.mMaxA, d12);
            this.mMinA = Math.min(this.mMinA, d12);
            this.mSumA += d12;
            this.mMaxB = Math.max(this.mMaxB, d13);
            this.mMinB = Math.min(this.mMinB, d13);
            this.mSumB += d13;
            double lABSaturation = ColorConverter.getLABSaturation(d12, d13);
            this.mSumS += lABSaturation;
            this.mMaxS = Math.max(this.mMaxS, lABSaturation);
            this.mMinS = Math.min(this.mMinS, lABSaturation);
            if (this.mFirstH < 0.0f) {
                this.mFirstH = lABSaturation > EPSILON_S ? ColorConverter.fastAngleDeg(d12, d13) : -1.0f;
            } else if (lABSaturation > EPSILON_S) {
                float fAcuteAngle = ColorConverter.acuteAngle(ColorConverter.fastAngleDeg(d12, d13), this.mFirstH);
                this.mMaxShiftedH = Math.max(this.mMaxShiftedH, fAcuteAngle);
                this.mMinShiftedH = Math.min(this.mMinShiftedH, fAcuteAngle);
            }
        }

        public int getEnd() {
            return this.mEnd;
        }

        public int getStart() {
            return this.mStart;
        }

        public double getWeight() {
            return ((getRangeL() * ((double) getRangeH())) * getRangeS()) / ((double) this.mLength);
        }

        public boolean isSameGroup(int i11, double d11, double d12, double d13) {
            double d14 = i11;
            if (Math.max(this.mMaxL, d11) - Math.min(this.mMinL, d11) > d14) {
                return false;
            }
            double lABSaturation = ColorConverter.getLABSaturation(d12, d13);
            if (Math.max(this.mMaxS, lABSaturation) - Math.min(this.mMinS, lABSaturation) > d14 / 100.0d) {
                return false;
            }
            double d15 = 2.0d - ((this.mSumS + lABSaturation) / ((double) (this.mLength + 1)));
            double dAcuteAngle = this.mFirstH < 0.0f ? 0.0d : ColorConverter.acuteAngle(ColorConverter.fastAngleDeg(d12, d13), this.mFirstH);
            return (this.mFirstH >= 0.0f ? Math.max((double) this.mMaxShiftedH, dAcuteAngle) - Math.min((double) this.mMinShiftedH, dAcuteAngle) : 0.0d) <= (d14 * 3.6d) * d15;
        }

        public int length() {
            return this.mLength;
        }

        public String toString() {
            double avgL = getAvgL();
            double avgA = getAvgA();
            double avgB = getAvgB();
            Locale locale = Locale.US;
            String hexString = Integer.toHexString(ColorConverter.getRGBFromLAB(avgL, avgA, avgB));
            int i11 = this.mLength;
            int i12 = this.mStart;
            int i13 = this.mEnd;
            double weight = getWeight();
            double avgS = getAvgS();
            float rangeH = getRangeH();
            double rangeS = getRangeS();
            double rangeL = getRangeL();
            double rangeA = getRangeA();
            double rangeB = getRangeB();
            StringBuilder sbM171w = AbstractC0073a.m171w("EdgeColorGroup{, rgb=#", i11, hexString, ", length=", ", start=");
            AbstractC6317a.m14178v(sbM171w, i12, ", end=", i13, ", weight=");
            sbM171w.append(weight);
            sbM171w.append(", avgL=");
            sbM171w.append(avgL);
            sbM171w.append(", avgA=");
            sbM171w.append(avgA);
            sbM171w.append(", avgB=");
            sbM171w.append(avgB);
            sbM171w.append(", avgS=");
            sbM171w.append(avgS);
            sbM171w.append(", rangeH=");
            sbM171w.append(rangeH);
            sbM171w.append(", rangeS=");
            sbM171w.append(rangeS);
            sbM171w.append(", rangeL=");
            sbM171w.append(rangeL);
            sbM171w.append(", rangeA=");
            sbM171w.append(rangeA);
            sbM171w.append(", rangeB=");
            sbM171w.append(rangeB);
            sbM171w.append(ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
            return sbM171w.toString();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ExpandDirection {
    }

    public static class ExpandDrawInfo {
        private ExpandEdgeColorInfo mCachedEdgeColorInfo;
        private final RectF mCachedImageBoundsRectF;
        private int mCachedOutpaintingAreaColor;
        private final RectF mCachedOutpaintingRectF;
        private int mCachedOverlapAreaColor;
        private final DitheringShaderFactory mDitheringShaderFactory = new DitheringShaderFactory();
        private boolean mIsValid;
        private int[] mOutpaintingColors;
        private float[] mOutpaintingPositions;
        private int[] mOverlapColors;
        private float[] mOverlapPositions;
        private final Paint mPaint;
        private int[] mReversedOverlapColors;
        private float[] mReversedOverlapPositions;
        private Shader mShader;

        public ExpandDrawInfo() {
            Paint paint = new Paint(7);
            this.mPaint = paint;
            this.mIsValid = false;
            this.mCachedOutpaintingRectF = new RectF();
            this.mCachedImageBoundsRectF = new RectF();
            this.mCachedOutpaintingAreaColor = 0;
            this.mCachedOverlapAreaColor = 0;
            paint.setBlendMode(BlendMode.SRC_OVER);
        }

        private void cacheParameters(ExpandEdgeColorInfo expandEdgeColorInfo, RectF rectF, RectF rectF2) {
            this.mCachedOutpaintingRectF.set(rectF);
            this.mCachedImageBoundsRectF.set(rectF2);
            this.mCachedEdgeColorInfo = expandEdgeColorInfo;
        }

        private static Shader composeConvergentOutpaintingShader(int i11, int[] iArr, float[] fArr, int[] iArr2, float[] fArr2, RectF rectF, RectF rectF2, Shader shader) {
            LinearGradient linearGradient;
            LinearGradient linearGradient2;
            LinearGradient linearGradientCreateBaseGradientShader = createBaseGradientShader(i11, iArr2, fArr2, rectF2);
            if (ExpandableDrawable.WIDE_GAMUT_SUPPORTED) {
                ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
                int length = iArr.length;
                long[] jArr = new long[length];
                for (int i12 = 0; i12 < length; i12++) {
                    jArr[i12] = Color.convert(iArr[i12], colorSpace);
                }
                if (i11 == 0) {
                    linearGradient2 = new LinearGradient(0.0f, rectF2.top, 0.0f, rectF.top, jArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 1) {
                    linearGradient2 = new LinearGradient(0.0f, rectF2.bottom, 0.0f, rectF.bottom, jArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 2) {
                    linearGradient2 = new LinearGradient(rectF2.left, 0.0f, rectF.left, 0.0f, jArr, fArr, Shader.TileMode.CLAMP);
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected direction: "));
                    }
                    linearGradient2 = new LinearGradient(rectF2.right, 0.0f, rectF.right, 0.0f, jArr, fArr, Shader.TileMode.CLAMP);
                }
            } else {
                if (i11 == 0) {
                    linearGradient = new LinearGradient(0.0f, rectF2.top, 0.0f, rectF.top, iArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 1) {
                    linearGradient = new LinearGradient(0.0f, rectF2.bottom, 0.0f, rectF.bottom, iArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 2) {
                    linearGradient = new LinearGradient(rectF2.left, 0.0f, rectF.left, 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected direction: "));
                    }
                    linearGradient = new LinearGradient(rectF2.right, 0.0f, rectF.right, 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
                }
                linearGradient2 = linearGradient;
            }
            return new ComposeShader(shader, new ComposeShader(linearGradientCreateBaseGradientShader, linearGradient2, PorterDuff.Mode.DST_IN), PorterDuff.Mode.SRC_ATOP);
        }

        private static Shader composeOutpaintingShader(int i11, int[] iArr, float[] fArr, RectF rectF, RectF rectF2, Shader shader) {
            LinearGradient linearGradient;
            LinearGradient linearGradient2;
            if (ExpandableDrawable.WIDE_GAMUT_SUPPORTED) {
                ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
                int length = iArr.length;
                long[] jArr = new long[length];
                for (int i12 = 0; i12 < length; i12++) {
                    jArr[i12] = Color.convert(iArr[i12], colorSpace);
                }
                if (i11 == 0) {
                    linearGradient2 = new LinearGradient(0.0f, rectF2.top, 0.0f, rectF.top, jArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 1) {
                    linearGradient2 = new LinearGradient(0.0f, rectF2.bottom, 0.0f, rectF.bottom, jArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 2) {
                    linearGradient2 = new LinearGradient(rectF2.left, 0.0f, rectF.left, 0.0f, jArr, fArr, Shader.TileMode.CLAMP);
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected direction: "));
                    }
                    linearGradient2 = new LinearGradient(rectF2.right, 0.0f, rectF.right, 0.0f, jArr, fArr, Shader.TileMode.CLAMP);
                }
            } else {
                if (i11 == 0) {
                    linearGradient = new LinearGradient(0.0f, rectF2.top, 0.0f, rectF.top, iArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 1) {
                    linearGradient = new LinearGradient(0.0f, rectF2.bottom, 0.0f, rectF.bottom, iArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 2) {
                    linearGradient = new LinearGradient(rectF2.left, 0.0f, rectF.left, 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected direction: "));
                    }
                    linearGradient = new LinearGradient(rectF2.right, 0.0f, rectF.right, 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
                }
                linearGradient2 = linearGradient;
            }
            return new ComposeShader(shader, linearGradient2, PorterDuff.Mode.SRC_ATOP);
        }

        private static Shader composeOverlapShader(int i11, int[] iArr, float[] fArr, RectF rectF, Shader shader) {
            LinearGradient linearGradient;
            LinearGradient linearGradient2;
            if (ExpandableDrawable.WIDE_GAMUT_SUPPORTED) {
                ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
                int length = iArr.length;
                long[] jArr = new long[length];
                for (int i12 = 0; i12 < length; i12++) {
                    jArr[i12] = Color.convert(iArr[i12], colorSpace);
                }
                if (i11 == 0) {
                    linearGradient2 = new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, jArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 1) {
                    linearGradient2 = new LinearGradient(0.0f, rectF.bottom, 0.0f, rectF.top, jArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 2) {
                    linearGradient2 = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, jArr, fArr, Shader.TileMode.CLAMP);
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected value: "));
                    }
                    linearGradient2 = new LinearGradient(rectF.right, 0.0f, rectF.left, 0.0f, jArr, fArr, Shader.TileMode.CLAMP);
                }
            } else {
                if (i11 == 0) {
                    linearGradient = new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, iArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 1) {
                    linearGradient = new LinearGradient(0.0f, rectF.bottom, 0.0f, rectF.top, iArr, fArr, Shader.TileMode.CLAMP);
                } else if (i11 == 2) {
                    linearGradient = new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected value: "));
                    }
                    linearGradient = new LinearGradient(rectF.right, 0.0f, rectF.left, 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
                }
                linearGradient2 = linearGradient;
            }
            return new ComposeShader(shader, linearGradient2, PorterDuff.Mode.DST_IN);
        }

        private static LinearGradient createBaseGradientShader(int i11, int[] iArr, float[] fArr, RectF rectF) {
            if (!ExpandableDrawable.WIDE_GAMUT_SUPPORTED) {
                if (i11 == 0 || i11 == 1) {
                    return new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, iArr, fArr, Shader.TileMode.CLAMP);
                }
                if (i11 == 2 || i11 == 3) {
                    return new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, iArr, fArr, Shader.TileMode.CLAMP);
                }
                throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected direction: "));
            }
            int length = iArr.length;
            ColorSpace colorSpace = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
            long[] jArr = new long[length];
            for (int i12 = 0; i12 < length; i12++) {
                jArr[i12] = Color.convert(iArr[i12], colorSpace);
            }
            if (i11 == 0 || i11 == 1) {
                return new LinearGradient(rectF.left, 0.0f, rectF.right, 0.0f, jArr, fArr, Shader.TileMode.CLAMP);
            }
            if (i11 == 2 || i11 == 3) {
                return new LinearGradient(0.0f, rectF.top, 0.0f, rectF.bottom, jArr, fArr, Shader.TileMode.CLAMP);
            }
            throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected direction: "));
        }

        private void createShaders(int i11, ExpandEdgeColorInfo expandEdgeColorInfo, ExpandTuneData expandTuneData, RectF rectF, RectF rectF2, RectF rectF3, BitmapShader bitmapShader, int i12, int i13) {
            LinearGradient linearGradientCreateBaseGradientShader = createBaseGradientShader(i11, expandEdgeColorInfo.getEdgeColors(), expandEdgeColorInfo.getEdgeColorPositions(), rectF3);
            updateOutpaintingColorPositions(i11, expandEdgeColorInfo, expandTuneData, rectF);
            updateOverlapColorPositions(expandEdgeColorInfo, expandTuneData);
            Shader shaderComposeOutpaintingShader = (ExpandableDrawable.isVertical(i11) || expandEdgeColorInfo.isSolidColor()) ? composeOutpaintingShader(i11, this.mOutpaintingColors, this.mOutpaintingPositions, rectF, rectF3, linearGradientCreateBaseGradientShader) : composeConvergentOutpaintingShader(i11, this.mOutpaintingColors, this.mOutpaintingPositions, expandEdgeColorInfo.getRawConvergentColors(), expandEdgeColorInfo.getRawConvergentColorPositions(), rectF, rectF3, linearGradientCreateBaseGradientShader);
            if (expandEdgeColorInfo.isSolidColor() || bitmapShader == null) {
                this.mShader = composeOverlapShader(i11, this.mOverlapColors, this.mOverlapPositions, rectF2, shaderComposeOutpaintingShader);
                return;
            }
            float fMin = Math.min(expandTuneData.getBlurRadius() * 2.0f, Math.max(i12, i13) * 0.02f);
            RectF rectF4 = new RectF(rectF2);
            if (i11 == 0) {
                rectF4.bottom = (rectF4.height() * 0.5f) + rectF4.top;
                rectF4.top -= Math.max(fMin, rectF2.height() * 0.05f);
            } else if (i11 == 1) {
                rectF4.top = rectF4.bottom - (rectF4.height() * 0.5f);
                rectF4.bottom = Math.max(fMin, rectF2.height() * 0.05f) + rectF4.bottom;
            } else if (i11 == 2) {
                rectF4.right = (rectF4.width() * 0.5f) + rectF4.right;
                rectF4.left -= Math.max(fMin, rectF2.width() * 0.05f);
            } else if (i11 == 3) {
                rectF4.left -= rectF4.width() * 0.5f;
                rectF4.right = Math.max(fMin, rectF2.width() * 0.05f) + rectF4.right;
            }
            this.mShader = composeOverlapShader(i11, this.mReversedOverlapColors, this.mReversedOverlapPositions, rectF2, new ComposeShader(bitmapShader, composeOverlapShader(i11, this.mOverlapColors, this.mOverlapPositions, rectF4, shaderComposeOutpaintingShader), PorterDuff.Mode.SRC_ATOP));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Paint getPaint() {
            return this.mPaint;
        }

        private Shader getShader() {
            return this.mShader;
        }

        private boolean hasNoChanges(ExpandEdgeColorInfo expandEdgeColorInfo, RectF rectF, RectF rectF2) {
            return expandEdgeColorInfo.equals(this.mCachedEdgeColorInfo) && this.mCachedOutpaintingRectF.equals(rectF) && this.mCachedImageBoundsRectF.equals(rectF2);
        }

        private void updateOutpaintingColorPositions(int i11, ExpandEdgeColorInfo expandEdgeColorInfo, ExpandTuneData expandTuneData, RectF rectF) {
            int iMax = Math.max(2, (int) (ExpandableDrawable.isVertical(i11) ? rectF.height() : rectF.width()));
            int areaColor = expandEdgeColorInfo.getAreaColor();
            float[] fArr = this.mOutpaintingPositions;
            int[] iArr = this.mOutpaintingColors;
            boolean z9 = (fArr == null || iArr == null || iMax != fArr.length) ? false : true;
            if (z9 && !expandTuneData.mNeedInvalidate && areaColor == this.mCachedOutpaintingAreaColor) {
                return;
            }
            this.mCachedOutpaintingAreaColor = areaColor;
            if (!z9) {
                iArr = new int[iMax];
                this.mOutpaintingColors = iArr;
                fArr = new float[iMax];
                this.mOutpaintingPositions = fArr;
            }
            PathInterpolator outpaintingPathInterpolator = expandTuneData.getOutpaintingPathInterpolator();
            for (int i12 = 0; i12 < iMax; i12++) {
                float f11 = i12 / (iMax - 1);
                iArr[i12] = ExpandableDrawable.getTransparentColor(areaColor, (int) (outpaintingPathInterpolator.getInterpolation(f11) * 255.0f));
                fArr[i12] = f11;
            }
        }

        private void updateOverlapColorPositions(ExpandEdgeColorInfo expandEdgeColorInfo, ExpandTuneData expandTuneData) {
            int areaColor = expandEdgeColorInfo.getAreaColor();
            float[] fArr = this.mOverlapPositions;
            float[] fArr2 = this.mReversedOverlapPositions;
            int[] iArr = this.mOverlapColors;
            int[] iArr2 = this.mReversedOverlapColors;
            boolean z9 = (fArr == null || fArr2 == null || iArr == null || iArr2 == null || 10 != fArr.length) ? false : true;
            if (z9 && !expandTuneData.mNeedInvalidate && areaColor == this.mCachedOverlapAreaColor) {
                return;
            }
            this.mCachedOverlapAreaColor = areaColor;
            if (!z9) {
                iArr = new int[10];
                this.mOverlapColors = iArr;
                iArr2 = new int[10];
                this.mReversedOverlapColors = iArr2;
                fArr = new float[10];
                this.mOverlapPositions = fArr;
                fArr2 = new float[10];
                this.mReversedOverlapPositions = fArr2;
            }
            PathInterpolator overlapPathInterpolator = expandTuneData.getOverlapPathInterpolator();
            for (int i11 = 0; i11 < 10; i11++) {
                float f11 = i11 / 9.0f;
                fArr[i11] = f11;
                fArr2[i11] = (0.7f * f11) + 0.3f;
                int interpolation = (int) (overlapPathInterpolator.getInterpolation(1.0f - f11) * 255.0f);
                iArr[i11] = ExpandableDrawable.getTransparentColor(areaColor, interpolation);
                iArr2[i11] = ExpandableDrawable.getTransparentColor(areaColor, interpolation);
            }
        }

        public void invalidate() {
            this.mIsValid = false;
            this.mShader = null;
            this.mCachedOutpaintingAreaColor = 0;
            this.mCachedOverlapAreaColor = 0;
        }

        public boolean isValid() {
            return this.mIsValid;
        }

        public void updateShaders(Canvas canvas, int i11, ExpandEdgeColorInfo expandEdgeColorInfo, ExpandTuneData expandTuneData, RectF rectF, RectF rectF2, RectF rectF3, boolean z9, BitmapShader bitmapShader, int i12, int i13) {
            if (z9 || !this.mIsValid || !hasNoChanges(expandEdgeColorInfo, rectF, rectF3) || expandTuneData.mNeedInvalidate) {
                cacheParameters(expandEdgeColorInfo, rectF, rectF3);
                createShaders(i11, expandEdgeColorInfo, expandTuneData, rectF, rectF2, rectF3, bitmapShader, i12, i13);
                this.mDitheringShaderFactory.applyDithering(canvas, this.mPaint, this.mShader, i11, 3);
                expandTuneData.mNeedInvalidate = false;
                this.mIsValid = true;
            }
        }
    }

    public static class ExpandableConstantState extends Drawable.ConstantState {
        private static final String TAG = "ExpandableConstantState";
        private boolean mAnalysisStale;
        private Bitmap mBlurredBitmap;
        int mChangingConfigurations;
        private boolean mDebugDrawAreaAnalysis;
        private boolean mDebugDrawBlendRect;
        private boolean mDebugDrawGradientAnalysis;
        private boolean mDebugDrawImageBounds;
        private boolean mDebugDrawOverlapDepthMax;
        private boolean mDebugDrawOverlapRect;
        private final ExpandAnalysisData mExpandAnalysisData;
        private final ExpandTuneData[] mExpandTuneData;
        private boolean mHasAnyDebugFlags;
        Drawable mOriginalDrawable;

        public /* synthetic */ ExpandableConstantState(Drawable drawable, ExpandAnalysisData expandAnalysisData, int i11) {
            this(drawable, expandAnalysisData);
        }

        private ExpandEdgeColorInfo[] getAllExpandEdgeColorInfos() {
            return this.mExpandAnalysisData.getAllEdgeColorInfos();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ExpandAnalysisData getExpandAnalysisData() {
            return this.mExpandAnalysisData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ExpandEdgeColorInfo getExpandEdgeColorInfo(int i11) {
            return this.mExpandAnalysisData.edgeColorInfo[i11];
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ExpandTuneData getExpandTuneData(int i11) {
            return this.mExpandTuneData[i11];
        }

        private void updateDebugFlags() {
            this.mHasAnyDebugFlags = this.mDebugDrawGradientAnalysis || this.mDebugDrawAreaAnalysis || this.mDebugDrawOverlapRect || this.mDebugDrawBlendRect || this.mDebugDrawImageBounds || this.mDebugDrawOverlapDepthMax;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            Drawable drawable = this.mOriginalDrawable;
            return drawable != null && drawable.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.mChangingConfigurations;
        }

        public String getEdgeAnalysisData() {
            return this.mExpandAnalysisData.getString();
        }

        public int getExtractedBitmapHeight() {
            return this.mExpandAnalysisData.getExtractedBitmapHeight();
        }

        public int getExtractedBitmapWidth() {
            return this.mExpandAnalysisData.getExtractedBitmapWidth();
        }

        public Drawable getOriginalDrawable() {
            return this.mOriginalDrawable;
        }

        public boolean isDebugDrawAreaAnalysis() {
            return this.mDebugDrawAreaAnalysis;
        }

        public boolean isDebugDrawBlendRect() {
            return this.mDebugDrawBlendRect;
        }

        public boolean isDebugDrawGradientAnalysis() {
            return this.mDebugDrawGradientAnalysis;
        }

        public boolean isDebugDrawImageBounds() {
            return this.mDebugDrawImageBounds;
        }

        public boolean isDebugDrawOverlapDepthMax() {
            return this.mDebugDrawOverlapDepthMax;
        }

        public boolean isDebugDrawOverlapRect() {
            return this.mDebugDrawOverlapRect;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            ExpandableConstantState expandableConstantState;
            synchronized (this) {
                expandableConstantState = new ExpandableConstantState(this);
            }
            ExpandableDrawable expandableDrawable = new ExpandableDrawable(expandableConstantState, 0);
            expandableDrawable.mMutated = true;
            return expandableDrawable;
        }

        public void setDebugDrawAreaAnalysis(boolean z9) {
            this.mDebugDrawAreaAnalysis = z9;
            updateDebugFlags();
        }

        public void setDebugDrawBlendRect(boolean z9) {
            this.mDebugDrawBlendRect = z9;
            updateDebugFlags();
        }

        public void setDebugDrawGradientAnalysis(boolean z9) {
            this.mDebugDrawGradientAnalysis = z9;
            updateDebugFlags();
        }

        public void setDebugDrawImageBounds(boolean z9) {
            this.mDebugDrawImageBounds = z9;
            updateDebugFlags();
        }

        public void setDebugDrawOverlapDepthMax(boolean z9) {
            this.mDebugDrawOverlapDepthMax = z9;
            updateDebugFlags();
        }

        public void setDebugDrawOverlapRect(boolean z9) {
            this.mDebugDrawOverlapRect = z9;
            updateDebugFlags();
        }

        public void setExtractedBitmapSize(int i11, int i12) {
            this.mExpandAnalysisData.setExtractedBitmapSize(i11, i12);
        }

        public void setOriginalDrawable(Drawable drawable) {
            if (drawable != this.mOriginalDrawable) {
                this.mAnalysisStale = true;
                this.mBlurredBitmap = null;
            }
            this.mOriginalDrawable = drawable;
            if (drawable != null) {
                this.mChangingConfigurations = drawable.getChangingConfigurations();
            }
        }

        public ExpandableConstantState(Drawable drawable) {
            this.mExpandTuneData = new ExpandTuneData[4];
            this.mAnalysisStale = false;
            this.mDebugDrawGradientAnalysis = false;
            this.mDebugDrawAreaAnalysis = false;
            this.mDebugDrawOverlapRect = false;
            this.mDebugDrawBlendRect = false;
            this.mDebugDrawImageBounds = false;
            this.mDebugDrawOverlapDepthMax = false;
            this.mHasAnyDebugFlags = false;
            this.mChangingConfigurations = 0;
            this.mOriginalDrawable = drawable;
            for (int i11 = 0; i11 < 4; i11++) {
                this.mExpandTuneData[i11] = new ExpandTuneData(i11);
            }
            this.mExpandAnalysisData = new ExpandAnalysisData();
            if (drawable != null) {
                this.mChangingConfigurations = drawable.getChangingConfigurations();
            }
        }

        public ExpandableConstantState(Drawable drawable, String str) {
            this(drawable, ExpandAnalysisData.parse(str));
        }

        private ExpandableConstantState(Drawable drawable, ExpandAnalysisData expandAnalysisData) {
            this.mExpandTuneData = new ExpandTuneData[4];
            this.mAnalysisStale = false;
            this.mDebugDrawGradientAnalysis = false;
            this.mDebugDrawAreaAnalysis = false;
            this.mDebugDrawOverlapRect = false;
            this.mDebugDrawBlendRect = false;
            this.mDebugDrawImageBounds = false;
            this.mDebugDrawOverlapDepthMax = false;
            this.mHasAnyDebugFlags = false;
            this.mChangingConfigurations = 0;
            this.mOriginalDrawable = drawable;
            for (int i11 = 0; i11 < 4; i11++) {
                this.mExpandTuneData[i11] = new ExpandTuneData(i11);
            }
            this.mExpandAnalysisData = expandAnalysisData != null ? new ExpandAnalysisData(expandAnalysisData) : new ExpandAnalysisData();
            this.mChangingConfigurations = drawable.getChangingConfigurations();
        }

        public ExpandableConstantState(ExpandableConstantState expandableConstantState) {
            this.mExpandTuneData = new ExpandTuneData[4];
            int i11 = 0;
            this.mAnalysisStale = false;
            this.mDebugDrawGradientAnalysis = false;
            this.mDebugDrawAreaAnalysis = false;
            this.mDebugDrawOverlapRect = false;
            this.mDebugDrawBlendRect = false;
            this.mDebugDrawImageBounds = false;
            this.mDebugDrawOverlapDepthMax = false;
            this.mHasAnyDebugFlags = false;
            this.mChangingConfigurations = 0;
            if (expandableConstantState != null) {
                Drawable drawable = expandableConstantState.mOriginalDrawable;
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    Drawable drawableNewDrawable = constantState != null ? constantState.newDrawable() : expandableConstantState.mOriginalDrawable;
                    this.mOriginalDrawable = drawableNewDrawable;
                    drawableNewDrawable.mutate();
                } else {
                    this.mOriginalDrawable = null;
                }
                while (i11 < 4) {
                    this.mExpandTuneData[i11] = new ExpandTuneData(expandableConstantState.mExpandTuneData[i11]);
                    i11++;
                }
                this.mExpandAnalysisData = new ExpandAnalysisData(expandableConstantState.mExpandAnalysisData);
                this.mAnalysisStale = expandableConstantState.mAnalysisStale;
                this.mBlurredBitmap = expandableConstantState.mBlurredBitmap;
                this.mHasAnyDebugFlags = expandableConstantState.mHasAnyDebugFlags;
                this.mDebugDrawGradientAnalysis = expandableConstantState.mDebugDrawGradientAnalysis;
                this.mDebugDrawAreaAnalysis = expandableConstantState.mDebugDrawAreaAnalysis;
                this.mDebugDrawOverlapRect = expandableConstantState.mDebugDrawOverlapRect;
                this.mDebugDrawBlendRect = expandableConstantState.mDebugDrawBlendRect;
                this.mDebugDrawImageBounds = expandableConstantState.mDebugDrawImageBounds;
                this.mDebugDrawOverlapDepthMax = expandableConstantState.mDebugDrawOverlapDepthMax;
                this.mChangingConfigurations = expandableConstantState.mChangingConfigurations;
                return;
            }
            this.mOriginalDrawable = null;
            while (i11 < 4) {
                this.mExpandTuneData[i11] = new ExpandTuneData(i11);
                i11++;
            }
            this.mExpandAnalysisData = new ExpandAnalysisData();
        }
    }

    public /* synthetic */ ExpandableDrawable(ExpandableConstantState expandableConstantState, int i11) {
        this(expandableConstantState);
    }

    private void analyzeDirectionColors(int i11, int i12, int i13, int i14, int i15, AverageColorExtractor averageColorExtractor, AverageColorExtractor averageColorExtractor2) {
        ExpandEdgeColorInfo expandEdgeColorInfo = this.mState.getExpandEdgeColorInfo(i11);
        if (expandEdgeColorInfo == null) {
            return;
        }
        ExpandTuneData expandTuneData = this.mState.getExpandTuneData(i11);
        float sampleLGap = expandTuneData.getSampleLGap();
        try {
            ExpandEdgeColorInfo expandEdgeColorInfoCalcExpandEdgeColorInfo = calcExpandEdgeColorInfo(i11, sampleLGap, expandTuneData.getGradientSampleCount(), Math.max(1, Math.round(Math.min(i14, i15) * expandTuneData.getGradientAnalysisRatio())), Math.max(1, Math.round(Math.min(i12, i13) * expandTuneData.getEdgeAnalysisRatio())), averageColorExtractor, averageColorExtractor2);
            if (expandEdgeColorInfoCalcExpandEdgeColorInfo.isValid()) {
                expandEdgeColorInfoCalcExpandEdgeColorInfo.updateConvergentColors((float) Math.max(Math.sqrt(sampleLGap), 4.0d));
                expandEdgeColorInfo.copyFrom(expandEdgeColorInfoCalcExpandEdgeColorInfo);
            }
        } catch (Exception e2) {
            Log.e(this.TAG, "Failed to analyze colors for direction " + getDirectionName(i11), e2);
            expandEdgeColorInfo.updateColorData(-7829368, getTestColors(i11), null);
        }
    }

    private static Rect applyAnalysisBounds(Drawable drawable) {
        if (!drawable.getBounds().isEmpty()) {
            return null;
        }
        Rect rectCopyBounds = drawable.copyBounds();
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        return rectCopyBounds;
    }

    private double[] applyAntiMoireCorrection(double[] dArr, double[] dArr2, double d11, float f11) {
        double[] dArr3 = new double[3];
        double d12 = ((double) (f11 * f11)) * 2.25d;
        if (d11 <= d12) {
            dArr3[0] = dArr2[0];
            dArr3[1] = dArr2[1];
            dArr3[2] = dArr2[2];
            return dArr3;
        }
        double d13 = 1.0d - (d12 / d11);
        double d14 = dArr2[0];
        double d15 = ((dArr[0] - d14) * d13 * 0.7d) + d14;
        dArr3[0] = d15;
        double d16 = dArr2[1];
        dArr3[1] = ((dArr[1] - d16) * d13 * 0.5d) + d16;
        double d17 = dArr2[2];
        dArr3[2] = ((dArr[2] - d17) * d13 * 0.5d) + d17;
        dArr3[0] = Math.max(0.0d, Math.min(100.0d, d15));
        dArr3[1] = Math.max(-128.0d, Math.min(127.0d, dArr3[1]));
        dArr3[2] = Math.max(-128.0d, Math.min(127.0d, dArr3[2]));
        return dArr3;
    }

    private Bitmap applyHardwareBlur(Bitmap bitmap, float f11) throws Throwable {
        HardwareBuffer hardwareBuffer;
        Image imageAcquireNextImage;
        HardwareRenderer hardwareRenderer;
        RenderNode renderNode;
        ImageReader imageReaderNewInstance;
        String str;
        ExpandableDrawable expandableDrawable = this;
        Bitmap bitmap2 = null;
        if (!RENDER_NODE_BLUR_SUPPORTED) {
            Log.e(expandableDrawable.TAG, "applyHardwareBlur: unsupported");
            return null;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            float fMin = Math.min(Math.max(f11, 0.1f), 25.0f);
            imageReaderNewInstance = ImageReader.newInstance(bitmap.getWidth(), bitmap.getHeight(), 1, 1, 768L);
            try {
                RenderNode renderNode2 = new RenderNode("ExpandableDrawableBlurEffect");
                try {
                    hardwareRenderer = new HardwareRenderer();
                    try {
                        hardwareRenderer.setSurface(imageReaderNewInstance.getSurface());
                        hardwareRenderer.setContentRoot(renderNode2);
                        renderNode2.setPosition(0, 0, imageReaderNewInstance.getWidth(), imageReaderNewInstance.getHeight());
                        renderNode2.setRenderEffect(RenderEffect.createBlurEffect(fMin, fMin, Shader.TileMode.CLAMP));
                        renderNode2.beginRecording().drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                        renderNode2.endRecording();
                        hardwareRenderer.createRenderRequest().setWaitForPresent(true).syncAndDraw();
                        imageAcquireNextImage = imageReaderNewInstance.acquireNextImage();
                        Objects.requireNonNull(imageAcquireNextImage, "No Image");
                        str = "HardwareRenderer blur failed: ";
                        try {
                            hardwareBuffer = imageAcquireNextImage.getHardwareBuffer();
                            Objects.requireNonNull(hardwareBuffer, "No HardwareBuffer");
                            try {
                                try {
                                    Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, null);
                                    Objects.requireNonNull(bitmapWrapHardwareBuffer, "Create Bitmap Failed");
                                    long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                                    try {
                                        Log.i(expandableDrawable.TAG, "applyHardwareBlur: size: " + bitmap.getWidth() + "x" + bitmap.getHeight() + " radius: " + fMin + " took" + jElapsedRealtimeNanos2 + "ns ");
                                        Bitmap bitmapCopy = bitmapWrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false);
                                        expandableDrawable.cleanupHardwareRenderResources(hardwareBuffer, imageAcquireNextImage, hardwareRenderer, renderNode2, imageReaderNewInstance);
                                        return bitmapCopy;
                                    } catch (Exception e2) {
                                        e = e2;
                                        renderNode = renderNode2;
                                        try {
                                            Log.e(expandableDrawable.TAG, str + e.getMessage(), e);
                                            expandableDrawable.cleanupHardwareRenderResources(hardwareBuffer, imageAcquireNextImage, hardwareRenderer, renderNode, imageReaderNewInstance);
                                            return bitmap2;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            expandableDrawable = this;
                                            expandableDrawable.cleanupHardwareRenderResources(hardwareBuffer, imageAcquireNextImage, hardwareRenderer, renderNode, imageReaderNewInstance);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    renderNode = renderNode2;
                                    expandableDrawable.cleanupHardwareRenderResources(hardwareBuffer, imageAcquireNextImage, hardwareRenderer, renderNode, imageReaderNewInstance);
                                    throw th;
                                }
                            } catch (Exception e11) {
                                e = e11;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            bitmap2 = null;
                            renderNode = renderNode2;
                            hardwareBuffer = null;
                        } catch (Throwable th4) {
                            th = th4;
                            renderNode = renderNode2;
                            hardwareBuffer = null;
                        }
                    } catch (Exception e13) {
                        e = e13;
                        str = "HardwareRenderer blur failed: ";
                        bitmap2 = null;
                        renderNode = renderNode2;
                        hardwareBuffer = null;
                        imageAcquireNextImage = null;
                    } catch (Throwable th5) {
                        th = th5;
                        renderNode = renderNode2;
                        hardwareBuffer = null;
                        imageAcquireNextImage = null;
                    }
                } catch (Exception e14) {
                    e = e14;
                    str = "HardwareRenderer blur failed: ";
                    bitmap2 = null;
                    renderNode = renderNode2;
                    hardwareBuffer = null;
                    imageAcquireNextImage = null;
                    hardwareRenderer = null;
                } catch (Throwable th6) {
                    th = th6;
                    renderNode = renderNode2;
                    hardwareBuffer = null;
                    imageAcquireNextImage = null;
                    hardwareRenderer = null;
                }
            } catch (Exception e15) {
                e = e15;
                str = "HardwareRenderer blur failed: ";
                bitmap2 = null;
                hardwareBuffer = null;
                imageAcquireNextImage = null;
                hardwareRenderer = null;
                renderNode = null;
            } catch (Throwable th7) {
                th = th7;
                hardwareBuffer = null;
                imageAcquireNextImage = null;
                hardwareRenderer = null;
                renderNode = null;
            }
        } catch (Exception e16) {
            e = e16;
            str = "HardwareRenderer blur failed: ";
            bitmap2 = null;
            hardwareBuffer = null;
            imageAcquireNextImage = null;
            hardwareRenderer = null;
            renderNode = null;
            imageReaderNewInstance = null;
        } catch (Throwable th8) {
            th = th8;
            hardwareBuffer = null;
            imageAcquireNextImage = null;
            hardwareRenderer = null;
            renderNode = null;
            imageReaderNewInstance = null;
        }
    }

    private ExpandEdgeColorInfo calcExpandEdgeColorInfo(int i11, float f11, int i12, int i13, int i14, AverageColorExtractor averageColorExtractor, AverageColorExtractor averageColorExtractor2) {
        int i15;
        int edgeColor;
        Rect rect;
        int i16;
        int i17;
        ExpandEdgeColorInfo expandEdgeColorInfo = new ExpandEdgeColorInfo();
        boolean zIsVertical = isVertical(i11);
        if (averageColorExtractor == null || averageColorExtractor2 == null) {
            expandEdgeColorInfo.updateColorData(-7829368, new int[]{-7829368, -7829368, -7829368}, new float[]{0.0f, 0.5f, 1.0f});
            return expandEdgeColorInfo;
        }
        Rect rect2 = new Rect();
        Rect rect3 = new Rect();
        Rect rect4 = new Rect();
        int originalWidth = averageColorExtractor2.getOriginalWidth() - 1;
        int originalHeight = averageColorExtractor2.getOriginalHeight() - 1;
        int originalWidth2 = averageColorExtractor.getOriginalWidth();
        int i18 = originalWidth2 - 1;
        int originalHeight2 = averageColorExtractor.getOriginalHeight();
        int i19 = originalHeight2 - 1;
        if (i11 == 0) {
            i15 = 1;
            rect2.set(0, 0, i18, 1);
            rect3.set(0, 0, originalWidth, i13);
            rect4.set(0, 0, i18, i14);
        } else if (i11 == 1) {
            i15 = 1;
            rect2.set(0, originalHeight2 - 2, i18, i19);
            rect3.set(0, originalHeight - i13, originalWidth, originalHeight);
            rect4.set(0, i19 - i14, i18, i19);
        } else if (i11 != 2) {
            if (i11 == 3) {
                rect2.set(originalWidth2 - 2, 0, i18, i19);
                rect3.set(originalWidth - i13, 0, originalWidth, originalHeight);
                rect4.set(i18 - i14, 0, i18, i19);
            }
            i15 = 1;
        } else {
            i15 = 1;
            rect2.set(0, 0, 1, i19);
            rect3.set(0, 0, i13, originalHeight);
            rect4.set(0, 0, i14, i19);
        }
        int averageColor = averageColorExtractor.getAverageColor(rect2);
        ExpandableDrawable expandableDrawable = this;
        if (expandableDrawable.isSolidEdgeColor(zIsVertical, rect2, averageColor, 100, averageColorExtractor)) {
            float[] fArr = new float[i15];
            fArr[0] = 0.0f;
            expandEdgeColorInfo.updateColorData(averageColor, new int[]{averageColor}, fArr);
            Log.i(expandableDrawable.TAG, "calcExpandEdgeColorInfo: direction=" + getDirectionName(i11) + ", solidedgeColor=" + Integer.toHexString(averageColor));
            return expandEdgeColorInfo;
        }
        int averageColor2 = averageColorExtractor.getAverageColor(rect4);
        boolean z9 = zIsVertical;
        int i21 = i11;
        AverageColorExtractor averageColorExtractor3 = averageColorExtractor;
        int i22 = 5;
        int i23 = 100;
        Rect rect5 = rect4;
        while (true) {
            edgeColor = expandableDrawable.getEdgeColor(i21, z9, rect5, i23, i22, averageColorExtractor3);
            boolean z11 = z9;
            rect = rect5;
            i16 = i22 + 2;
            i17 = i23 + 10;
            if (i16 >= 12 || averageColor2 != edgeColor) {
                break;
            }
            expandableDrawable = this;
            averageColorExtractor3 = averageColorExtractor;
            z9 = z11;
            rect5 = rect;
            i22 = i16;
            i23 = i17;
            i21 = i11;
        }
        ExpandEdgeColorInfo multipleEdgeColors = getMultipleEdgeColors(i11, edgeColor, i12, f11, rect3, averageColorExtractor2);
        Log.i(this.TAG, "calcExpandEdgeColorInfo: direction=" + getDirectionName(i11) + ", edgeColor=" + Integer.toHexString(edgeColor) + " from: " + rect + ", edgeColors=" + multipleEdgeColors + ", threshold:" + i16 + ", sampleCount:" + i17);
        return multipleEdgeColors;
    }

    private double calculateColorDistance(double[] dArr, double[] dArr2) {
        double d11 = dArr[0] - dArr2[0];
        double d12 = dArr[1] - dArr2[1];
        double d13 = dArr[2] - dArr2[2];
        return (d13 * d13) + (d12 * d12) + (2.0d * d11 * d11);
    }

    private void calculateOverlapDepthMaxRect(int i11, int i12, int i13, ExpandTuneData expandTuneData, RectF rectF) {
    }

    private void cleanupHardwareRenderResources(HardwareBuffer hardwareBuffer, Image image, HardwareRenderer hardwareRenderer, RenderNode renderNode, ImageReader imageReader) {
        if (hardwareBuffer != null) {
            try {
                hardwareBuffer.close();
            } catch (Throwable th2) {
                Log.e(this.TAG, "cleanupHardwareRenderResources: hardwareBuffer.close failed", th2);
            }
        }
        if (image != null) {
            try {
                image.close();
            } catch (Throwable th3) {
                Log.e(this.TAG, "cleanupHardwareRenderResources: image.close failed", th3);
            }
        }
        if (hardwareRenderer != null) {
            try {
                hardwareRenderer.setSurface(null);
            } catch (Throwable th4) {
                Log.e(this.TAG, "cleanupHardwareRenderResources: renderer.setSurface(null) failed", th4);
            }
            try {
                hardwareRenderer.destroy();
            } catch (Throwable th5) {
                Log.e(this.TAG, "cleanupHardwareRenderResources: renderer.destroy failed", th5);
            }
        }
        if (renderNode != null) {
            try {
                renderNode.discardDisplayList();
            } catch (Throwable th6) {
                Log.e(this.TAG, "cleanupHardwareRenderResources: renderNode.discardDisplayList failed", th6);
            }
        }
        if (imageReader != null) {
            while (true) {
                try {
                    Image imageAcquireLatestImage = imageReader.acquireLatestImage();
                    if (imageAcquireLatestImage == null) {
                        break;
                    } else {
                        imageAcquireLatestImage.close();
                    }
                } catch (Throwable th7) {
                    Log.e(this.TAG, "cleanupHardwareRenderResources: imageReader drain failed", th7);
                }
            }
            imageReader.close();
        }
        return;
        try {
            imageReader.close();
        } catch (Throwable th8) {
            Log.e(this.TAG, "cleanupHardwareRenderResources: imageReader.close failed", th8);
        }
    }

    private void clearAllEdgeColorCache() {
        for (int i11 = 0; i11 < 4; i11++) {
            ExpandEdgeColorInfo expandEdgeColorInfo = this.mState.getExpandEdgeColorInfo(i11);
            if (expandEdgeColorInfo != null) {
                expandEdgeColorInfo.clear();
            }
        }
    }

    private ExpandableDrawable copyForDrawing() {
        ExpandableConstantState expandableConstantState;
        Rect rectCopyBounds = copyBounds();
        ExpandableConstantState expandableConstantState2 = this.mState;
        synchronized (expandableConstantState2) {
            expandableConstantState = new ExpandableConstantState(expandableConstantState2);
        }
        Drawable originalDrawable = expandableConstantState.getOriginalDrawable();
        if (originalDrawable != null && originalDrawable != expandableConstantState2.getOriginalDrawable() && !rectCopyBounds.isEmpty()) {
            originalDrawable.setBounds(rectCopyBounds);
        }
        ExpandableDrawable expandableDrawable = new ExpandableDrawable(expandableConstantState);
        expandableDrawable.setBounds(rectCopyBounds);
        return expandableDrawable;
    }

    private void drawDebugRects(Canvas canvas, RectF rectF, boolean[] zArr) {
    }

    private void drawHWInner(Canvas canvas) throws Throwable {
        HardwareBuffer hardwareBuffer;
        Image image;
        HardwareRenderer hardwareRenderer;
        RenderNode renderNode;
        ImageReader imageReader;
        String str;
        ExpandableDrawable expandableDrawable = this;
        if (!RENDER_NODE_BLUR_SUPPORTED) {
            Log.e(expandableDrawable.TAG, "drawHWInner: unsupported");
            return;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        Matrix matrix = canvas.getMatrix();
        try {
            ImageReader imageReaderNewInstance = ImageReader.newInstance(canvas.getWidth(), canvas.getHeight(), 1, 1, 768L);
            try {
                renderNode = new RenderNode("ExpandableDrawable");
                try {
                    hardwareRenderer = new HardwareRenderer();
                    try {
                        hardwareRenderer.setSurface(imageReaderNewInstance.getSurface());
                        hardwareRenderer.setContentRoot(renderNode);
                        renderNode.setPosition(0, 0, imageReaderNewInstance.getWidth(), imageReaderNewInstance.getHeight());
                        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
                        recordingCanvasBeginRecording.setMatrix(matrix);
                        expandableDrawable.drawInner(recordingCanvasBeginRecording);
                        renderNode.endRecording();
                        hardwareRenderer.createRenderRequest().setWaitForPresent(true).syncAndDraw();
                        Image imageAcquireNextImage = imageReaderNewInstance.acquireNextImage();
                        Objects.requireNonNull(imageAcquireNextImage, "No Image");
                        str = "drawHWInner failed: ";
                        try {
                            hardwareBuffer = imageAcquireNextImage.getHardwareBuffer();
                            Objects.requireNonNull(hardwareBuffer, "No HardwareBuffer");
                            try {
                                Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, null);
                                Objects.requireNonNull(bitmapWrapHardwareBuffer, "Null  HardwareBuffer hardwareBitmap");
                                int iSave = canvas.save();
                                canvas.setMatrix(null);
                                canvas.drawBitmap(bitmapWrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false), 0.0f, 0.0f, (Paint) null);
                                canvas.restoreToCount(iSave);
                                long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
                                Log.i(expandableDrawable.TAG, "drawHWInner: size: " + canvas.getWidth() + "x" + canvas.getHeight() + " took" + jElapsedRealtimeNanos2 + "ns ");
                                expandableDrawable.cleanupHardwareRenderResources(hardwareBuffer, imageAcquireNextImage, hardwareRenderer, renderNode, imageReaderNewInstance);
                            } catch (Exception e2) {
                                e = e2;
                                image = imageAcquireNextImage;
                                imageReader = imageReaderNewInstance;
                                try {
                                    Log.e(expandableDrawable.TAG, str + e.getMessage(), e);
                                    expandableDrawable.cleanupHardwareRenderResources(hardwareBuffer, image, hardwareRenderer, renderNode, imageReader);
                                } catch (Throwable th2) {
                                    th = th2;
                                    expandableDrawable = this;
                                    expandableDrawable.cleanupHardwareRenderResources(hardwareBuffer, image, hardwareRenderer, renderNode, imageReader);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                image = imageAcquireNextImage;
                                imageReader = imageReaderNewInstance;
                                expandableDrawable.cleanupHardwareRenderResources(hardwareBuffer, image, hardwareRenderer, renderNode, imageReader);
                                throw th;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            image = imageAcquireNextImage;
                            imageReader = imageReaderNewInstance;
                            hardwareBuffer = null;
                        } catch (Throwable th4) {
                            th = th4;
                            image = imageAcquireNextImage;
                            imageReader = imageReaderNewInstance;
                            hardwareBuffer = null;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        str = "drawHWInner failed: ";
                        imageReader = imageReaderNewInstance;
                        hardwareBuffer = null;
                        image = null;
                    } catch (Throwable th5) {
                        th = th5;
                        imageReader = imageReaderNewInstance;
                        hardwareBuffer = null;
                        image = null;
                    }
                } catch (Exception e13) {
                    e = e13;
                    str = "drawHWInner failed: ";
                    imageReader = imageReaderNewInstance;
                    hardwareBuffer = null;
                    image = null;
                    hardwareRenderer = null;
                } catch (Throwable th6) {
                    th = th6;
                    imageReader = imageReaderNewInstance;
                    hardwareBuffer = null;
                    image = null;
                    hardwareRenderer = null;
                }
            } catch (Exception e14) {
                e = e14;
                str = "drawHWInner failed: ";
                imageReader = imageReaderNewInstance;
                hardwareBuffer = null;
                image = null;
                hardwareRenderer = null;
                renderNode = null;
            } catch (Throwable th7) {
                th = th7;
                imageReader = imageReaderNewInstance;
                hardwareBuffer = null;
                image = null;
                hardwareRenderer = null;
                renderNode = null;
            }
        } catch (Exception e15) {
            e = e15;
            str = "drawHWInner failed: ";
            hardwareBuffer = null;
            image = null;
            hardwareRenderer = null;
            renderNode = null;
            imageReader = null;
        } catch (Throwable th8) {
            th = th8;
            hardwareBuffer = null;
            image = null;
            hardwareRenderer = null;
            renderNode = null;
            imageReader = null;
        }
    }

    private void drawInner(Canvas canvas) {
        long jNanoTime = System.nanoTime();
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        ExpandableConstantState expandableConstantState = this.mState;
        Drawable originalDrawable = expandableConstantState.getOriginalDrawable();
        if (originalDrawable == null) {
            return;
        }
        Rect bounds = getBounds();
        originalDrawable.setBounds(bounds);
        performColorAnalysis(originalDrawable);
        originalDrawable.draw(canvas);
        Matrix matrix = canvas.getMatrix();
        if (RENDER_NODE_BLUR_SUPPORTED) {
            updateBlurredBitmapShaderMatrix(matrix);
        }
        if (expandableConstantState.getExtractedBitmapWidth() > 0 && expandableConstantState.getExtractedBitmapHeight() > 0) {
            boolean zIsIdentity = matrix.isIdentity();
            int iSave = !zIsIdentity ? canvas.save() : -1;
            if (zIsIdentity) {
                this.mImageBoundsInView.set(bounds);
            } else {
                this.mTempBoundsRectF.set(bounds);
                matrix.mapRect(this.mImageBoundsInView, this.mTempBoundsRectF);
                canvas.setMatrix(null);
            }
            this.mNeedsUpdateShaders = (!this.mNeedsUpdateShaders && this.mCanvasWidth == width && this.mCanvasHeight == height) ? false : true;
            this.mCanvasWidth = width;
            this.mCanvasHeight = height;
            drawOutpaintingEffects(canvas, width, height, this.mBlurredBitmapShader);
            if (!zIsIdentity) {
                canvas.restoreToCount(iSave);
            }
        }
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        Log.i(this.TAG, "draw: took " + jNanoTime2 + "ns");
    }

    private void drawOutpaintingEffects(Canvas canvas, int i11, int i12, BitmapShader bitmapShader) {
        int i13;
        boolean z9;
        int i14;
        RectF rectF;
        RectF rectF2;
        int i15;
        RectF rectF3;
        ExpandableDrawable expandableDrawable;
        ExpandableDrawable expandableDrawable2 = this;
        RectF rectF4 = expandableDrawable2.mImageBoundsInView;
        RectF rectF5 = expandableDrawable2.mTempOutpaintingRectF;
        RectF rectF6 = expandableDrawable2.mTempOverlapRectF;
        RectF rectF7 = expandableDrawable2.mTempOutpaintingShaderRectF;
        int i16 = (int) (rectF4.left - 0.5f);
        int i17 = (int) (rectF4.top - 0.5f);
        int i18 = (int) (rectF4.right + 0.5f);
        int i19 = (int) (rectF4.bottom + 0.5f);
        if (i17 > 0) {
            i13 = 1;
            z9 = true;
        } else {
            i13 = 0;
            z9 = false;
        }
        boolean z11 = i19 < i12 && (i13 = i13 + 1) > 0;
        boolean z12 = i16 > 0 && (i13 = i13 + 1) > 0;
        boolean z13 = i18 < i11 && (i13 = i13 + 1) > 0;
        if (i13 == 0) {
            expandableDrawable2.mNeedsUpdateShaders = false;
            return;
        }
        ExpandEdgeColorInfo[] allEdgeColorInfos = expandableDrawable2.mState.getExpandAnalysisData().getAllEdgeColorInfos();
        if (z12) {
            ExpandTuneData expandTuneData = expandableDrawable2.mState.getExpandTuneData(2);
            float maxOutpaintingTransitionDepth = expandTuneData.getMaxOutpaintingTransitionDepth() * i11;
            float f11 = maxOutpaintingTransitionDepth / 2.0f;
            ExpandEdgeColorInfo expandEdgeColorInfo = allEdgeColorInfos[2];
            float f12 = i16;
            float maxColorDistance = maxOutpaintingTransitionDepth * 0.1f * expandEdgeColorInfo.getMaxColorDistance();
            if (f12 < f11) {
                float f13 = i16;
                float f14 = i12;
                rectF5.set(f13 - f11, 0.0f, f13, f14);
                rectF7.set(f13 - maxColorDistance, 0.0f, f13, f14);
            } else {
                float f15 = i16;
                float f16 = i12;
                rectF5.set(0.0f, 0.0f, f15, f16);
                rectF7.set(f15 - maxColorDistance, 0.0f, f15, f16);
            }
            getOverlapRectF(2, expandTuneData, expandEdgeColorInfo.isSolidColor(), rectF4, i11, i12, rectF6);
            i14 = i11;
            i15 = i12;
            expandableDrawable2.drawUnifiedGradientOutpainting(2, canvas, expandTuneData, expandEdgeColorInfo, bitmapShader, rectF5, rectF6, rectF7, rectF4);
            rectF2 = rectF7;
            rectF5 = rectF5;
            rectF = rectF6;
        } else {
            i14 = i11;
            rectF = rectF6;
            rectF2 = rectF7;
            i15 = i12;
        }
        if (z13) {
            ExpandTuneData expandTuneData2 = expandableDrawable2.mState.getExpandTuneData(3);
            float f17 = i14;
            float maxOutpaintingTransitionDepth2 = expandTuneData2.getMaxOutpaintingTransitionDepth() * f17;
            float f18 = maxOutpaintingTransitionDepth2 / 2.0f;
            ExpandEdgeColorInfo expandEdgeColorInfo2 = allEdgeColorInfos[3];
            float f19 = i14 - i18;
            float maxColorDistance2 = maxOutpaintingTransitionDepth2 * 0.1f * expandEdgeColorInfo2.getMaxColorDistance();
            if (f19 < f18) {
                float f21 = i18;
                float f22 = i15;
                rectF5.set(f21, 0.0f, f18 + f21, f22);
                rectF2.set(f21, 0.0f, maxColorDistance2 + f21, f22);
            } else {
                float f23 = i18;
                float f24 = i15;
                rectF5.set(f23, 0.0f, f17, f24);
                rectF2.set(f23, 0.0f, maxColorDistance2 + f23, f24);
            }
            RectF rectF8 = rectF2;
            getOverlapRectF(3, expandTuneData2, expandEdgeColorInfo2.isSolidColor(), rectF4, i14, i15, rectF);
            RectF rectF9 = rectF;
            RectF rectF10 = rectF5;
            rectF4 = rectF4;
            expandableDrawable2.drawUnifiedGradientOutpainting(3, canvas, expandTuneData2, expandEdgeColorInfo2, bitmapShader, rectF10, rectF9, rectF8, rectF4);
            rectF3 = rectF8;
            rectF5 = rectF10;
            rectF = rectF9;
            expandableDrawable2 = expandableDrawable2;
        } else {
            rectF3 = rectF2;
        }
        if (z9) {
            ExpandTuneData expandTuneData3 = expandableDrawable2.mState.getExpandTuneData(0);
            float maxOutpaintingTransitionDepth3 = expandTuneData3.getMaxOutpaintingTransitionDepth() * i15;
            ExpandEdgeColorInfo expandEdgeColorInfo3 = allEdgeColorInfos[0];
            float f25 = i17;
            float maxColorDistance3 = maxOutpaintingTransitionDepth3 * 0.1f * expandEdgeColorInfo3.getMaxColorDistance();
            if (f25 < maxOutpaintingTransitionDepth3) {
                float f26 = i17;
                float f27 = i14;
                rectF5.set(0.0f, f26 - maxOutpaintingTransitionDepth3, f27, f26);
                rectF3.set(0.0f, f26 - maxColorDistance3, f27, f26);
            } else {
                float f28 = i14;
                float f29 = i17;
                rectF5.set(0.0f, 0.0f, f28, f29);
                rectF3.set(0.0f, f29 - maxColorDistance3, f28, f29);
            }
            getOverlapRectF(0, expandTuneData3, expandEdgeColorInfo3.isSolidColor(), rectF4, i14, i15, rectF);
            ExpandableDrawable expandableDrawable3 = expandableDrawable2;
            RectF rectF11 = rectF;
            RectF rectF12 = rectF5;
            expandableDrawable3.drawUnifiedGradientOutpainting(0, canvas, expandTuneData3, expandEdgeColorInfo3, bitmapShader, rectF12, rectF11, rectF3, rectF4);
            rectF5 = rectF12;
            rectF = rectF11;
            expandableDrawable2 = expandableDrawable3;
        }
        if (z11) {
            ExpandTuneData expandTuneData4 = expandableDrawable2.mState.getExpandTuneData(1);
            float f31 = i15;
            float maxOutpaintingTransitionDepth4 = expandTuneData4.getMaxOutpaintingTransitionDepth() * f31;
            ExpandEdgeColorInfo expandEdgeColorInfo4 = allEdgeColorInfos[1];
            float f32 = i15 - i19;
            float maxColorDistance4 = 0.1f * maxOutpaintingTransitionDepth4 * expandEdgeColorInfo4.getMaxColorDistance();
            if (f32 < maxOutpaintingTransitionDepth4) {
                float f33 = i19;
                float f34 = i14;
                rectF5.set(0.0f, f33, f34, maxOutpaintingTransitionDepth4 + f33);
                rectF3.set(0.0f, f33, f34, f33 + maxColorDistance4);
            } else {
                float f35 = i19;
                float f36 = i14;
                rectF5.set(0.0f, f35, f36, f31);
                rectF3.set(0.0f, f35, f36, f35 + maxColorDistance4);
            }
            getOverlapRectF(1, expandTuneData4, expandEdgeColorInfo4.isSolidColor(), rectF4, i14, i15, rectF);
            expandableDrawable = expandableDrawable2;
            expandableDrawable.drawUnifiedGradientOutpainting(1, canvas, expandTuneData4, expandEdgeColorInfo4, bitmapShader, rectF5, rectF, rectF3, rectF4);
        } else {
            expandableDrawable = expandableDrawable2;
        }
        expandableDrawable.mNeedsUpdateShaders = false;
    }

    private void drawUnifiedGradientOutpainting(int i11, Canvas canvas, ExpandTuneData expandTuneData, ExpandEdgeColorInfo expandEdgeColorInfo, BitmapShader bitmapShader, RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4) {
        if (expandEdgeColorInfo != null && expandEdgeColorInfo.isValid()) {
            rectF.union(rectF2);
            ExpandDrawInfo expandDrawInfo = this.mGradientCaches[i11];
            expandDrawInfo.updateShaders(canvas, i11, expandEdgeColorInfo, expandTuneData, rectF3, rectF2, rectF4, this.mNeedsUpdateShaders, bitmapShader, this.mCanvasWidth, this.mCanvasHeight);
            canvas.drawRect(rectF, expandDrawInfo.getPaint());
            return;
        }
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder("drawUnifiedGradientOutpainting() skipped with: direction = [");
        sb2.append(i11);
        sb2.append("], outpaintingRectF = [");
        sb2.append(rectF);
        sb2.append("], imageBoundsInViewRectF = [");
        sb2.append(rectF4);
        sb2.append("], edgeColorInfo.valid: ");
        sb2.append(expandEdgeColorInfo != null && expandEdgeColorInfo.isValid());
        Log.e(str, sb2.toString());
    }

    private Bitmap getBlurredBitmap(Drawable drawable) {
        ExpandTuneData expandTuneData = this.mState.getExpandTuneData(0);
        float bitmapShaderScale = expandTuneData.getBitmapShaderScale();
        Rect bounds = drawable.getBounds();
        if (bounds.isEmpty()) {
            Log.w(this.TAG, "getBlurredBitmap: empty bounds " + bounds);
            return null;
        }
        int i11 = bounds.left;
        int i12 = bounds.top;
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        float f11 = (bitmapShaderScale * 1000.0f) / (iWidth > iHeight ? iWidth : iHeight);
        int i13 = (int) (iWidth * f11);
        int i14 = (int) (iHeight * f11);
        this.mBlurredBitmapWidth = i13;
        this.mBlurredBitmapHeight = i14;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i13, i14, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.scale(f11, f11);
        canvas.translate(-i11, -i12);
        drawable.draw(canvas);
        float blurRadius = expandTuneData.getBlurRadius();
        if (blurRadius > 0.0f && RENDER_NODE_BLUR_SUPPORTED) {
            try {
                return applyHardwareBlur(bitmapCreateBitmap, blurRadius);
            } catch (Exception e2) {
                Log.w(this.TAG, "updateBitmapShader: Failed to apply HardwareRenderer blur, using original bitmap: " + e2.getMessage());
            }
        }
        return null;
    }

    private String getDirectionName(int i11) {
        if (i11 == 0) {
            return "TOP";
        }
        if (i11 == 1) {
            return "BOTTOM";
        }
        if (i11 != 2) {
            return i11 != 3 ? "UNKNOWN" : "RIGHT";
        }
        return "LEFT";
    }

    private int getEdgeColor(int i11, boolean z9, Rect rect, int i12, int i13, AverageColorExtractor averageColorExtractor) {
        int i14;
        int i15;
        long jNanoTime = System.nanoTime();
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iMin = Math.min(i12, z9 ? iWidth : iHeight);
        if (iMin < 1) {
            throw new IllegalArgumentException("count is too small " + i12 + "/ " + rect);
        }
        float f11 = 1.0f / iMin;
        Rect[] rectArr = new Rect[iMin];
        int i16 = rect.left;
        int i17 = rect.top;
        int i18 = rect.right;
        int i19 = rect.bottom;
        if (z9) {
            float f12 = iWidth * f11;
            int i21 = ((int) (f12 + 0.5f)) + i16;
            int i22 = i16;
            int i23 = 0;
            while (i23 < iMin) {
                rectArr[i23] = new Rect(i22, i17, i21, i19);
                int i24 = ((int) (((i23 + 2) * f12) + 0.5f)) + i16;
                i23++;
                i22 = i21;
                i21 = i24;
            }
            i14 = 0;
        } else {
            i14 = 0;
            float f13 = iHeight * f11;
            int i25 = ((int) (f13 + 0.5f)) + i17;
            int i26 = i17;
            int i27 = 0;
            while (i27 < iMin) {
                rectArr[i27] = new Rect(i16, i26, i18, i25);
                int i28 = ((int) (((i27 + 2) * f13) + 0.5f)) + i17;
                i27++;
                i26 = i25;
                i25 = i28;
            }
        }
        int[][] averageRGBColors = averageColorExtractor.getAverageRGBColors(rectArr);
        if (averageRGBColors == null || averageRGBColors.length != iMin) {
            Log.e(this.TAG, "getEdgeColor: averageRGBs failed");
            return -16777216;
        }
        int[] iArr = averageRGBColors[i14];
        double[] lABFastRGB = ColorConverter.getLABFastRGB(iArr[i14], iArr[1], iArr[2]);
        ArrayList arrayList = new ArrayList();
        EdgeColorGroup edgeColorGroup = new EdgeColorGroup(0, lABFastRGB[i14], lABFastRGB[1], lABFastRGB[2]);
        arrayList.add(edgeColorGroup);
        int i29 = 1;
        while (i29 < iMin) {
            int[] iArr2 = averageRGBColors[i29];
            double[] lABFastRGB2 = ColorConverter.getLABFastRGB(iArr2[i14], iArr2[1], iArr2[2]);
            double d11 = lABFastRGB2[i14];
            double d12 = lABFastRGB2[1];
            double d13 = lABFastRGB2[2];
            if (edgeColorGroup.isSameGroup(i13, d11, d12, d13)) {
                i15 = i29;
                edgeColorGroup.add(i15, d11, d12, d13);
            } else {
                int i31 = i29;
                EdgeColorGroup edgeColorGroup2 = new EdgeColorGroup(i31, d11, d12, d13);
                i15 = i31;
                arrayList.add(edgeColorGroup2);
                edgeColorGroup = edgeColorGroup2;
            }
            i29 = i15 + 1;
        }
        final float f14 = i12 * 0.1f;
        arrayList.sort(new Comparator() { // from class: com.samsung.android.sesl.extendImage.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ExpandableDrawable.lambda$getEdgeColor$0(f14, (ExpandableDrawable.EdgeColorGroup) obj, (ExpandableDrawable.EdgeColorGroup) obj2);
            }
        });
        int iMin2 = Math.min(arrayList.size(), 20);
        for (int i32 = i14; i32 < iMin2; i32++) {
            EdgeColorGroup edgeColorGroup3 = (EdgeColorGroup) arrayList.get(i32);
            Log.i(this.TAG, "getEdgeColor:" + getDirectionName(i11) + " [" + i32 + " / " + arrayList.size() + "]" + edgeColorGroup3);
        }
        EdgeColorGroup edgeColorGroup4 = (EdgeColorGroup) arrayList.get(i14);
        Rect rect2 = new Rect();
        if (edgeColorGroup4.length() < f14) {
            rect2.set(rect);
        } else {
            rect2.set(rectArr[edgeColorGroup4.getStart()]);
            rect2.union(rectArr[edgeColorGroup4.getEnd()]);
        }
        int averageColor = averageColorExtractor.getAverageColor(rect2);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        Log.i(this.TAG, "getEdgeColor: " + getDirectionName(i11) + " #" + Integer.toHexString(averageColor) + " Group: " + edgeColorGroup4 + " took: " + jNanoTime2 + "ns");
        return averageColor;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0162  */
    private ExpandEdgeColorInfo getMultipleEdgeColors(int i11, int i12, int i13, float f11, Rect rect, AverageColorExtractor averageColorExtractor) {
        double d11;
        int[] iArr;
        float[] fArr;
        float[] fArr2;
        Rect rect2;
        int i14;
        double d12;
        double dMax;
        boolean z9;
        double d13;
        int[] iArr2 = new int[i13];
        float[] fArr3 = new float[i13];
        Rect[] rectArr = new Rect[i13];
        float f12 = 1.0f / (i13 * 2);
        float f13 = i13;
        double[] lABFastRGB = ColorConverter.getLABFastRGB(i12);
        double d14 = lABFastRGB[0];
        double lABSaturation = ColorConverter.getLABSaturation(lABFastRGB[1], lABFastRGB[2]);
        float fWidth = rect.width() / f13;
        float fHeight = rect.height() / f13;
        int iMax = Math.max(1, (int) fWidth);
        int i15 = iMax >> 1;
        int iMax2 = Math.max(1, (int) fHeight);
        int i16 = iMax2 >> 1;
        Rect rect3 = new Rect();
        if (isVertical(i11)) {
            int i17 = 0;
            while (i17 < i13) {
                int i18 = (rect.left + ((int) (i17 * fWidth))) - i15;
                int i19 = i17;
                rectArr[i19] = new Rect(i18, rect.top, Math.min(rect.right + i15, i18 + iMax + i15), rect.bottom);
                i17 = i19 + 1;
                lABSaturation = lABSaturation;
            }
            d11 = lABSaturation;
        } else {
            d11 = lABSaturation;
            int i21 = 0;
            while (i21 < i13) {
                int i22 = (rect.top + ((int) (i21 * fHeight))) - i16;
                rectArr[i21] = new Rect(rect.left, i22, rect.right, Math.min(rect.bottom + i16, i22 + iMax2 + i16));
                i21++;
                iMax2 = iMax2;
            }
        }
        float f14 = 1.0f / f13;
        double d15 = f11 * f11 * 1.44f;
        float f15 = (float) (((double) f11) * (((1.0d - d11) * 1.100000023841858d) + 1.0d));
        double d16 = 0.0d;
        double d17 = 0.0d;
        double d18 = 0.0d;
        int i23 = 0;
        int i24 = 0;
        float f16 = 0.0f;
        float f17 = 0.0f;
        while (i23 < i13) {
            int[] iArr3 = iArr2;
            Rect rect4 = rectArr[i23];
            double d19 = d16;
            float f18 = (i23 * f14) + f12;
            if (rect4.isEmpty()) {
                Rect rect5 = rect3;
                fArr2 = fArr3;
                rect2 = rect5;
                i14 = i23;
                d12 = d15;
                dMax = d19;
                iArr3[i14] = -7829368;
            } else {
                double[] lABFastRGB2 = ColorConverter.getLABFastRGB(averageColorExtractor.getAverageColor(rect4));
                i14 = i23;
                double dCalculateColorDistance = calculateColorDistance(lABFastRGB, lABFastRGB2);
                Rect rect6 = rect3;
                fArr2 = fArr3;
                rect2 = rect6;
                double[] dArrApplyAntiMoireCorrection = applyAntiMoireCorrection(lABFastRGB, lABFastRGB2, dCalculateColorDistance, f15);
                double d21 = dArrApplyAntiMoireCorrection[0];
                double d22 = dArrApplyAntiMoireCorrection[1];
                d12 = d15;
                double d23 = dArrApplyAntiMoireCorrection[2];
                float fFastAngleDeg = ColorConverter.fastAngleDeg(d22, d23);
                double lABSaturation2 = ColorConverter.getLABSaturation(d22, d23);
                double dAbs = Math.abs(d17 - d21);
                double dAcuteAngle = ColorConverter.acuteAngle(fFastAngleDeg, f16);
                double dAbs2 = Math.abs(d18 - lABSaturation2);
                if (i24 <= 0) {
                    z9 = false;
                } else {
                    if (dCalculateColorDistance <= d12) {
                        double d24 = f15;
                        if (dAbs <= d24) {
                            double d25 = 1.100000023841858d - lABSaturation2;
                            if (dAcuteAngle <= 3.6d * d24 * d25 && dAbs2 <= d24 * 1.24d * d25) {
                                z9 = false;
                            }
                        }
                    }
                    z9 = true;
                }
                if (i24 == 0 || !z9) {
                    iArr3[i24] = ColorConverter.getRGBFromLAB(dArrApplyAntiMoireCorrection);
                    fArr2[i24] = f18;
                    i24++;
                    rect2 = new Rect(rect4);
                    f16 = fFastAngleDeg;
                    f17 = f18;
                    d13 = lABSaturation2;
                } else {
                    rect2.union(rect4);
                    double[] lABFastRGB3 = ColorConverter.getLABFastRGB(averageColorExtractor.getAverageColor(rect2, null));
                    double[] dArrApplyAntiMoireCorrection2 = applyAntiMoireCorrection(lABFastRGB, lABFastRGB3, calculateColorDistance(lABFastRGB, lABFastRGB3), f15);
                    double d26 = dArrApplyAntiMoireCorrection2[1];
                    double d27 = dArrApplyAntiMoireCorrection2[2];
                    d21 = dArrApplyAntiMoireCorrection2[0];
                    float fFastAngleDeg2 = ColorConverter.fastAngleDeg(d26, d27);
                    double lABSaturation3 = ColorConverter.getLABSaturation(d26, d27);
                    int i25 = i24 - 1;
                    iArr3[i25] = ColorConverter.getRGBFromLAB(dArrApplyAntiMoireCorrection2);
                    fArr2[i25] = ((f18 - f17) / 2.0f) + f17;
                    f16 = fFastAngleDeg2;
                    d13 = lABSaturation3;
                }
                dMax = Math.max(d19, Math.abs(d14 - d21));
                d18 = d13;
                d17 = d21;
            }
            d16 = dMax;
            i23 = i14 + 1;
            float[] fArr4 = fArr2;
            rect3 = rect2;
            fArr3 = fArr4;
            iArr2 = iArr3;
            rectArr = rectArr;
            f14 = f14;
            d15 = d12;
        }
        double d28 = d16;
        int[] iArr4 = iArr2;
        float[] fArr5 = fArr3;
        double d29 = ((double) f15) * 1.5d;
        if (d28 > d29 && i13 > 3) {
            return getMultipleEdgeColors(i11, i12, i13 / 2, f11 * 1.1f, rect, averageColorExtractor);
        }
        if (d28 > d29) {
            ExpandEdgeColorInfo expandEdgeColorInfo = new ExpandEdgeColorInfo();
            expandEdgeColorInfo.updateColorData(i12, new int[]{i12, ColorConverter.getRGBFromLAB(lABFastRGB)}, new float[]{0.0f, 1.0f});
            return expandEdgeColorInfo;
        }
        int i26 = 0;
        for (int i27 = 0; i27 < i24; i27++) {
            int i28 = iArr4[i27];
            if ((i28 >>> 24) != 0) {
                if (i26 != i27) {
                    iArr4[i26] = i28;
                    fArr5[i26] = fArr5[i27];
                }
                i26++;
            }
        }
        if (i26 == 0 || i24 <= 2) {
            Log.e(this.TAG, "getMultipleEdgeColors: no major colors, using fallback " + i26 + "/" + i24);
            iArr = new int[]{i12, i12};
            fArr = new float[]{0.0f, 1.0f};
        } else if (i26 < i13) {
            int[] iArr5 = new int[i26];
            float[] fArr6 = new float[i26];
            for (int i29 = 0; i29 < i26; i29++) {
                iArr5[i29] = iArr4[i29];
                fArr6[i29] = fArr5[i29];
            }
            iArr = iArr5;
            fArr = fArr6;
        } else {
            fArr = fArr5;
            iArr = iArr4;
        }
        Log.i(this.TAG, "getMultipleEdgeColors:  pos:" + Arrays.toString(fArr) + " " + ColorConverter.toHexString(iArr));
        ExpandEdgeColorInfo expandEdgeColorInfo2 = new ExpandEdgeColorInfo();
        expandEdgeColorInfo2.updateColorData(i12, iArr, fArr);
        return expandEdgeColorInfo2;
    }

    private static RectF getOverlapRectF(int i11, ExpandTuneData expandTuneData, boolean z9, RectF rectF, int i12, int i13, RectF rectF2) {
        float f11;
        float fAbs;
        float fAbs2;
        if (rectF2 == null) {
            rectF2 = new RectF();
        } else {
            rectF2.setEmpty();
        }
        float overlapDepthRatioMax = z9 ? expandTuneData.getOverlapDepthRatioMax() / 3.0f : expandTuneData.getOverlapDepthRatioMax();
        float overlapDepthRatio = expandTuneData.getOverlapDepthRatio();
        if (i11 == 0) {
            f11 = overlapDepthRatioMax * i13;
            fAbs = Math.abs(rectF.top) * overlapDepthRatio;
            fAbs2 = Math.abs(rectF.height());
        } else if (i11 == 1) {
            float f12 = i13;
            f11 = overlapDepthRatioMax * f12;
            fAbs = Math.abs(f12 - rectF.bottom) * overlapDepthRatio;
            fAbs2 = Math.abs(rectF.height());
        } else if (i11 == 2) {
            f11 = overlapDepthRatioMax * i12;
            fAbs = Math.abs(rectF.left) * overlapDepthRatio;
            fAbs2 = Math.abs(rectF.width());
        } else {
            if (i11 != 3) {
                throw new IllegalStateException(AbstractC8471a.m17545f(i11, "Unexpected direction: "));
            }
            float f13 = i12;
            f11 = overlapDepthRatioMax * f13;
            fAbs = Math.abs(f13 - rectF.right) * overlapDepthRatio;
            fAbs2 = Math.abs(rectF.width());
        }
        float fMin = Math.min(Math.min(fAbs * fAbs, f11), fAbs2);
        if (i11 == 0) {
            float f14 = rectF.left;
            float f15 = rectF.top;
            rectF2.set(f14, f15, rectF.right, fMin + f15);
            return rectF2;
        }
        if (i11 == 1) {
            float f16 = rectF.left;
            float f17 = rectF.bottom;
            rectF2.set(f16, f17 - fMin, rectF.right, f17);
            return rectF2;
        }
        if (i11 == 2) {
            float f18 = rectF.left;
            rectF2.set(f18, rectF.top, fMin + f18, rectF.bottom);
            return rectF2;
        }
        if (i11 != 3) {
            return rectF2;
        }
        float f19 = rectF.right;
        rectF2.set(f19 - fMin, rectF.top, f19, rectF.bottom);
        return rectF2;
    }

    private int[] getTestColors(int i11) {
        if (i11 == 0) {
            return new int[]{-65536, -16711936, -16776961};
        }
        if (i11 == 1) {
            return new int[]{-256, -65281, -16711681};
        }
        if (i11 != 2) {
            return i11 != 3 ? new int[]{-7829368, -7829368, -7829368} : new int[]{-16711681, -65536, -256};
        }
        return new int[]{-65281, -16776961, -16711936};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getTransparentColor(int i11, int i12) {
        return (i11 & CustomCodeBase.CUSTOM_CODE_VALUE_MASK) | (Math.min(ScoverState.TYPE_NFC_SMART_COVER, Math.max(0, i12)) << 24);
    }

    private void init() {
        for (int i11 = 0; i11 < 4; i11++) {
            this.mGradientCaches[i11] = new ExpandDrawInfo();
        }
    }

    private void invalidateColorAnalysis() {
        this.mNeedsColorAnalysis = true;
        Log.d(this.TAG, "Color analysis invalidated");
    }

    private void invalidateGradientCaches() {
        for (ExpandDrawInfo expandDrawInfo : this.mGradientCaches) {
            expandDrawInfo.invalidate();
        }
    }

    private boolean isSolidEdgeColor(boolean z9, Rect rect, int i11, int i12, AverageColorExtractor averageColorExtractor) {
        int iRed = Color.red(i11);
        int iGreen = Color.green(i11);
        int iBlue = Color.blue(i11);
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iMin = Math.min(i12, z9 ? iWidth : iHeight);
        if (iMin < 1) {
            throw new IllegalArgumentException("count is too small " + i12 + "/ " + rect);
        }
        float f11 = 1.0f / iMin;
        Rect[] rectArr = new Rect[iMin];
        int i13 = rect.left;
        int i14 = rect.top;
        int i15 = rect.right;
        int i16 = rect.bottom;
        if (z9) {
            float fMax = Math.max(1.0f, iWidth * f11);
            int i17 = ((int) (fMax + 0.5f)) + i13;
            int i18 = i13;
            int i19 = 0;
            while (i19 < iMin) {
                rectArr[i19] = new Rect(i18, i14, i17, i16);
                int i21 = ((int) (((i19 + 2) * fMax) + 0.5f)) + i13;
                i19++;
                i18 = i17;
                i17 = i21;
            }
        } else {
            float fMax2 = Math.max(1.0f, iHeight * f11);
            int i22 = ((int) (fMax2 + 0.5f)) + i14;
            int i23 = i14;
            int i24 = 0;
            while (i24 < iMin) {
                rectArr[i24] = new Rect(i13, i23, i15, i22);
                int i25 = ((int) (((i24 + 2) * fMax2) + 0.5f)) + i14;
                i24++;
                i23 = i22;
                i22 = i25;
            }
        }
        int[][] averageRGBColors = averageColorExtractor.getAverageRGBColors(rectArr);
        if (averageRGBColors == null || averageRGBColors.length != iMin) {
            Log.e(this.TAG, "isSolidEdgeColor: averageRGBs failed");
            return false;
        }
        int length = averageRGBColors.length;
        for (int i26 = 0; i26 < length; i26++) {
            int[] iArr = averageRGBColors[i26];
            int i27 = iRed - iArr[0];
            int i28 = iGreen - iArr[1];
            int i29 = iBlue - iArr[2];
            if (i27 > 10 || i27 < -10 || i28 > 10 || i28 < -10 || i29 > 10 || i29 < -10) {
                String str = this.TAG;
                StringBuilder sbM8502s = AbstractC2834b.m8502s("isSolidEdgeColor: false:", ArcCommonLog.TAG_COMMA, ArcCommonLog.TAG_COMMA, i27, i28);
                AbstractC6317a.m14178v(sbM8502s, i29, " avg: ", iRed, "/");
                AbstractC6317a.m14178v(sbM8502s, iGreen, "/", iBlue, " area: ");
                sbM8502s.append(iArr[0]);
                sbM8502s.append("/");
                sbM8502s.append(iArr[1]);
                sbM8502s.append("/");
                sbM8502s.append(iArr[2]);
                sbM8502s.append(rectArr[i26]);
                Log.i(str, sbM8502s.toString());
                return false;
            }
        }
        return true;
    }

    public static boolean isVertical(int i11) {
        return i11 == 0 || i11 == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$getEdgeColor$0(float f11, EdgeColorGroup edgeColorGroup, EdgeColorGroup edgeColorGroup2) {
        int length = edgeColorGroup.length();
        int length2 = edgeColorGroup2.length();
        boolean z9 = ((float) length) >= f11;
        if (z9 != (((float) length2) >= f11)) {
            return z9 ? -1 : 1;
        }
        return z9 ? Double.compare(edgeColorGroup.getWeight(), edgeColorGroup2.getWeight()) : Integer.compare(length2, length);
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0115 A[Catch: all -> 0x00b8, TryCatch #6 {all -> 0x00b8, blocks: (B:11:0x0019, B:13:0x001d, B:15:0x0021, B:17:0x0025, B:40:0x00b4, B:43:0x00bb, B:44:0x00c1, B:64:0x00f5, B:65:0x0110, B:69:0x0115, B:71:0x011a, B:72:0x011d, B:73:0x0125, B:60:0x00e9, B:62:0x00ee, B:63:0x00f1, B:74:0x0126), top: B:81:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x011a A[Catch: all -> 0x00b8, TryCatch #6 {all -> 0x00b8, blocks: (B:11:0x0019, B:13:0x001d, B:15:0x0021, B:17:0x0025, B:40:0x00b4, B:43:0x00bb, B:44:0x00c1, B:64:0x00f5, B:65:0x0110, B:69:0x0115, B:71:0x011a, B:72:0x011d, B:73:0x0125, B:60:0x00e9, B:62:0x00ee, B:63:0x00f1, B:74:0x0126), top: B:81:0x0019 }] */
    private void performColorAnalysis(Drawable drawable) {
        boolean z9;
        boolean z11;
        AverageColorExtractor averageColorExtractor;
        Bitmap blurredBitmap;
        ExpandableDrawable expandableDrawable = this;
        ExpandableConstantState expandableConstantState = expandableDrawable.mState;
        if (expandableDrawable.mHasLoadedAnalysisData || !expandableDrawable.mNeedsColorAnalysis || expandableDrawable.mIsAnalyzing || drawable == null) {
            return;
        }
        synchronized (expandableConstantState) {
            try {
                if (expandableDrawable.mHasLoadedAnalysisData || !expandableDrawable.mNeedsColorAnalysis || expandableDrawable.mIsAnalyzing) {
                    return;
                }
                long jNanoTime = System.nanoTime();
                expandableDrawable.mIsAnalyzing = true;
                Log.d(expandableDrawable.TAG, "Starting one-time color analysis for all directions");
                expandableDrawable.clearAllEdgeColorCache();
                Rect rectApplyAnalysisBounds = applyAnalysisBounds(drawable);
                AverageColorExtractor averageColorExtractor2 = null;
                try {
                    AverageColorExtractor averageColorExtractor3 = new AverageColorExtractor(drawable);
                    try {
                        ExpandTuneData expandTuneData = expandableConstantState.getExpandTuneData(0);
                        if (!RENDER_NODE_BLUR_SUPPORTED || expandTuneData.getBlurRadius() <= 0.0f || (blurredBitmap = getBlurredBitmap(drawable)) == null) {
                            expandableDrawable.mBlurredBitmapShader = null;
                            expandableConstantState.mBlurredBitmap = null;
                            averageColorExtractor = averageColorExtractor3;
                        } else {
                            expandableDrawable.updateBlurredBitmapShader(blurredBitmap);
                            averageColorExtractor = new AverageColorExtractor(blurredBitmap.copy(Bitmap.Config.ARGB_8888, false));
                        }
                        try {
                            int originalWidth = averageColorExtractor3.getOriginalWidth();
                            int originalHeight = averageColorExtractor3.getOriginalHeight();
                            int originalWidth2 = averageColorExtractor.getOriginalWidth();
                            int originalHeight2 = averageColorExtractor.getOriginalHeight();
                            expandableConstantState.setExtractedBitmapSize(originalWidth, originalHeight);
                            z9 = false;
                            try {
                                expandableDrawable.analyzeDirectionColors(0, originalWidth, originalHeight, originalWidth2, originalHeight2, averageColorExtractor3, averageColorExtractor);
                                analyzeDirectionColors(1, originalWidth, originalHeight, originalWidth2, originalHeight2, averageColorExtractor3, averageColorExtractor);
                                analyzeDirectionColors(2, originalWidth, originalHeight, originalWidth2, originalHeight2, averageColorExtractor3, averageColorExtractor);
                                expandableDrawable = this;
                                expandableDrawable.analyzeDirectionColors(3, originalWidth, originalHeight, originalWidth2, originalHeight2, averageColorExtractor3, averageColorExtractor);
                                expandableDrawable.mNeedsColorAnalysis = false;
                                expandableDrawable.mAnalysisFailCount = 0;
                                Log.d(expandableDrawable.TAG, "Color analysis completed for all directions");
                                if (rectApplyAnalysisBounds != null) {
                                    drawable.setBounds(rectApplyAnalysisBounds);
                                }
                                averageColorExtractor3.cleanup();
                                expandableDrawable.mIsAnalyzing = false;
                                z11 = true;
                            } catch (Exception e2) {
                                e = e2;
                                averageColorExtractor2 = averageColorExtractor3;
                                try {
                                    Log.e(expandableDrawable.TAG, "Failed to perform color analysis", e);
                                    expandableDrawable.mNeedsColorAnalysis = z9;
                                    expandableDrawable.mAnalysisFailCount++;
                                    if (rectApplyAnalysisBounds != null) {
                                        drawable.setBounds(rectApplyAnalysisBounds);
                                    }
                                    if (averageColorExtractor2 != null) {
                                        averageColorExtractor2.cleanup();
                                    }
                                    expandableDrawable.mIsAnalyzing = z9;
                                    z11 = true;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (rectApplyAnalysisBounds != null) {
                                        drawable.setBounds(rectApplyAnalysisBounds);
                                    }
                                    if (averageColorExtractor2 != null) {
                                        averageColorExtractor2.cleanup();
                                    }
                                    expandableDrawable.mIsAnalyzing = z9;
                                    expandableDrawable.mNeedsUpdateShaders = true;
                                    expandableConstantState.mAnalysisStale = z9;
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                averageColorExtractor2 = averageColorExtractor3;
                                if (rectApplyAnalysisBounds != null) {
                                    drawable.setBounds(rectApplyAnalysisBounds);
                                }
                                if (averageColorExtractor2 != null) {
                                    averageColorExtractor2.cleanup();
                                }
                                expandableDrawable.mIsAnalyzing = z9;
                                expandableDrawable.mNeedsUpdateShaders = true;
                                expandableConstantState.mAnalysisStale = z9;
                                throw th;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            z9 = false;
                        } catch (Throwable th4) {
                            th = th4;
                            z9 = false;
                        }
                    } catch (Exception e12) {
                        e = e12;
                        z9 = false;
                    } catch (Throwable th5) {
                        th = th5;
                        z9 = false;
                    }
                } catch (Exception e13) {
                    e = e13;
                    z9 = false;
                } catch (Throwable th6) {
                    th = th6;
                    z9 = false;
                }
                expandableDrawable.mNeedsUpdateShaders = z11;
                expandableConstantState.mAnalysisStale = z9;
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                Log.i(expandableDrawable.TAG, "performColorAnalysis: took " + jNanoTime2 + "ns");
            } catch (Throwable th7) {
                throw th7;
            }
        }
    }

    private void requestReanalysis() {
        ExpandableConstantState expandableConstantState = this.mState;
        synchronized (expandableConstantState) {
            expandableConstantState.mAnalysisStale = true;
        }
        this.mHasLoadedAnalysisData = false;
        invalidateColorAnalysis();
        invalidateSelf();
    }

    private void updateBlurredBitmapShader(Drawable drawable) {
        if (this.mState.getExpandTuneData(0).getBlurRadius() <= 0.0f || !RENDER_NODE_BLUR_SUPPORTED) {
            this.mBlurredBitmapShader = null;
            this.mState.mBlurredBitmap = null;
            return;
        }
        try {
            Bitmap blurredBitmap = getBlurredBitmap(drawable);
            if (blurredBitmap == null) {
                Log.w(this.TAG, "updateBitmapShader: null bitmap ");
            } else {
                updateBlurredBitmapShader(blurredBitmap);
            }
        } catch (Exception e2) {
            Log.w(this.TAG, "updateBitmapShader: Failed to apply HardwareRenderer blur, using original bitmap: " + e2.getMessage());
        }
    }

    private void updateBlurredBitmapShaderMatrix(Matrix matrix) {
        Rect bounds = getBounds();
        int i11 = this.mBlurredBitmapWidth;
        int i12 = this.mBlurredBitmapHeight;
        float fWidth = bounds.width() / i11;
        float fHeight = bounds.height() / i12;
        this.mBlurredBitmapShaderMatrix.reset();
        this.mBlurredBitmapShaderMatrix.postScale(fWidth, fHeight);
        this.mBlurredBitmapShaderMatrix.postTranslate(bounds.left, bounds.top);
        this.mBlurredBitmapShaderMatrix.postConcat(matrix);
        BitmapShader bitmapShader = this.mBlurredBitmapShader;
        if (bitmapShader != null) {
            bitmapShader.setLocalMatrix(this.mBlurredBitmapShaderMatrix);
        }
    }

    public static ExpandableDrawable wrap(Drawable drawable) {
        return drawable instanceof ExpandableDrawable ? (ExpandableDrawable) drawable : new ExpandableDrawable(drawable);
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        return originalDrawable != null && originalDrawable.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.clearColorFilter();
            invalidateSelf();
        }
    }

    public void clearGradientCaches() {
        invalidateGradientCaches();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) throws Throwable {
        if (canvas.isHardwareAccelerated() || !RENDER_NODE_BLUR_SUPPORTED) {
            drawInner(canvas);
        } else {
            drawHWInner(canvas);
        }
    }

    public Bitmap getBitmap(int i11, int i12, Matrix matrix) throws Throwable {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (matrix != null) {
            canvas.setMatrix(matrix);
        }
        copyForDrawing().draw(canvas);
        return bitmapCreateBitmap;
    }

    public float getBitmapShaderScale() {
        return this.mState.getExpandTuneData(0).getBitmapShaderScale();
    }

    public float getBlurRadius() {
        return this.mState.getExpandTuneData(0).getBlurRadius();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            return originalDrawable.getChangingConfigurations();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            return originalDrawable.getColorFilter();
        }
        return null;
    }

    public String getCompressedAnalysisData() {
        return this.mState.getEdgeAnalysisData();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        ExpandableConstantState expandableConstantState = this.mState;
        Drawable originalDrawable = expandableConstantState.getOriginalDrawable();
        if (originalDrawable == null || originalDrawable.getConstantState() != null) {
            return expandableConstantState;
        }
        return null;
    }

    public Drawable getDrawable() {
        return this.mState.getOriginalDrawable();
    }

    public float getEdgeAnalysisRatio(int i11) {
        return this.mState.getExpandTuneData(i11).getEdgeAnalysisRatio();
    }

    public float getGradientAnalysisRatio(int i11) {
        return this.mState.getExpandTuneData(i11).getGradientAnalysisRatio();
    }

    public int getGradientSampleCount(int i11) {
        return this.mState.getExpandTuneData(i11).getGradientSampleCount();
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            return originalDrawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            return originalDrawable.getIntrinsicWidth();
        }
        return -1;
    }

    public float getMaxOutpaintingTransitionDepth(int i11) {
        return this.mState.getExpandTuneData(i11).getMaxOutpaintingTransitionDepth();
    }

    public float getMaxOverlapRatio() {
        return this.mState.mExpandTuneData[0].getOverlapDepthRatioMax();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            return originalDrawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public Insets getOpticalInsets() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        return originalDrawable != null ? originalDrawable.getOpticalInsets() : Insets.NONE;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.getOutline(outline);
        }
    }

    public float getOutpaintingAlphaCurve(int i11) {
        return this.mState.getExpandTuneData(i11).getOutpaintingAlphaCurve();
    }

    public float getOverlapAlphaCurve(int i11) {
        return this.mState.getExpandTuneData(i11).getOverlapAlphaCurve();
    }

    public float getOverlapDepthMax(int i11) {
        return this.mState.getExpandTuneData(i11).getOverlapDepthRatioMax();
    }

    public float getOverlapDepthRatio(int i11) {
        return this.mState.getExpandTuneData(i11).getOverlapDepthRatio();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        return originalDrawable != null && originalDrawable.getPadding(rect);
    }

    public float getSampleLGap(int i11) {
        return this.mState.getExpandTuneData(i11).getSampleLGap();
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        return originalDrawable != null ? originalDrawable.getState() : new int[0];
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            return originalDrawable.getTransparentRegion();
        }
        return null;
    }

    public ExpandTuneData getTuneData(int i11) {
        this.mNeedsColorAnalysis = true;
        return this.mState.getExpandTuneData(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        return originalDrawable != null && originalDrawable.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isFilterBitmap() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        return originalDrawable != null && originalDrawable.isFilterBitmap();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        return originalDrawable != null && originalDrawable.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.jumpToCurrentState();
        }
    }

    public void loadDebugTuneData(Context context) {
        for (int i11 = 0; i11 < 4; i11++) {
            this.mState.mExpandTuneData[i11].loadDebugValues(context);
        }
        requestReanalysis();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        ExpandableConstantState expandableConstantState;
        if (this.mMutated || super.mutate() != this) {
            return this;
        }
        ExpandableConstantState expandableConstantState2 = this.mState;
        synchronized (expandableConstantState2) {
            expandableConstantState = new ExpandableConstantState(expandableConstantState2);
        }
        Drawable originalDrawable = expandableConstantState2.getOriginalDrawable();
        Drawable originalDrawable2 = expandableConstantState.getOriginalDrawable();
        if (originalDrawable != null && originalDrawable2 != null && originalDrawable != originalDrawable2) {
            originalDrawable2.setBounds(getBounds());
            originalDrawable2.setState(originalDrawable.getState());
            originalDrawable2.setVisible(originalDrawable.isVisible(), false);
        }
        this.mState = expandableConstantState;
        this.mMutated = true;
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.mImageBoundsInView.set(rect);
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setBounds(rect);
        }
        invalidateGradientCaches();
        int i11 = this.mAnalysisFailCount;
        if (i11 <= 0 || i11 > 3 || rect.isEmpty()) {
            return;
        }
        invalidateColorAnalysis();
    }

    public void resetTuneDataToDefaults() {
        for (int i11 = 0; i11 < 4; i11++) {
            this.mState.mExpandTuneData[i11].resetToDefaults();
        }
        requestReanalysis();
    }

    public void saveDebugTuneData(Context context) {
        for (int i11 = 0; i11 < 4; i11++) {
            this.mState.mExpandTuneData[i11].saveDebugValues(context);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z9) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setAutoMirrored(z9);
        }
    }

    public void setBitmapShaderScale(float f11) {
        boolean bitmapShaderScale = false;
        for (int i11 = 0; i11 < 4; i11++) {
            bitmapShaderScale |= this.mState.getExpandTuneData(i11).setBitmapShaderScale(f11);
        }
        if (bitmapShaderScale) {
            requestReanalysis();
        }
    }

    public void setBlurRadius(float f11) {
        boolean blurRadius = false;
        for (int i11 = 0; i11 < 4; i11++) {
            blurRadius |= this.mState.getExpandTuneData(i11).setBlurRadius(f11);
        }
        if (blurRadius) {
            requestReanalysis();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i11) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setChangingConfigurations(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }

    public void setDrawable(Drawable drawable) {
        if (drawable != this.mState.getOriginalDrawable()) {
            ExpandableConstantState expandableConstantState = this.mState;
            synchronized (expandableConstantState) {
                expandableConstantState.setOriginalDrawable(drawable);
            }
            this.mHasLoadedAnalysisData = false;
            this.mAnalysisFailCount = 0;
            invalidateColorAnalysis();
            invalidateGradientCaches();
            invalidateSelf();
        }
    }

    public void setEdgeAnalysisRatio(int i11, float f11) {
        if (this.mState.getExpandTuneData(i11).setEdgeAnalysisRatio(f11)) {
            requestReanalysis();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z9) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setFilterBitmap(z9);
            invalidateSelf();
        }
    }

    public void setGradientAnalysisRatio(int i11, float f11) {
        if (this.mState.getExpandTuneData(i11).setGradientAnalysisRatio(f11)) {
            requestReanalysis();
        }
    }

    public void setGradientSampleCount(int i11, int i12) {
        if (this.mState.getExpandTuneData(i11).setGradientSampleCount(i12)) {
            requestReanalysis();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f11, float f12) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setHotspot(f11, f12);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i11, int i12, int i13, int i14) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setHotspotBounds(i11, i12, i13, i14);
        }
    }

    public void setMaxOutpaintingTransitionDepth(int i11, float f11) {
        this.mState.getExpandTuneData(i11).setMaxOutpaintingTransitionDepth(f11);
        invalidateSelf();
    }

    public void setOutpaintingAlphaCurve(int i11, float f11) {
        this.mState.getExpandTuneData(i11).setOutpaintingAlphaCurve(f11);
        invalidateSelf();
    }

    public void setOverlapAlphaCurve(int i11, float f11) {
        this.mState.getExpandTuneData(i11).setOverlapAlphaCurve(f11);
        invalidateSelf();
    }

    public void setOverlapDepthMax(int i11, float f11) {
        this.mState.getExpandTuneData(i11).setOverlapDepthMax(f11);
        invalidateSelf();
    }

    public void setOverlapDepthRatio(int i11, float f11) {
        this.mState.getExpandTuneData(i11).setOverlapDepthRatio(f11);
        invalidateSelf();
    }

    public void setSampleLGap(int i11, float f11) {
        if (this.mState.getExpandTuneData(i11).setSampleLGap(f11)) {
            requestReanalysis();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            return originalDrawable.setState(iArr);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i11) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setTint(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintBlendMode(BlendMode blendMode) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setTintBlendMode(blendMode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setTintList(colorStateList);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setTintMode(mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z9, boolean z11) {
        boolean visible = super.setVisible(z9, z11);
        Drawable originalDrawable = this.mState.getOriginalDrawable();
        if (originalDrawable != null) {
            originalDrawable.setVisible(z9, z11);
        }
        return visible;
    }

    public ExpandableDrawable(Drawable drawable) {
        this.TAG = "ExpandableDrawable" + hashCode();
        this.mMutated = false;
        this.mImageBoundsInView = new RectF();
        this.mCanvasWidth = 0;
        this.mCanvasHeight = 0;
        this.mDebugPaint = new Paint(3);
        this.mHasLoadedAnalysisData = false;
        this.mNeedsColorAnalysis = true;
        this.mNeedsUpdateShaders = true;
        this.mIsAnalyzing = false;
        this.mAnalysisFailCount = 0;
        this.mGradientAnalysisRectFs = null;
        this.mAreaAnalysisRectFs = null;
        this.mOutpaintingRectFs = null;
        this.mBlendRectFs = null;
        this.mOverlapDepthMaxRectFs = null;
        this.mGradientCaches = new ExpandDrawInfo[4];
        this.mBlurredBitmapShaderMatrix = new Matrix();
        this.mBlurredBitmapWidth = 1;
        this.mBlurredBitmapHeight = 1;
        this.mTempOutpaintingRectF = new RectF();
        this.mTempOverlapRectF = new RectF();
        this.mTempOutpaintingShaderRectF = new RectF();
        this.mTempBoundsRectF = new RectF();
        this.mState = new ExpandableConstantState(drawable);
        init();
        setBounds(drawable.getBounds());
        performColorAnalysis(drawable);
    }

    private void updateBlurredBitmapShader(Bitmap bitmap) {
        try {
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
            bitmapShader.setFilterMode(2);
            bitmapShader.setMaxAnisotropy(4);
            bitmapShader.setLocalMatrix(this.mBlurredBitmapShaderMatrix);
            this.mBlurredBitmapShader = bitmapShader;
            this.mBlurredBitmapWidth = bitmap.getWidth();
            this.mBlurredBitmapHeight = bitmap.getHeight();
            this.mState.mBlurredBitmap = bitmap;
        } catch (Exception e2) {
            this.mBlurredBitmapShader = null;
            this.mState.mBlurredBitmap = null;
            Log.w(this.TAG, "updateBitmapShader: Failed to apply HardwareRenderer blur, using original bitmap: " + e2.getMessage());
        }
    }

    public ExpandableDrawable(Drawable drawable, ExpandAnalysisData expandAnalysisData) {
        this.TAG = "ExpandableDrawable" + hashCode();
        int i11 = 0;
        this.mMutated = false;
        this.mImageBoundsInView = new RectF();
        this.mCanvasWidth = 0;
        this.mCanvasHeight = 0;
        this.mDebugPaint = new Paint(3);
        this.mHasLoadedAnalysisData = false;
        this.mNeedsColorAnalysis = true;
        this.mNeedsUpdateShaders = true;
        this.mIsAnalyzing = false;
        this.mAnalysisFailCount = 0;
        this.mGradientAnalysisRectFs = null;
        this.mAreaAnalysisRectFs = null;
        this.mOutpaintingRectFs = null;
        this.mBlendRectFs = null;
        this.mOverlapDepthMaxRectFs = null;
        this.mGradientCaches = new ExpandDrawInfo[4];
        this.mBlurredBitmapShaderMatrix = new Matrix();
        this.mBlurredBitmapWidth = 1;
        this.mBlurredBitmapHeight = 1;
        this.mTempOutpaintingRectF = new RectF();
        this.mTempOverlapRectF = new RectF();
        this.mTempOutpaintingShaderRectF = new RectF();
        this.mTempBoundsRectF = new RectF();
        init();
        boolean z9 = expandAnalysisData != null && expandAnalysisData.isValid();
        this.mState = z9 ? new ExpandableConstantState(drawable, expandAnalysisData, i11) : new ExpandableConstantState(drawable);
        setBounds(drawable.getBounds());
        if (z9) {
            Rect rectApplyAnalysisBounds = applyAnalysisBounds(drawable);
            updateBlurredBitmapShader(drawable);
            if (rectApplyAnalysisBounds != null) {
                drawable.setBounds(rectApplyAnalysisBounds);
            }
            this.mHasLoadedAnalysisData = true;
            return;
        }
        performColorAnalysis(drawable);
        if (expandAnalysisData != null) {
            ExpandEdgeColorInfo[] allEdgeColorInfos = this.mState.getExpandAnalysisData().getAllEdgeColorInfos();
            ExpandEdgeColorInfo[] allEdgeColorInfos2 = expandAnalysisData.getAllEdgeColorInfos();
            while (i11 < 4) {
                ExpandTuneData expandTuneData = this.mState.getExpandTuneData(i11);
                ExpandEdgeColorInfo expandEdgeColorInfo = allEdgeColorInfos2[i11];
                ExpandEdgeColorInfo expandEdgeColorInfo2 = allEdgeColorInfos[i11];
                if (expandEdgeColorInfo.isValid()) {
                    expandEdgeColorInfo2.copyFrom(expandEdgeColorInfo);
                    expandEdgeColorInfo2.updateConvergentColors((float) Math.max(Math.sqrt(expandTuneData.getSampleLGap()), 4.0d));
                    this.mHasLoadedAnalysisData = true;
                    Log.i(this.TAG, "ExpandableDrawable: copy loadedEdgeColorInfo[" + i11 + "]:" + expandEdgeColorInfo);
                }
                i11++;
            }
        }
    }

    private ExpandableDrawable(ExpandableConstantState expandableConstantState) {
        this.TAG = "ExpandableDrawable" + hashCode();
        this.mMutated = false;
        this.mImageBoundsInView = new RectF();
        this.mCanvasWidth = 0;
        this.mCanvasHeight = 0;
        this.mDebugPaint = new Paint(3);
        this.mHasLoadedAnalysisData = false;
        this.mNeedsColorAnalysis = true;
        this.mNeedsUpdateShaders = true;
        this.mIsAnalyzing = false;
        this.mAnalysisFailCount = 0;
        this.mGradientAnalysisRectFs = null;
        this.mAreaAnalysisRectFs = null;
        this.mOutpaintingRectFs = null;
        this.mBlendRectFs = null;
        this.mOverlapDepthMaxRectFs = null;
        this.mGradientCaches = new ExpandDrawInfo[4];
        this.mBlurredBitmapShaderMatrix = new Matrix();
        this.mBlurredBitmapWidth = 1;
        this.mBlurredBitmapHeight = 1;
        this.mTempOutpaintingRectF = new RectF();
        this.mTempOverlapRectF = new RectF();
        this.mTempOutpaintingShaderRectF = new RectF();
        this.mTempBoundsRectF = new RectF();
        this.mState = expandableConstantState;
        init();
        if (!expandableConstantState.mAnalysisStale && expandableConstantState.getExpandAnalysisData().isValid()) {
            Bitmap bitmap = expandableConstantState.mBlurredBitmap;
            if (RENDER_NODE_BLUR_SUPPORTED && bitmap != null && expandableConstantState.getExpandTuneData(0).getBlurRadius() > 0.0f) {
                updateBlurredBitmapShader(bitmap);
            } else {
                Drawable originalDrawable = expandableConstantState.getOriginalDrawable();
                if (originalDrawable != null) {
                    Rect rectApplyAnalysisBounds = applyAnalysisBounds(originalDrawable);
                    updateBlurredBitmapShader(originalDrawable);
                    if (rectApplyAnalysisBounds != null) {
                        originalDrawable.setBounds(rectApplyAnalysisBounds);
                    }
                }
            }
            this.mHasLoadedAnalysisData = true;
            this.mNeedsColorAnalysis = false;
            return;
        }
        performColorAnalysis(this.mState.mOriginalDrawable);
    }
}
