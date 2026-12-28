package com.samsung.android.sesl.extendImage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.view.animation.PathInterpolator;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
class ExpandTuneData {
    private float mBitmapShaderScale;
    private float mBlurRadius;
    private final int mDirection;
    private float mEdgeAnalysisRatio;
    private float mGradientAnalysisRatio;
    private int mGradientSampleCount;
    private final boolean mIsVertical;
    private float mMaxOutpaintingTransitionDepth;
    boolean mNeedInvalidate;
    private float mOutpaintingAlphaCurve;
    private PathInterpolator mOutpaintingPathInterpolator;
    private float mOverlapAlphaCurve;
    private float mOverlapDepthMax;
    private float mOverlapDepthRatio;
    private PathInterpolator mOverlapPathInterpolator;
    private float mSampleLGap;

    public ExpandTuneData(ExpandTuneData expandTuneData) {
        this.mEdgeAnalysisRatio = 0.02f;
        this.mGradientAnalysisRatio = 0.01f;
        this.mGradientSampleCount = 16;
        this.mOutpaintingAlphaCurve = 0.2f;
        this.mOverlapAlphaCurve = 0.8f;
        this.mOverlapDepthRatio = 0.3f;
        this.mOverlapDepthMax = 0.16f;
        this.mSampleLGap = 7.0f;
        this.mMaxOutpaintingTransitionDepth = 0.15f;
        this.mBlurRadius = 20.0f;
        this.mBitmapShaderScale = 0.5f;
        this.mNeedInvalidate = false;
        if (expandTuneData == null) {
            this.mDirection = 0;
            this.mIsVertical = false;
            return;
        }
        this.mDirection = expandTuneData.mDirection;
        this.mIsVertical = expandTuneData.mIsVertical;
        this.mEdgeAnalysisRatio = expandTuneData.mEdgeAnalysisRatio;
        this.mGradientAnalysisRatio = expandTuneData.mGradientAnalysisRatio;
        this.mGradientSampleCount = expandTuneData.mGradientSampleCount;
        this.mOutpaintingAlphaCurve = expandTuneData.mOutpaintingAlphaCurve;
        this.mOverlapAlphaCurve = expandTuneData.mOverlapAlphaCurve;
        this.mOverlapDepthRatio = expandTuneData.mOverlapDepthRatio;
        this.mOverlapDepthMax = expandTuneData.mOverlapDepthMax;
        this.mSampleLGap = expandTuneData.mSampleLGap;
        this.mMaxOutpaintingTransitionDepth = expandTuneData.mMaxOutpaintingTransitionDepth;
        this.mBlurRadius = expandTuneData.mBlurRadius;
        this.mBitmapShaderScale = expandTuneData.mBitmapShaderScale;
        this.mOutpaintingPathInterpolator = expandTuneData.mOutpaintingPathInterpolator;
        this.mOverlapPathInterpolator = expandTuneData.mOverlapPathInterpolator;
        this.mNeedInvalidate = expandTuneData.mNeedInvalidate;
    }

    private static float getDefaultFloatValue(String str, boolean z9) {
        str.getClass();
        switch (str) {
            case "edge_analysis_ratio":
                return 0.02f;
            case "bitmap_shader_scale":
                return 0.5f;
            case "overlap_alpha_curve":
                return z9 ? 0.8f : 1.0f;
            case "gradient_analysis_ratio":
                return 0.01f;
            case "outpainting_alpha_curve":
                return z9 ? 0.2f : 0.1f;
            case "sample_l_gap":
                return z9 ? 7.0f : 100.0f;
            case "overlap_depth_max":
                return 0.16f;
            case "overlap_depth_ratio":
                return 0.3f;
            case "max_outpainting_transition_depth":
                return z9 ? 0.15f : 0.06f;
            case "blur_radius":
                return 20.0f;
            default:
                Log.e("ExpandTuneData", "getDefaultFloatValue: unknown type " + str + " isvertical: " + z9);
                return 0.0f;
        }
    }

    private static int getDefaultIntValue(String str, boolean z9) {
        str.getClass();
        if (str.equals(ExpandTuneConstant.KEY_GRADIENT_SAMPLE_COUNT)) {
            return z9 ? 16 : 100;
        }
        Log.e("ExpandTuneData", "getDefaultIntValue: unknown type " + str + " isvertical: " + z9);
        return 0;
    }

    private static String getKey(String str, int i11) {
        return str + i11;
    }

    public float getBitmapShaderScale() {
        return this.mBitmapShaderScale;
    }

    public float getBlurRadius() {
        return this.mBlurRadius;
    }

    public int getDirection() {
        return this.mDirection;
    }

    public float getEdgeAnalysisRatio() {
        return this.mEdgeAnalysisRatio;
    }

    public float getGradientAnalysisRatio() {
        return this.mGradientAnalysisRatio;
    }

    public int getGradientSampleCount() {
        return this.mGradientSampleCount;
    }

    public float getMaxOutpaintingTransitionDepth() {
        return this.mMaxOutpaintingTransitionDepth;
    }

    public float getOutpaintingAlphaCurve() {
        return this.mOutpaintingAlphaCurve;
    }

    public PathInterpolator getOutpaintingPathInterpolator() {
        if (this.mOutpaintingPathInterpolator == null) {
            float f11 = this.mOutpaintingAlphaCurve;
            this.mOutpaintingPathInterpolator = new PathInterpolator(f11, 0.0f, f11, 1.0f);
        }
        return this.mOutpaintingPathInterpolator;
    }

    public float getOverlapAlphaCurve() {
        return this.mOverlapAlphaCurve;
    }

    public float getOverlapDepthRatio() {
        return this.mOverlapDepthRatio;
    }

    public float getOverlapDepthRatioMax() {
        return this.mOverlapDepthMax;
    }

    public PathInterpolator getOverlapPathInterpolator() {
        if (this.mOverlapPathInterpolator == null) {
            float f11 = this.mOverlapAlphaCurve;
            this.mOverlapPathInterpolator = new PathInterpolator(0.5f, 0.52f - (f11 / 2.0f), 0.5f, (f11 / 2.0f) + 0.48f);
        }
        return this.mOverlapPathInterpolator;
    }

    public float getSampleLGap() {
        return this.mSampleLGap;
    }

    public void loadDebugValues(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(ExpandTuneConstant.DEBUG_PREFS_NAME, 0);
        if (sharedPreferences.contains(getKey(ExpandTuneConstant.KEY_EDGE_ANALYSIS_RATIO, this.mDirection))) {
            this.mEdgeAnalysisRatio = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_EDGE_ANALYSIS_RATIO, this.mDirection), this.mEdgeAnalysisRatio);
            this.mGradientAnalysisRatio = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_GRADIENT_ANALYSIS_RATIO, this.mDirection), this.mGradientAnalysisRatio);
            this.mGradientSampleCount = sharedPreferences.getInt(getKey(ExpandTuneConstant.KEY_GRADIENT_SAMPLE_COUNT, this.mDirection), this.mGradientSampleCount);
            this.mOutpaintingAlphaCurve = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_OUTPAINTING_ALPHA_CURVE, this.mDirection), this.mOutpaintingAlphaCurve);
            this.mOverlapAlphaCurve = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_OVERLAP_ALPHA_CURVE, this.mDirection), this.mOverlapAlphaCurve);
            this.mOverlapDepthRatio = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_OVERLAP_DEPTH_RATIO, this.mDirection), this.mOverlapDepthRatio);
            this.mOverlapDepthMax = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_OVERLAP_DEPTH_MAX, this.mDirection), this.mOverlapDepthMax);
            this.mSampleLGap = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_SAMPLE_L_GAP, this.mDirection), this.mSampleLGap);
            this.mMaxOutpaintingTransitionDepth = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_MAX_OUTPAINTING_TRANSITION_DEPTH, this.mDirection), this.mMaxOutpaintingTransitionDepth);
            this.mBlurRadius = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_BLUR_RADIUS, this.mDirection), this.mBlurRadius);
            this.mBitmapShaderScale = sharedPreferences.getFloat(getKey(ExpandTuneConstant.KEY_BITMAP_SHADER_SCALE, this.mDirection), this.mBitmapShaderScale);
            this.mOutpaintingPathInterpolator = null;
            this.mOverlapPathInterpolator = null;
            this.mNeedInvalidate = true;
        }
    }

    public void resetToDefaults() {
        boolean z9 = this.mIsVertical;
        this.mEdgeAnalysisRatio = getDefaultFloatValue(ExpandTuneConstant.KEY_EDGE_ANALYSIS_RATIO, z9);
        this.mGradientAnalysisRatio = getDefaultFloatValue(ExpandTuneConstant.KEY_GRADIENT_ANALYSIS_RATIO, z9);
        this.mGradientSampleCount = getDefaultIntValue(ExpandTuneConstant.KEY_GRADIENT_SAMPLE_COUNT, z9);
        this.mOutpaintingAlphaCurve = getDefaultFloatValue(ExpandTuneConstant.KEY_OUTPAINTING_ALPHA_CURVE, z9);
        this.mOverlapAlphaCurve = getDefaultFloatValue(ExpandTuneConstant.KEY_OVERLAP_ALPHA_CURVE, z9);
        this.mOverlapDepthRatio = getDefaultFloatValue(ExpandTuneConstant.KEY_OVERLAP_DEPTH_RATIO, z9);
        this.mOverlapDepthMax = getDefaultFloatValue(ExpandTuneConstant.KEY_OVERLAP_DEPTH_MAX, z9);
        this.mSampleLGap = getDefaultFloatValue(ExpandTuneConstant.KEY_SAMPLE_L_GAP, z9);
        this.mMaxOutpaintingTransitionDepth = getDefaultFloatValue(ExpandTuneConstant.KEY_MAX_OUTPAINTING_TRANSITION_DEPTH, z9);
        this.mBlurRadius = getDefaultFloatValue(ExpandTuneConstant.KEY_BLUR_RADIUS, z9);
        this.mBitmapShaderScale = getDefaultFloatValue(ExpandTuneConstant.KEY_BITMAP_SHADER_SCALE, z9);
        this.mOutpaintingPathInterpolator = null;
        this.mOverlapPathInterpolator = null;
        this.mNeedInvalidate = true;
    }

    public void saveDebugValues(Context context) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(ExpandTuneConstant.DEBUG_PREFS_NAME, 0).edit();
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_EDGE_ANALYSIS_RATIO, this.mDirection), this.mEdgeAnalysisRatio);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_GRADIENT_ANALYSIS_RATIO, this.mDirection), this.mGradientAnalysisRatio);
        editorEdit.putInt(getKey(ExpandTuneConstant.KEY_GRADIENT_SAMPLE_COUNT, this.mDirection), this.mGradientSampleCount);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_OUTPAINTING_ALPHA_CURVE, this.mDirection), this.mOutpaintingAlphaCurve);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_OVERLAP_ALPHA_CURVE, this.mDirection), this.mOverlapAlphaCurve);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_OVERLAP_DEPTH_RATIO, this.mDirection), this.mOverlapDepthRatio);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_OVERLAP_DEPTH_MAX, this.mDirection), this.mOverlapDepthMax);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_SAMPLE_L_GAP, this.mDirection), this.mSampleLGap);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_MAX_OUTPAINTING_TRANSITION_DEPTH, this.mDirection), this.mMaxOutpaintingTransitionDepth);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_BLUR_RADIUS, this.mDirection), this.mBlurRadius);
        editorEdit.putFloat(getKey(ExpandTuneConstant.KEY_BITMAP_SHADER_SCALE, this.mDirection), this.mBitmapShaderScale);
        editorEdit.apply();
    }

    public boolean setBitmapShaderScale(float f11) {
        float fMax = Math.max(0.1f, Math.min(1.0f, f11));
        if (fMax == this.mBitmapShaderScale) {
            return false;
        }
        this.mBitmapShaderScale = fMax;
        this.mNeedInvalidate = true;
        return true;
    }

    public boolean setBlurRadius(float f11) {
        float fMax = Math.max(0.0f, Math.min(100.0f, f11));
        if (fMax == this.mBlurRadius) {
            return false;
        }
        this.mBlurRadius = fMax;
        this.mNeedInvalidate = true;
        return true;
    }

    public boolean setEdgeAnalysisRatio(float f11) {
        float fMax = Math.max(0.001f, Math.min(0.5f, f11));
        if (fMax == this.mEdgeAnalysisRatio) {
            return false;
        }
        this.mEdgeAnalysisRatio = fMax;
        this.mNeedInvalidate = true;
        return true;
    }

    public boolean setGradientAnalysisRatio(float f11) {
        float fMax = Math.max(0.001f, Math.min(0.5f, f11));
        if (fMax == this.mGradientAnalysisRatio) {
            return false;
        }
        this.mGradientAnalysisRatio = fMax;
        this.mNeedInvalidate = true;
        return true;
    }

    public boolean setGradientSampleCount(int i11) {
        int iMax = Math.max(2, Math.min(200, i11));
        if (iMax == this.mGradientSampleCount) {
            return false;
        }
        this.mGradientSampleCount = iMax;
        this.mNeedInvalidate = true;
        return true;
    }

    public void setMaxOutpaintingTransitionDepth(float f11) {
        float fMax = Math.max(0.01f, Math.min(1.0f, f11));
        if (fMax != this.mMaxOutpaintingTransitionDepth) {
            this.mMaxOutpaintingTransitionDepth = fMax;
            this.mNeedInvalidate = true;
        }
    }

    public void setOutpaintingAlphaCurve(float f11) {
        float fMax = Math.max(0.1f, Math.min(10.0f, f11));
        if (fMax != this.mOutpaintingAlphaCurve) {
            this.mOutpaintingAlphaCurve = fMax;
            this.mOutpaintingPathInterpolator = null;
            this.mNeedInvalidate = true;
        }
    }

    public void setOverlapAlphaCurve(float f11) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f11));
        if (fMax != this.mOverlapAlphaCurve) {
            this.mOverlapAlphaCurve = fMax;
            this.mOverlapPathInterpolator = null;
            this.mNeedInvalidate = true;
        }
    }

    public void setOverlapDepthMax(float f11) {
        float fMax = Math.max(0.0f, Math.min(0.5f, f11));
        if (fMax != this.mOverlapDepthMax) {
            this.mOverlapDepthMax = fMax;
            this.mNeedInvalidate = true;
        }
    }

    public void setOverlapDepthRatio(float f11) {
        float fMax = Math.max(0.01f, Math.min(0.5f, f11));
        if (fMax != this.mOverlapDepthRatio) {
            this.mOverlapDepthRatio = fMax;
            this.mNeedInvalidate = true;
        }
    }

    public boolean setSampleLGap(float f11) {
        float fMax = Math.max(0.0f, Math.min(100.0f, f11));
        if (fMax == this.mSampleLGap) {
            return false;
        }
        this.mSampleLGap = fMax;
        this.mNeedInvalidate = true;
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ExpandTuneData{needInvalidate");
        sb2.append(this.mNeedInvalidate);
        sb2.append("edgeAnalysisRatio=");
        sb2.append(this.mEdgeAnalysisRatio);
        sb2.append(", gradientAnalysisRatio=");
        sb2.append(this.mGradientAnalysisRatio);
        sb2.append(", gradientSampleCount=");
        sb2.append(this.mGradientSampleCount);
        sb2.append(", outpaintingAlphaCurve=");
        sb2.append(this.mOutpaintingAlphaCurve);
        sb2.append(", overlapAlphaCurve=");
        sb2.append(this.mOverlapAlphaCurve);
        sb2.append(", overlapDepthRatio=");
        sb2.append(this.mOverlapDepthRatio);
        sb2.append(", overlapDepthMax=");
        sb2.append(this.mOverlapDepthMax);
        sb2.append(", sampleLGap=");
        sb2.append(this.mSampleLGap);
        sb2.append(", maxOutpaintingTransitionDepth=");
        sb2.append(this.mMaxOutpaintingTransitionDepth);
        sb2.append(", blurRadius=");
        sb2.append(this.mBlurRadius);
        sb2.append(", bitmapShaderScale=");
        return AbstractC0073a.m165q(sb2, this.mBitmapShaderScale, '}');
    }

    public ExpandTuneData(int i11) {
        this.mEdgeAnalysisRatio = 0.02f;
        this.mGradientAnalysisRatio = 0.01f;
        this.mGradientSampleCount = 16;
        this.mOutpaintingAlphaCurve = 0.2f;
        this.mOverlapAlphaCurve = 0.8f;
        this.mOverlapDepthRatio = 0.3f;
        this.mOverlapDepthMax = 0.16f;
        this.mSampleLGap = 7.0f;
        this.mMaxOutpaintingTransitionDepth = 0.15f;
        this.mBlurRadius = 20.0f;
        this.mBitmapShaderScale = 0.5f;
        this.mNeedInvalidate = false;
        this.mDirection = i11;
        this.mIsVertical = ExpandableDrawable.isVertical(i11);
        resetToDefaults();
    }
}
