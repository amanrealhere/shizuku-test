package com.samsung.android.spen.pen.document;

import android.graphics.PointF;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0003H&J\b\u0010,\u001a\u00020\u0010H&J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0010H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\t\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001fX¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u0004\u0018\u00010\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001dR\u0014\u0010$\u001a\u0004\u0018\u00010\u001bX¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u001dR\u0018\u0010&\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R\u0018\u0010)\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b*\u0010\f\"\u0004\b+\u0010\u000eR\u0018\u0010.\u001a\u00020\nX¦\u000e¢\u0006\f\u001a\u0004\b/\u0010\f\"\u0004\b0\u0010\u000eR\u0018\u00101\u001a\u000202X¦\u000e¢\u0006\f\u001a\u0004\b1\u00103\"\u0004\b4\u00105¨\u00066"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "penName", "", "getPenName", "()Ljava/lang/String;", "setPenName", "", "value", "penSize", "", "getPenSize", "()F", "setPenSize", "(F)V", WiggleAnimationConfig.KEY_COLORINT, "", "getColor", "()I", "setColor", "(I)V", "points", "", "Landroid/graphics/PointF;", "getPoints", "()[Landroid/graphics/PointF;", "pressures", "", "getPressures", "()[F", "timeStamps", "", "getTimeStamps", "()[I", "tilts", "getTilts", "orientations", "getOrientations", "patternIndex", "getPatternIndex", "setPatternIndex", "particleSize", "getParticleSize", "setParticleSize", "getParticleLevel", "setParticleLevel", "patternScale", "getPatternScale", "setPatternScale", "isCurveEnabled", "", "()Z", "setCurveEnabled", "(Z)V", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenObjectStroke extends ISpenObjectBase {
    int getColor();

    float[] getOrientations();

    int getParticleLevel();

    float getParticleSize();

    int getPatternIndex();

    float getPatternScale();

    String getPenName();

    float getPenSize();

    PointF[] getPoints();

    float[] getPressures();

    float[] getTilts();

    int[] getTimeStamps();

    boolean isCurveEnabled();

    void setColor(int i11);

    void setCurveEnabled(boolean z9);

    void setParticleLevel(int value);

    void setParticleSize(float f11);

    void setPatternIndex(int i11);

    void setPatternScale(float f11);

    void setPenName(String value);

    void setPenSize(float f11);
}
