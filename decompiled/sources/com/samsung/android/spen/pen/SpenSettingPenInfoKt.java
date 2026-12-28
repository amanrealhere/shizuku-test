package com.samsung.android.spen.pen;

import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7329l;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u001a\u0018\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0018\u0010\r\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0005H\u0002\u001a\u001e\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\b\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0002H\u0002\u001a\u0018\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0012H\u0002\u001a\u0010\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002\u001a\u0018\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0012H\u0002\u001a\u001e\u0010\u0016\u001a\u0004\u0018\u00010\f2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\b\u001a\u00020\u0012H\u0002¨\u0006\u0017"}, m14256d2 = {"copyFrom", "", "Lcom/samsung/android/spen/pen/ICoreSpenSettingPenInfo;", TextConst.KEY_PARAM_SOURCE, "readParticleSizeModeCompat", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo$ParticleSizeMode;", "coreImpl", "writeParticleSizeModeCompat", "mode", "readParticleSizeModeFromRaw", "", "rawObject", "", "writeParticleSizeModeToRaw", "resolveRawParticleSizeModeEnum", "enumClass", "Ljava/lang/Class;", "readPenSizeCanvasModeCompat", "Lcom/samsung/android/spen/pen/SpenSettingPenInfo$PenSizeCanvasMode;", "writePenSizeCanvasModeCompat", "readPenSizeCanvasModeFromRaw", "writePenSizeCanvasModeToRaw", "resolveRawPenSizeCanvasModeEnum", "SPenApi_release"}, m14257k = 2, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenSettingPenInfoKt {
    public static final void copyFrom(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo, ICoreSpenSettingPenInfo source) {
        AbstractC6405j.m14278f(iCoreSpenSettingPenInfo, "<this>");
        AbstractC6405j.m14278f(source, "source");
        iCoreSpenSettingPenInfo.setName(source.getName());
        iCoreSpenSettingPenInfo.setSize(source.getSize());
        iCoreSpenSettingPenInfo.setColor(source.getColor());
        iCoreSpenSettingPenInfo.setColorType(source.getColorType());
        iCoreSpenSettingPenInfo.setSizeLevel(source.getSizeLevel());
        writePenSizeCanvasModeCompat(iCoreSpenSettingPenInfo, readPenSizeCanvasModeCompat(source));
        iCoreSpenSettingPenInfo.setParticleDensity(source.getParticleDensity());
        iCoreSpenSettingPenInfo.setParticleSize(source.getParticleSize());
        writeParticleSizeModeCompat(iCoreSpenSettingPenInfo, readParticleSizeModeCompat(source));
        iCoreSpenSettingPenInfo.setFixedWidth(source.getIsFixedWidth());
        iCoreSpenSettingPenInfo.setFixedOpacity(source.getIsFixedOpacity());
        iCoreSpenSettingPenInfo.setAutoSizeEnabled(source.getIsAutoSizeEnabled());
        iCoreSpenSettingPenInfo.setFitRatio(source.getFitRatio());
        iCoreSpenSettingPenInfo.setColorUIInfo(source.getColorUIInfo());
        iCoreSpenSettingPenInfo.getHsv()[0] = source.getHsv()[0];
        iCoreSpenSettingPenInfo.getHsv()[1] = source.getHsv()[1];
        iCoreSpenSettingPenInfo.getHsv()[2] = source.getHsv()[2];
        iCoreSpenSettingPenInfo.setFromLightColor(source.getFromLightColor());
        iCoreSpenSettingPenInfo.setToLightColor(source.getToLightColor());
        iCoreSpenSettingPenInfo.setFromDarkColor(source.getFromDarkColor());
        iCoreSpenSettingPenInfo.setToDarkColor(source.getToDarkColor());
        int[] gradientColors = source.getGradientColors();
        int[] iArrCopyOf = Arrays.copyOf(gradientColors, gradientColors.length);
        AbstractC6405j.m14277e(iArrCopyOf, "copyOf(...)");
        iCoreSpenSettingPenInfo.setGradientColors(iArrCopyOf);
        iCoreSpenSettingPenInfo.setLineType(source.getLineType());
        iCoreSpenSettingPenInfo.setDashOffset(source.getDashOffset());
        iCoreSpenSettingPenInfo.setPatternId(source.getPatternId());
        iCoreSpenSettingPenInfo.setStraighten(source.getIsStraighten());
        iCoreSpenSettingPenInfo.setAdvancedSetting(source.getAdvancedSetting());
        iCoreSpenSettingPenInfo.setCurvable(source.getIsCurvable());
        iCoreSpenSettingPenInfo.setEraserEnabled(source.getIsEraserEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpenSettingPenInfo.ParticleSizeMode readParticleSizeModeCompat(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo) {
        int particleSizeModeFromRaw;
        try {
            particleSizeModeFromRaw = iCoreSpenSettingPenInfo.getParticleSizeMode();
        } catch (AbstractMethodError unused) {
            particleSizeModeFromRaw = readParticleSizeModeFromRaw(iCoreSpenSettingPenInfo.getRawObject());
        } catch (NoSuchMethodError unused2) {
            particleSizeModeFromRaw = readParticleSizeModeFromRaw(iCoreSpenSettingPenInfo.getRawObject());
        }
        return SpenSettingPenInfo.ParticleSizeMode.INSTANCE.fromRawValue$SPenApi_release(particleSizeModeFromRaw);
    }

    private static final int readParticleSizeModeFromRaw(Object obj) {
        Method method;
        Object objM20541a;
        Method[] methods = obj.getClass().getMethods();
        AbstractC6405j.m14277e(methods, "getMethods(...)");
        int length = methods.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                method = null;
                break;
            }
            method = methods[i11];
            if (AbstractC6405j.m14274b(method.getName(), "getParticleSizeMode") && method.getParameterCount() == 0) {
                break;
            }
            i11++;
        }
        if (method == null) {
            return SpenSettingPenInfo.ParticleSizeMode.DP_TO_PX.getValue();
        }
        try {
            objM20541a = method.invoke(obj, null);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj2 = objM20541a instanceof C6864m ? null : objM20541a;
        if (obj2 == null) {
            return SpenSettingPenInfo.ParticleSizeMode.DP_TO_PX.getValue();
        }
        if (obj2 instanceof Number) {
            return ((Number) obj2).intValue();
        }
        if ((obj2 instanceof Enum) && AbstractC6405j.m14274b(((Enum) obj2).name(), "RAW")) {
            return SpenSettingPenInfo.ParticleSizeMode.RAW.getValue();
        }
        return SpenSettingPenInfo.ParticleSizeMode.DP_TO_PX.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SpenSettingPenInfo.PenSizeCanvasMode readPenSizeCanvasModeCompat(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo) {
        int penSizeCanvasModeFromRaw;
        try {
            penSizeCanvasModeFromRaw = iCoreSpenSettingPenInfo.getPenSizeCanvasMode();
        } catch (AbstractMethodError unused) {
            penSizeCanvasModeFromRaw = readPenSizeCanvasModeFromRaw(iCoreSpenSettingPenInfo.getRawObject());
        } catch (NoSuchMethodError unused2) {
            penSizeCanvasModeFromRaw = readPenSizeCanvasModeFromRaw(iCoreSpenSettingPenInfo.getRawObject());
        }
        return SpenSettingPenInfo.PenSizeCanvasMode.INSTANCE.fromRawValue$SPenApi_release(penSizeCanvasModeFromRaw);
    }

    private static final int readPenSizeCanvasModeFromRaw(Object obj) {
        Method method;
        Object objM20541a;
        Method[] methods = obj.getClass().getMethods();
        AbstractC6405j.m14277e(methods, "getMethods(...)");
        int length = methods.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                method = null;
                break;
            }
            method = methods[i11];
            if (AbstractC6405j.m14274b(method.getName(), "getPenSizeCanvasMode") && method.getParameterCount() == 0) {
                break;
            }
            i11++;
        }
        if (method == null) {
            return SpenSettingPenInfo.PenSizeCanvasMode.MIN_WIDTH_HEIGHT.getValue();
        }
        try {
            objM20541a = method.invoke(obj, null);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj2 = objM20541a instanceof C6864m ? null : objM20541a;
        if (obj2 == null) {
            return SpenSettingPenInfo.PenSizeCanvasMode.MIN_WIDTH_HEIGHT.getValue();
        }
        if (obj2 instanceof Number) {
            return ((Number) obj2).intValue();
        }
        if ((obj2 instanceof Enum) && AbstractC6405j.m14274b(((Enum) obj2).name(), "AREA_BASED")) {
            return SpenSettingPenInfo.PenSizeCanvasMode.AREA_BASED.getValue();
        }
        return SpenSettingPenInfo.PenSizeCanvasMode.MIN_WIDTH_HEIGHT.getValue();
    }

    private static final Object resolveRawParticleSizeModeEnum(Class<?> cls, SpenSettingPenInfo.ParticleSizeMode particleSizeMode) {
        Object obj;
        String str = particleSizeMode == SpenSettingPenInfo.ParticleSizeMode.RAW ? "RAW" : "SCALE_WITH_DISPLAY_DENSITY";
        Object[] enumConstants = cls.getEnumConstants();
        Object obj2 = null;
        if (enumConstants == null) {
            return null;
        }
        int length = enumConstants.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i11];
            if ((obj instanceof Enum) && AbstractC6405j.m14274b(((Enum) obj).name(), str)) {
                break;
            }
            i11++;
        }
        if (obj != null) {
            return obj;
        }
        for (Object obj3 : enumConstants) {
            if ((obj3 instanceof Enum) && AbstractC6405j.m14274b(((Enum) obj3).name(), "DP_TO_PX")) {
                obj2 = obj3;
                break;
            }
        }
        return obj2 == null ? AbstractC7329l.m15706w(enumConstants) : obj2;
    }

    private static final Object resolveRawPenSizeCanvasModeEnum(Class<?> cls, SpenSettingPenInfo.PenSizeCanvasMode penSizeCanvasMode) {
        String strName = penSizeCanvasMode.name();
        Object[] enumConstants = cls.getEnumConstants();
        Object obj = null;
        if (enumConstants == null) {
            return null;
        }
        for (Object obj2 : enumConstants) {
            if ((obj2 instanceof Enum) && AbstractC6405j.m14274b(((Enum) obj2).name(), strName)) {
                obj = obj2;
                break;
            }
        }
        return obj == null ? AbstractC7329l.m15706w(enumConstants) : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeParticleSizeModeCompat(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo, SpenSettingPenInfo.ParticleSizeMode particleSizeMode) {
        try {
            iCoreSpenSettingPenInfo.setParticleSizeMode(particleSizeMode.getValue());
        } catch (AbstractMethodError | NoSuchMethodError unused) {
            writeParticleSizeModeToRaw(iCoreSpenSettingPenInfo.getRawObject(), particleSizeMode);
        }
    }

    private static final void writeParticleSizeModeToRaw(Object obj, SpenSettingPenInfo.ParticleSizeMode particleSizeMode) {
        Method method;
        Object objValueOf;
        Method[] methods = obj.getClass().getMethods();
        AbstractC6405j.m14277e(methods, "getMethods(...)");
        int length = methods.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                method = null;
                break;
            }
            method = methods[i11];
            if (AbstractC6405j.m14274b(method.getName(), "setParticleSizeMode") && method.getParameterCount() == 1) {
                break;
            } else {
                i11++;
            }
        }
        if (method == null) {
            return;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
        Class cls = (Class) AbstractC7329l.m15706w(parameterTypes);
        if (cls == null) {
            return;
        }
        if (cls.equals(Integer.TYPE) || cls.equals(Integer.class)) {
            objValueOf = Integer.valueOf(particleSizeMode.getValue());
        } else if (!cls.isEnum() || (objValueOf = resolveRawParticleSizeModeEnum(cls, particleSizeMode)) == null) {
            return;
        }
        try {
            method.invoke(obj, objValueOf);
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writePenSizeCanvasModeCompat(ICoreSpenSettingPenInfo iCoreSpenSettingPenInfo, SpenSettingPenInfo.PenSizeCanvasMode penSizeCanvasMode) {
        try {
            iCoreSpenSettingPenInfo.setPenSizeCanvasMode(penSizeCanvasMode.getValue());
        } catch (AbstractMethodError | NoSuchMethodError unused) {
            writePenSizeCanvasModeToRaw(iCoreSpenSettingPenInfo.getRawObject(), penSizeCanvasMode);
        }
    }

    private static final void writePenSizeCanvasModeToRaw(Object obj, SpenSettingPenInfo.PenSizeCanvasMode penSizeCanvasMode) {
        Method method;
        Object objValueOf;
        Method[] methods = obj.getClass().getMethods();
        AbstractC6405j.m14277e(methods, "getMethods(...)");
        int length = methods.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                method = null;
                break;
            }
            method = methods[i11];
            if (AbstractC6405j.m14274b(method.getName(), "setPenSizeCanvasMode") && method.getParameterCount() == 1) {
                break;
            } else {
                i11++;
            }
        }
        if (method == null) {
            return;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
        Class cls = (Class) AbstractC7329l.m15706w(parameterTypes);
        if (cls == null) {
            return;
        }
        if (cls.equals(Integer.TYPE) || cls.equals(Integer.class)) {
            objValueOf = Integer.valueOf(penSizeCanvasMode.getValue());
        } else if (!cls.isEnum() || (objValueOf = resolveRawPenSizeCanvasModeEnum(cls, penSizeCanvasMode)) == null) {
            return;
        }
        try {
            method.invoke(obj, objValueOf);
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
    }
}
