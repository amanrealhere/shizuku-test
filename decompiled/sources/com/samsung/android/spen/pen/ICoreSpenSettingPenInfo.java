package com.samsung.android.spen.pen;

import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0014\n\u0002\b\u0011\n\u0002\u0010\u0015\n\u0002\b\u0018\bf\u0018\u00002\u00020\u0001J\b\u0010_\u001a\u00020\u0001H&R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u0018\u0010\u0017\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u0018\u0010\u001a\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u0018\u0010\u001d\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\u0018\u0010 \u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b!\u0010\u000b\"\u0004\b\"\u0010\rR\u0018\u0010#\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u0018\u0010&\u001a\u00020'X¦\u000e¢\u0006\f\u001a\u0004\b&\u0010(\"\u0004\b)\u0010*R\u0018\u0010+\u001a\u00020'X¦\u000e¢\u0006\f\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R\u0018\u0010-\u001a\u00020'X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u0018\u0010/\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b0\u0010\u000b\"\u0004\b1\u0010\rR\u0018\u00102\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b3\u0010\u0011\"\u0004\b4\u0010\u0013R\u0018\u00105\u001a\u000206X¦\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0018\u0010;\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b<\u0010\u0011\"\u0004\b=\u0010\u0013R\u0018\u0010>\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\b?\u0010\u0011\"\u0004\b@\u0010\u0013R\u0018\u0010A\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\bB\u0010\u0011\"\u0004\bC\u0010\u0013R\u0018\u0010D\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\bE\u0010\u0011\"\u0004\bF\u0010\u0013R\u0018\u0010G\u001a\u00020HX¦\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0018\u0010M\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\bN\u0010\u0011\"\u0004\bO\u0010\u0013R\u0018\u0010P\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\bQ\u0010\u000b\"\u0004\bR\u0010\rR\u0018\u0010S\u001a\u00020\u000fX¦\u000e¢\u0006\f\u001a\u0004\bT\u0010\u0011\"\u0004\bU\u0010\u0013R\u0018\u0010V\u001a\u00020'X¦\u000e¢\u0006\f\u001a\u0004\bV\u0010(\"\u0004\bW\u0010*R\u0018\u0010X\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\bY\u0010\u0005\"\u0004\bZ\u0010\u0007R\u0018\u0010[\u001a\u00020'X¦\u000e¢\u0006\f\u001a\u0004\b[\u0010(\"\u0004\b\\\u0010*R\u0018\u0010]\u001a\u00020'X¦\u000e¢\u0006\f\u001a\u0004\b]\u0010(\"\u0004\b^\u0010*¨\u0006`"}, m14256d2 = {"Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", CaptureRoutineContract.Tool.PARAM_SIZE, "", "getSize", "()F", "setSize", "(F)V", WiggleAnimationConfig.KEY_COLORINT, "", "getColor", "()I", "setColor", "(I)V", "colorType", "getColorType", "setColorType", "sizeLevel", "getSizeLevel", "setSizeLevel", "penSizeCanvasMode", "getPenSizeCanvasMode", "setPenSizeCanvasMode", "particleDensity", "getParticleDensity", "setParticleDensity", "particleSize", "getParticleSize", "setParticleSize", "particleSizeMode", "getParticleSizeMode", "setParticleSizeMode", "isFixedWidth", "", "()Z", "setFixedWidth", "(Z)V", "isFixedOpacity", "setFixedOpacity", "isAutoSizeEnabled", "setAutoSizeEnabled", "fitRatio", "getFitRatio", "setFitRatio", "colorUIInfo", "getColorUIInfo", "setColorUIInfo", "hsv", "", "getHsv", "()[F", "setHsv", "([F)V", "fromLightColor", "getFromLightColor", "setFromLightColor", "toLightColor", "getToLightColor", "setToLightColor", "fromDarkColor", "getFromDarkColor", "setFromDarkColor", "toDarkColor", "getToDarkColor", "setToDarkColor", "gradientColors", "", "getGradientColors", "()[I", "setGradientColors", "([I)V", "lineType", "getLineType", "setLineType", "dashOffset", "getDashOffset", "setDashOffset", "patternId", "getPatternId", "setPatternId", "isStraighten", "setStraighten", "advancedSetting", "getAdvancedSetting", "setAdvancedSetting", "isCurvable", "setCurvable", "isEraserEnabled", "setEraserEnabled", "getRawObject", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ICoreSpenSettingPenInfo {
    String getAdvancedSetting();

    int getColor();

    int getColorType();

    int getColorUIInfo();

    float getDashOffset();

    float getFitRatio();

    int getFromDarkColor();

    int getFromLightColor();

    int[] getGradientColors();

    float[] getHsv();

    int getLineType();

    String getName();

    int getParticleDensity();

    float getParticleSize();

    int getParticleSizeMode();

    int getPatternId();

    int getPenSizeCanvasMode();

    Object getRawObject();

    float getSize();

    int getSizeLevel();

    int getToDarkColor();

    int getToLightColor();

    boolean isAutoSizeEnabled();

    boolean isCurvable();

    boolean isEraserEnabled();

    boolean isFixedOpacity();

    boolean isFixedWidth();

    boolean isStraighten();

    void setAdvancedSetting(String str);

    void setAutoSizeEnabled(boolean z9);

    void setColor(int i11);

    void setColorType(int i11);

    void setColorUIInfo(int i11);

    void setCurvable(boolean z9);

    void setDashOffset(float f11);

    void setEraserEnabled(boolean z9);

    void setFitRatio(float f11);

    void setFixedOpacity(boolean z9);

    void setFixedWidth(boolean z9);

    void setFromDarkColor(int i11);

    void setFromLightColor(int i11);

    void setGradientColors(int[] iArr);

    void setHsv(float[] fArr);

    void setLineType(int i11);

    void setName(String str);

    void setParticleDensity(int i11);

    void setParticleSize(float f11);

    void setParticleSizeMode(int i11);

    void setPatternId(int i11);

    void setPenSizeCanvasMode(int i11);

    void setSize(float f11);

    void setSizeLevel(int i11);

    void setStraighten(boolean z9);

    void setToDarkColor(int i11);

    void setToLightColor(int i11);
}
