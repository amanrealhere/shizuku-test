package com.samsung.android.spen.pen;

import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0014\n\u0002\b\u0011\n\u0002\u0010\u0015\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\b\u0010\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010a\u001a\u00020bH\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001a\u0010\u001f\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0013\"\u0004\b!\u0010\u0015R\u001a\u0010\"\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR\u001a\u0010%\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0013\"\u0004\b'\u0010\u0015R\u001a\u0010(\u001a\u00020)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u00020)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R\u001a\u0010/\u001a\u00020)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010*\"\u0004\b0\u0010,R\u001a\u00101\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\r\"\u0004\b3\u0010\u000fR\u001a\u00104\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0013\"\u0004\b6\u0010\u0015R\u001a\u00107\u001a\u000208X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010=\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0013\"\u0004\b?\u0010\u0015R\u001a\u0010@\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0013\"\u0004\bB\u0010\u0015R\u001a\u0010C\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0013\"\u0004\bE\u0010\u0015R\u001a\u0010F\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0013\"\u0004\bH\u0010\u0015R\u001a\u0010I\u001a\u00020JX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001a\u0010O\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0013\"\u0004\bQ\u0010\u0015R\u001a\u0010R\u001a\u00020\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010\r\"\u0004\bT\u0010\u000fR\u001a\u0010U\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010\u0013\"\u0004\bW\u0010\u0015R\u001a\u0010X\u001a\u00020)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010*\"\u0004\bY\u0010,R\u001a\u0010Z\u001a\u00020\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u0007\"\u0004\b\\\u0010\tR\u001a\u0010]\u001a\u00020)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010*\"\u0004\b^\u0010,R\u001a\u0010_\u001a\u00020)X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b_\u0010*\"\u0004\b`\u0010,¨\u0006c"}, m14256d2 = {"Lcom/samsung/android/spen/pen/LocalSpenSettingPenInfoImpl;", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", CaptureRoutineContract.Tool.PARAM_SIZE, "", "getSize", "()F", "setSize", "(F)V", WiggleAnimationConfig.KEY_COLORINT, "", "getColor", "()I", "setColor", "(I)V", "colorType", "getColorType", "setColorType", "sizeLevel", "getSizeLevel", "setSizeLevel", "penSizeCanvasMode", "getPenSizeCanvasMode", "setPenSizeCanvasMode", "particleDensity", "getParticleDensity", "setParticleDensity", "particleSize", "getParticleSize", "setParticleSize", "particleSizeMode", "getParticleSizeMode", "setParticleSizeMode", "isFixedWidth", "", "()Z", "setFixedWidth", "(Z)V", "isFixedOpacity", "setFixedOpacity", "isAutoSizeEnabled", "setAutoSizeEnabled", "fitRatio", "getFitRatio", "setFitRatio", "colorUIInfo", "getColorUIInfo", "setColorUIInfo", "hsv", "", "getHsv", "()[F", "setHsv", "([F)V", "fromLightColor", "getFromLightColor", "setFromLightColor", "toLightColor", "getToLightColor", "setToLightColor", "fromDarkColor", "getFromDarkColor", "setFromDarkColor", "toDarkColor", "getToDarkColor", "setToDarkColor", "gradientColors", "", "getGradientColors", "()[I", "setGradientColors", "([I)V", "lineType", "getLineType", "setLineType", "dashOffset", "getDashOffset", "setDashOffset", "patternId", "getPatternId", "setPatternId", "isStraighten", "setStraighten", "advancedSetting", "getAdvancedSetting", "setAdvancedSetting", "isCurvable", "setCurvable", "isEraserEnabled", "setEraserEnabled", "getRawObject", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class LocalSpenSettingPenInfoImpl implements ICoreSpenSettingPenInfo {
    private int color;
    private int colorType;
    private int colorUIInfo;
    private float dashOffset;
    private float fitRatio;
    private int fromDarkColor;
    private int fromLightColor;
    private boolean isAutoSizeEnabled;
    private boolean isEraserEnabled;
    private boolean isFixedOpacity;
    private boolean isFixedWidth;
    private boolean isStraighten;
    private int lineType;
    private int particleDensity;
    private float particleSize;
    private int particleSizeMode;
    private int patternId;
    private float size;
    private int sizeLevel;
    private int toDarkColor;
    private int toLightColor;
    private String name = "";
    private int penSizeCanvasMode = 1;
    private float[] hsv = {0.0f, 0.0f, 0.0f};
    private int[] gradientColors = new int[0];
    private String advancedSetting = "";
    private boolean isCurvable = true;

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public String getAdvancedSetting() {
        return this.advancedSetting;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getColor() {
        return this.color;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getColorType() {
        return this.colorType;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getColorUIInfo() {
        return this.colorUIInfo;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public float getDashOffset() {
        return this.dashOffset;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public float getFitRatio() {
        return this.fitRatio;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getFromDarkColor() {
        return this.fromDarkColor;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getFromLightColor() {
        return this.fromLightColor;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int[] getGradientColors() {
        return this.gradientColors;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public float[] getHsv() {
        return this.hsv;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getLineType() {
        return this.lineType;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public String getName() {
        return this.name;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getParticleDensity() {
        return this.particleDensity;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public float getParticleSize() {
        return this.particleSize;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getParticleSizeMode() {
        return this.particleSizeMode;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getPatternId() {
        return this.patternId;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getPenSizeCanvasMode() {
        return this.penSizeCanvasMode;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public Object getRawObject() {
        return this;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public float getSize() {
        return this.size;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getSizeLevel() {
        return this.sizeLevel;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getToDarkColor() {
        return this.toDarkColor;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public int getToLightColor() {
        return this.toLightColor;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    /* JADX INFO: renamed from: isAutoSizeEnabled, reason: from getter */
    public boolean getIsAutoSizeEnabled() {
        return this.isAutoSizeEnabled;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    /* JADX INFO: renamed from: isCurvable, reason: from getter */
    public boolean getIsCurvable() {
        return this.isCurvable;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    /* JADX INFO: renamed from: isEraserEnabled, reason: from getter */
    public boolean getIsEraserEnabled() {
        return this.isEraserEnabled;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    /* JADX INFO: renamed from: isFixedOpacity, reason: from getter */
    public boolean getIsFixedOpacity() {
        return this.isFixedOpacity;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    /* JADX INFO: renamed from: isFixedWidth, reason: from getter */
    public boolean getIsFixedWidth() {
        return this.isFixedWidth;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    /* JADX INFO: renamed from: isStraighten, reason: from getter */
    public boolean getIsStraighten() {
        return this.isStraighten;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setAdvancedSetting(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.advancedSetting = str;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setAutoSizeEnabled(boolean z9) {
        this.isAutoSizeEnabled = z9;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setColor(int i11) {
        this.color = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setColorType(int i11) {
        this.colorType = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setColorUIInfo(int i11) {
        this.colorUIInfo = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setCurvable(boolean z9) {
        this.isCurvable = z9;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setDashOffset(float f11) {
        this.dashOffset = f11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setEraserEnabled(boolean z9) {
        this.isEraserEnabled = z9;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setFitRatio(float f11) {
        this.fitRatio = f11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setFixedOpacity(boolean z9) {
        this.isFixedOpacity = z9;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setFixedWidth(boolean z9) {
        this.isFixedWidth = z9;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setFromDarkColor(int i11) {
        this.fromDarkColor = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setFromLightColor(int i11) {
        this.fromLightColor = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setGradientColors(int[] iArr) {
        AbstractC6405j.m14278f(iArr, "<set-?>");
        this.gradientColors = iArr;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setHsv(float[] fArr) {
        AbstractC6405j.m14278f(fArr, "<set-?>");
        this.hsv = fArr;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setLineType(int i11) {
        this.lineType = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setName(String str) {
        AbstractC6405j.m14278f(str, "<set-?>");
        this.name = str;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setParticleDensity(int i11) {
        this.particleDensity = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setParticleSize(float f11) {
        this.particleSize = f11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setParticleSizeMode(int i11) {
        this.particleSizeMode = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setPatternId(int i11) {
        this.patternId = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setPenSizeCanvasMode(int i11) {
        this.penSizeCanvasMode = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setSize(float f11) {
        this.size = f11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setSizeLevel(int i11) {
        this.sizeLevel = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setStraighten(boolean z9) {
        this.isStraighten = z9;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setToDarkColor(int i11) {
        this.toDarkColor = i11;
    }

    @Override // com.samsung.android.spen.pen.ICoreSpenSettingPenInfo
    public void setToLightColor(int i11) {
        this.toLightColor = i11;
    }
}
