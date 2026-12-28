package com.samsung.android.spen.pen.document;

import android.content.pm.PackageManager;
import android.graphics.PointF;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b \u0018\u0000 B2\u00020\u0001:\u0003@ABB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006B7\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0004\u0010\u0010BS\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0004\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\bJ\u0006\u00107\u001a\u00020#J\u000e\u00108\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b-\u0010.R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b/\u0010,R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b0\u0010,R$\u00101\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020#8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010&\"\u0004\b3\u0010(R$\u00104\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R$\u00109\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001d8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010 \"\u0004\b;\u0010\"R$\u0010<\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006C"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenObjectStroke;", "Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "coreStroke", "Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;)V", "()V", "penName", "", "points", "", "Landroid/graphics/PointF;", "pressures", "", "timeStamps", "", "(Ljava/lang/String;[Landroid/graphics/PointF;[F[I)V", "tilts", "orientations", "isTemplateObject", "", "(Ljava/lang/String;[Landroid/graphics/PointF;[F[I[F[FZ)V", "getCoreStroke", "()Lcom/samsung/android/spen/pen/document/ISpenObjectStroke;", "getPenName", "()Ljava/lang/String;", "setPenName", "", "value", "", "penSize", "getPenSize", "()F", "setPenSize", "(F)V", "", WiggleAnimationConfig.KEY_COLORINT, "getColor", "()I", "setColor", "(I)V", "getPoints", "()[Landroid/graphics/PointF;", "getPressures", "()[F", "getTimeStamps", "()[I", "getTilts", "getOrientations", "patternIndex", "getPatternIndex", "setPatternIndex", "particleSize", "getParticleSize", "setParticleSize", "getParticleLevel", "setParticleLevel", "patternScale", "getPatternScale", "setPatternScale", "isCurveEnabled", "()Z", "setCurveEnabled", "(Z)V", "PenLineType", "PenColorType", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenObjectStroke extends SpenObjectBase {
    public static final int TOOL_TYPE_FINGER = 1;
    public static final int TOOL_TYPE_SPEN = 2;
    private final ISpenObjectStroke coreStroke;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenObjectStroke$PenColorType;", "", "<init>", "(Ljava/lang/String;I)V", "COLOR_TYPE_COLOR", "COLOR_TYPE_GRADIENT", "COLOR_TYPE_PATTERN", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum PenColorType {
        COLOR_TYPE_COLOR,
        COLOR_TYPE_GRADIENT,
        COLOR_TYPE_PATTERN;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenObjectStroke$PenLineType;", "", "<init>", "(Ljava/lang/String;I)V", "CONTINUOUS_LINE", "DASHED_LINE", "DOTTED_LINE", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum PenLineType {
        CONTINUOUS_LINE,
        DASHED_LINE,
        DOTTED_LINE;

        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenObjectStroke(ISpenObjectStroke coreStroke) {
        super(coreStroke);
        AbstractC6405j.m14278f(coreStroke, "coreStroke");
        this.coreStroke = coreStroke;
    }

    public final int getColor() {
        return this.coreStroke.getColor();
    }

    public final ISpenObjectStroke getCoreStroke() {
        return this.coreStroke;
    }

    public final float[] getOrientations() {
        return this.coreStroke.getOrientations();
    }

    public final int getParticleLevel() {
        return this.coreStroke.getParticleLevel();
    }

    public final float getParticleSize() {
        return this.coreStroke.getParticleSize();
    }

    public final int getPatternIndex() {
        return this.coreStroke.getPatternIndex();
    }

    public final float getPatternScale() {
        return this.coreStroke.getPatternScale();
    }

    public final String getPenName() {
        return this.coreStroke.getPenName();
    }

    public final float getPenSize() {
        return this.coreStroke.getPenSize();
    }

    public final PointF[] getPoints() {
        return this.coreStroke.getPoints();
    }

    public final float[] getPressures() {
        return this.coreStroke.getPressures();
    }

    public final float[] getTilts() {
        return this.coreStroke.getTilts();
    }

    public final int[] getTimeStamps() {
        return this.coreStroke.getTimeStamps();
    }

    public final boolean isCurveEnabled() {
        return this.coreStroke.isCurveEnabled();
    }

    public final void setColor(int i11) {
        this.coreStroke.setColor(i11);
    }

    public final void setCurveEnabled(boolean z9) {
        this.coreStroke.setCurveEnabled(z9);
    }

    public final void setParticleLevel(int value) {
        this.coreStroke.setParticleLevel(value);
    }

    public final void setParticleSize(float f11) {
        this.coreStroke.setParticleSize(f11);
    }

    public final void setPatternIndex(int i11) {
        this.coreStroke.setPatternIndex(i11);
    }

    public final void setPatternScale(float f11) {
        this.coreStroke.setPatternScale(f11);
    }

    public final void setPenName(String value) {
        this.coreStroke.setPenName(value);
    }

    public final void setPenSize(float f11) {
        this.coreStroke.setPenSize(f11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenObjectStroke() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenObjectStroke iSpenObjectStrokeCreateSpenObjectStroke = SpenLoader.INSTANCE.createSpenObjectStroke();
        AbstractC6405j.m14275c(iSpenObjectStrokeCreateSpenObjectStroke);
        this(iSpenObjectStrokeCreateSpenObjectStroke);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenObjectStroke(String str, PointF[] pointFArr, float[] fArr, int[] iArr) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenObjectStroke iSpenObjectStrokeCreateSpenObjectStroke = SpenLoader.INSTANCE.createSpenObjectStroke(str, pointFArr, fArr, iArr);
        AbstractC6405j.m14275c(iSpenObjectStrokeCreateSpenObjectStroke);
        this(iSpenObjectStrokeCreateSpenObjectStroke);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenObjectStroke(String str, PointF[] pointFArr, float[] fArr, int[] iArr, float[] fArr2, float[] fArr3, boolean z9) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenObjectStroke iSpenObjectStrokeCreateSpenObjectStroke = SpenLoader.INSTANCE.createSpenObjectStroke(str, pointFArr, fArr, iArr, fArr2, fArr3, z9);
        AbstractC6405j.m14275c(iSpenObjectStrokeCreateSpenObjectStroke);
        this(iSpenObjectStrokeCreateSpenObjectStroke);
    }
}
