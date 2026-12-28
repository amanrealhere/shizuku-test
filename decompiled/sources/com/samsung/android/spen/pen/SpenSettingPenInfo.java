package com.samsung.android.spen.pen;

import android.content.pm.PackageManager;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0014\n\u0002\b\u0011\n\u0002\u0010\u0015\n\u0002\b\u001c\b\u0016\u0018\u00002\u00020\u0001:\u0003tuvB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\r\u0010\n\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u000bJ\u0006\u0010s\u001a\u00020\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020\u001f2\u0006\u0010\f\u001a\u00020\u001f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b&\u0010\u001c\"\u0004\b'\u0010\u001eR$\u0010)\u001a\u00020(2\u0006\u0010\f\u001a\u00020(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010.\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010\u001eR$\u00101\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b2\u0010\u0016\"\u0004\b3\u0010\u0018R$\u00105\u001a\u0002042\u0006\u0010\f\u001a\u0002048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010;\u001a\u00020:2\u0006\u0010\f\u001a\u00020:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010?\u001a\u00020:2\u0006\u0010\f\u001a\u00020:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b?\u0010<\"\u0004\b@\u0010>R$\u0010A\u001a\u00020:2\u0006\u0010\f\u001a\u00020:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bA\u0010<\"\u0004\bB\u0010>R$\u0010C\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bD\u0010\u0016\"\u0004\bE\u0010\u0018R$\u0010F\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010\u001c\"\u0004\bH\u0010\u001eR$\u0010J\u001a\u00020I2\u0006\u0010\f\u001a\u00020I8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR$\u0010O\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bP\u0010\u001c\"\u0004\bQ\u0010\u001eR$\u0010R\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010\u001c\"\u0004\bT\u0010\u001eR$\u0010U\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bV\u0010\u001c\"\u0004\bW\u0010\u001eR$\u0010X\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bY\u0010\u001c\"\u0004\bZ\u0010\u001eR$\u0010\\\u001a\u00020[2\u0006\u0010\f\u001a\u00020[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R$\u0010a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bb\u0010\u001c\"\u0004\bc\u0010\u001eR$\u0010d\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00138V@VX\u0096\u000e¢\u0006\f\u001a\u0004\be\u0010\u0016\"\u0004\bf\u0010\u0018R$\u0010g\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u00198V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bh\u0010\u001c\"\u0004\bi\u0010\u001eR$\u0010j\u001a\u00020:2\u0006\u0010\f\u001a\u00020:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bj\u0010<\"\u0004\bk\u0010>R$\u0010l\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bm\u0010\u0010\"\u0004\bn\u0010\u0012R$\u0010o\u001a\u00020:2\u0006\u0010\f\u001a\u00020:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bo\u0010<\"\u0004\bp\u0010>R$\u0010q\u001a\u00020:2\u0006\u0010\f\u001a\u00020:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bq\u0010<\"\u0004\br\u0010>¨\u0006w"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingPenInfo;", "", "coreImpl", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "<init>", "(Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;)V", "()V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", "setCoreImpl$SPenApi_release", "ensureCoreImpl", "ensureCoreImpl$SPenApi_release", "value", "", "name", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "", CaptureRoutineContract.Tool.PARAM_SIZE, "getSize", "()F", "setSize", "(F)V", "", WiggleAnimationConfig.KEY_COLORINT, "getColor", "()I", "setColor", "(I)V", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ColorType;", "colorType", "getColorType", "()Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ColorType;", "setColorType", "(Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ColorType;)V", "sizeLevel", "getSizeLevel", "setSizeLevel", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo$PenSizeCanvasMode;", "penSizeCanvasMode", "getPenSizeCanvasMode", "()Lcom/samsung/android/spen/pen/SpenSettingPenInfo$PenSizeCanvasMode;", "setPenSizeCanvasMode", "(Lcom/samsung/android/spen/pen/SpenSettingPenInfo$PenSizeCanvasMode;)V", "particleDensity", "getParticleDensity", "setParticleDensity", "particleSize", "getParticleSize", "setParticleSize", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ParticleSizeMode;", "particleSizeMode", "getParticleSizeMode", "()Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ParticleSizeMode;", "setParticleSizeMode", "(Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ParticleSizeMode;)V", "", "isFixedWidth", "()Z", "setFixedWidth", "(Z)V", "isFixedOpacity", "setFixedOpacity", "isAutoSizeEnabled", "setAutoSizeEnabled", "fitRatio", "getFitRatio", "setFitRatio", "colorUIInfo", "getColorUIInfo", "setColorUIInfo", "", "hsv", "getHsv", "()[F", "setHsv", "([F)V", "fromLightColor", "getFromLightColor", "setFromLightColor", "toLightColor", "getToLightColor", "setToLightColor", "fromDarkColor", "getFromDarkColor", "setFromDarkColor", "toDarkColor", "getToDarkColor", "setToDarkColor", "", "gradientColors", "getGradientColors", "()[I", "setGradientColors", "([I)V", "lineType", "getLineType", "setLineType", "dashOffset", "getDashOffset", "setDashOffset", "patternId", "getPatternId", "setPatternId", "isStraighten", "setStraighten", "advancedSetting", "getAdvancedSetting", "setAdvancedSetting", "isCurvable", "setCurvable", "isEraserEnabled", "setEraserEnabled", "unwrap", "ColorType", "ParticleSizeMode", "PenSizeCanvasMode", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public class SpenSettingPenInfo {
    private ICoreSpenSettingPenInfo coreImpl;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ColorType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "COLOR", "GRADIENT", "PATTERN", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ColorType {
        COLOR(0),
        GRADIENT(1),
        PATTERN(2);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ColorType$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ColorType;", "rawValue", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0017  */
            /* JADX WARN: Code duplicated, block: B:12:0x001a A[RETURN] */
            public final ColorType fromRawValue(int rawValue) {
                for (ColorType colorType : ColorType.values()) {
                    if (colorType.getValue() == rawValue) {
                        if (colorType == null) {
                            return ColorType.COLOR;
                        }
                        return colorType;
                    }
                }
                colorType = null;
                if (colorType == null) {
                    return ColorType.COLOR;
                }
                return colorType;
            }

            private Companion() {
            }
        }

        ColorType(int i11) {
            this.value = i11;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ParticleSizeMode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "DP_TO_PX", "SCALE_WITH_DISPLAY_DENSITY", "RAW", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum ParticleSizeMode {
        DP_TO_PX(0),
        SCALE_WITH_DISPLAY_DENSITY(0),
        RAW(1);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ParticleSizeMode$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ParticleSizeMode;", "rawValue", "", "fromRawValue$SPenApi_release", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ParticleSizeMode fromRawValue$SPenApi_release(int rawValue) {
                ParticleSizeMode particleSizeMode = ParticleSizeMode.RAW;
                return rawValue == particleSizeMode.getValue() ? particleSizeMode : ParticleSizeMode.DP_TO_PX;
            }

            private Companion() {
            }
        }

        ParticleSizeMode(int i11) {
            this.value = i11;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingPenInfo$PenSizeCanvasMode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "AREA_BASED", "MIN_WIDTH_HEIGHT", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public enum PenSizeCanvasMode {
        AREA_BASED(0),
        MIN_WIDTH_HEIGHT(1);

        private final int value;
        private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\b¨\u0006\t"}, m14256d2 = {"Lcom/samsung/android/spen/pen/SpenSettingPenInfo$PenSizeCanvasMode$Companion;", "", "<init>", "()V", "fromRawValue", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo$PenSizeCanvasMode;", "rawValue", "", "fromRawValue$SPenApi_release", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final PenSizeCanvasMode fromRawValue$SPenApi_release(int rawValue) {
                PenSizeCanvasMode penSizeCanvasMode = PenSizeCanvasMode.AREA_BASED;
                return rawValue == penSizeCanvasMode.getValue() ? penSizeCanvasMode : PenSizeCanvasMode.MIN_WIDTH_HEIGHT;
            }

            private Companion() {
            }
        }

        PenSizeCanvasMode(int i11) {
            this.value = i11;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }
    }

    public SpenSettingPenInfo(ICoreSpenSettingPenInfo coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final ICoreSpenSettingPenInfo ensureCoreImpl$SPenApi_release() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo = this.coreImpl;
        if (!(iCoreSpenSettingPenInfo instanceof LocalSpenSettingPenInfoImpl)) {
            return iCoreSpenSettingPenInfo;
        }
        ICoreSpenSettingPenInfo iCoreSpenSettingPenInfoCreateSpenSettingPenInfo = SpenLoader.INSTANCE.createSpenSettingPenInfo();
        if (iCoreSpenSettingPenInfoCreateSpenSettingPenInfo == null) {
            return this.coreImpl;
        }
        SpenSettingPenInfoKt.copyFrom(iCoreSpenSettingPenInfoCreateSpenSettingPenInfo, this.coreImpl);
        this.coreImpl = iCoreSpenSettingPenInfoCreateSpenSettingPenInfo;
        return iCoreSpenSettingPenInfoCreateSpenSettingPenInfo;
    }

    public String getAdvancedSetting() {
        return this.coreImpl.getAdvancedSetting();
    }

    public int getColor() {
        return this.coreImpl.getColor();
    }

    public ColorType getColorType() {
        return ColorType.INSTANCE.fromRawValue(this.coreImpl.getColorType());
    }

    public int getColorUIInfo() {
        return this.coreImpl.getColorUIInfo();
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenSettingPenInfo getCoreImpl() {
        return this.coreImpl;
    }

    public float getDashOffset() {
        return this.coreImpl.getDashOffset();
    }

    public float getFitRatio() {
        return this.coreImpl.getFitRatio();
    }

    public int getFromDarkColor() {
        return this.coreImpl.getFromDarkColor();
    }

    public int getFromLightColor() {
        return this.coreImpl.getFromLightColor();
    }

    public int[] getGradientColors() {
        return this.coreImpl.getGradientColors();
    }

    public float[] getHsv() {
        return this.coreImpl.getHsv();
    }

    public int getLineType() {
        return this.coreImpl.getLineType();
    }

    public String getName() {
        return this.coreImpl.getName();
    }

    public int getParticleDensity() {
        return this.coreImpl.getParticleDensity();
    }

    public float getParticleSize() {
        return this.coreImpl.getParticleSize();
    }

    public ParticleSizeMode getParticleSizeMode() {
        return SpenSettingPenInfoKt.readParticleSizeModeCompat(this.coreImpl);
    }

    public int getPatternId() {
        return this.coreImpl.getPatternId();
    }

    public PenSizeCanvasMode getPenSizeCanvasMode() {
        return SpenSettingPenInfoKt.readPenSizeCanvasModeCompat(this.coreImpl);
    }

    public float getSize() {
        return this.coreImpl.getSize();
    }

    public int getSizeLevel() {
        return this.coreImpl.getSizeLevel();
    }

    public int getToDarkColor() {
        return this.coreImpl.getToDarkColor();
    }

    public int getToLightColor() {
        return this.coreImpl.getToLightColor();
    }

    public boolean isAutoSizeEnabled() {
        return this.coreImpl.getIsAutoSizeEnabled();
    }

    public boolean isCurvable() {
        return this.coreImpl.getIsCurvable();
    }

    public boolean isEraserEnabled() {
        return this.coreImpl.getIsEraserEnabled();
    }

    public boolean isFixedOpacity() {
        return this.coreImpl.getIsFixedOpacity();
    }

    public boolean isFixedWidth() {
        return this.coreImpl.getIsFixedWidth();
    }

    public boolean isStraighten() {
        return this.coreImpl.getIsStraighten();
    }

    public void setAdvancedSetting(String value) {
        AbstractC6405j.m14278f(value, "value");
        this.coreImpl.setAdvancedSetting(value);
    }

    public void setAutoSizeEnabled(boolean z9) {
        this.coreImpl.setAutoSizeEnabled(z9);
    }

    public void setColor(int i11) {
        this.coreImpl.setColor(i11);
    }

    public void setColorType(ColorType value) {
        AbstractC6405j.m14278f(value, "value");
        this.coreImpl.setColorType(value.getValue());
    }

    public void setColorUIInfo(int i11) {
        this.coreImpl.setColorUIInfo(i11);
    }

    public final void setCoreImpl$SPenApi_release(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo) {
        AbstractC6405j.m14278f(iCoreSpenSettingPenInfo, "<set-?>");
        this.coreImpl = iCoreSpenSettingPenInfo;
    }

    public void setCurvable(boolean z9) {
        this.coreImpl.setCurvable(z9);
    }

    public void setDashOffset(float f11) {
        this.coreImpl.setDashOffset(f11);
    }

    public void setEraserEnabled(boolean z9) {
        this.coreImpl.setEraserEnabled(z9);
    }

    public void setFitRatio(float f11) {
        this.coreImpl.setFitRatio(f11);
    }

    public void setFixedOpacity(boolean z9) {
        this.coreImpl.setFixedOpacity(z9);
    }

    public void setFixedWidth(boolean z9) {
        this.coreImpl.setFixedWidth(z9);
    }

    public void setFromDarkColor(int i11) {
        this.coreImpl.setFromDarkColor(i11);
    }

    public void setFromLightColor(int i11) {
        this.coreImpl.setFromLightColor(i11);
    }

    public void setGradientColors(int[] value) {
        AbstractC6405j.m14278f(value, "value");
        this.coreImpl.setGradientColors(value);
    }

    public void setHsv(float[] value) {
        AbstractC6405j.m14278f(value, "value");
        this.coreImpl.setHsv(value);
    }

    public void setLineType(int i11) {
        this.coreImpl.setLineType(i11);
    }

    public void setName(String value) {
        AbstractC6405j.m14278f(value, "value");
        this.coreImpl.setName(value);
    }

    public void setParticleDensity(int i11) {
        this.coreImpl.setParticleDensity(i11);
    }

    public void setParticleSize(float f11) {
        this.coreImpl.setParticleSize(f11);
    }

    public void setParticleSizeMode(ParticleSizeMode value) {
        AbstractC6405j.m14278f(value, "value");
        SpenSettingPenInfoKt.writeParticleSizeModeCompat(this.coreImpl, value);
    }

    public void setPatternId(int i11) {
        this.coreImpl.setPatternId(i11);
    }

    public void setPenSizeCanvasMode(PenSizeCanvasMode value) {
        AbstractC6405j.m14278f(value, "value");
        SpenSettingPenInfoKt.writePenSizeCanvasModeCompat(this.coreImpl, value);
    }

    public void setSize(float f11) {
        this.coreImpl.setSize(f11);
    }

    public void setSizeLevel(int i11) {
        this.coreImpl.setSizeLevel(i11);
    }

    public void setStraighten(boolean z9) {
        this.coreImpl.setStraighten(z9);
    }

    public void setToDarkColor(int i11) {
        this.coreImpl.setToDarkColor(i11);
    }

    public void setToLightColor(int i11) {
        this.coreImpl.setToLightColor(i11);
    }

    public final Object unwrap() {
        return this.coreImpl.getRawObject();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenSettingPenInfo() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ICoreSpenSettingPenInfo iCoreSpenSettingPenInfoCreateSpenSettingPenInfo = SpenLoader.INSTANCE.createSpenSettingPenInfo();
        this(iCoreSpenSettingPenInfoCreateSpenSettingPenInfo == null ? new LocalSpenSettingPenInfoImpl() : iCoreSpenSettingPenInfoCreateSpenSettingPenInfo);
    }
}
