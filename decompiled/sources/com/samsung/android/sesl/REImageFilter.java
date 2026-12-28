package com.samsung.android.sesl;

import android.graphics.Bitmap;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.util.Log;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.sesl.renderEffectImageFilter.ImageFilterParams;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0007J\b\u0010!\u001a\u0004\u0018\u00010\u0001J\"\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0007J\u0012\u0010*\u001a\u0004\u0018\u00010#2\u0006\u0010+\u001a\u00020%H\u0007J\b\u0010,\u001a\u0004\u0018\u00010\u0004J\u0006\u0010-\u001a\u00020.J\b\u0010/\u001a\u0004\u0018\u00010\u0001J\u000e\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u00020\u001fJ\u000e\u00105\u001a\u00020\u00002\u0006\u00106\u001a\u000207J\u000e\u00108\u001a\u00020\u00002\u0006\u00109\u001a\u000207J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u000207J\u000e\u0010<\u001a\u00020\u00002\u0006\u0010=\u001a\u000207J\u000e\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u000207J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010A\u001a\u000207J\u000e\u0010B\u001a\u00020\u00002\u0006\u0010C\u001a\u00020DJ\u000e\u0010E\u001a\u00020\u00002\u0006\u00101\u001a\u00020FJ\u000e\u0010G\u001a\u00020\u00002\u0006\u00101\u001a\u00020'J\u000e\u0010H\u001a\u00020\u00002\u0006\u00101\u001a\u00020)J\u000e\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u000207J\u0016\u0010K\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006L"}, m14256d2 = {"Lcom/samsung/android/sesl/REImageFilter;", "", "()V", "TAG", "", "buildMethod", "Ljava/lang/reflect/Method;", "clearMethod", "getRenderNodeMethod", "imageFilterClass", "Ljava/lang/Class;", "instance", "printParamsMethod", "setBGColorAdjustmentMethod", "setBlurPresetMethod", "setBlurRadiusMethod", "setCurveLevelMethod", "setCurveMaxXMethod", "setCurveMaxYMethod", "setCurveMinXMethod", "setCurveMinYMethod", "setDitherMethod", "setGradientBlurMethod", "setGradientColorMethod", "setOffsetMethod", "setProportionalSaturationMethod", "setSizeMethod", "toStringMethod", "build", "Landroid/graphics/RenderEffect;", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, ExtensionConst.VALUE_SCS_OP_CLEAR, "expandImage", "Landroid/graphics/RenderNode;", "srcImage", "Landroid/graphics/Bitmap;", "gcObj", "Lcom/samsung/android/sesl/renderEffectImageFilter/ImageFilterParams$GradientColor;", "offsetObj", "Lcom/samsung/android/sesl/renderEffectImageFilter/ImageFilterParams$OffsetTransition;", "getRenderNode", "src", "getShaderCode", "printMethods", "", "printParams", "setBGColorAdjustment", "obj", "Lcom/samsung/android/sesl/renderEffectImageFilter/ImageFilterParams$BGColorAdjustment;", "setBlurPreset", "present", "setBlurRadius", "radius", "", "setCurveLevel", "curveLevel", "setCurveMaxX", "maxX", "setCurveMaxY", "maxY", "setCurveMinX", "minX", "setCurveMinY", "minY", "setDither", "enable", "", "setGradientBlur", "Lcom/samsung/android/sesl/renderEffectImageFilter/ImageFilterParams$GradientBlur;", "setGradientColor", "setOffset", "setProportionalSaturation", "saturation", "setSize", "graphic-solution_release"}, m14257k = 1, m14258mv = {1, 9, 0}, m14260xi = 48)
public final class REImageFilter {
    private final String TAG;
    private final Method buildMethod;
    private final Method clearMethod;
    private final Method getRenderNodeMethod;
    private final Class<?> imageFilterClass;
    private final Object instance;
    private final Method printParamsMethod;
    private final Method setBGColorAdjustmentMethod;
    private final Method setBlurPresetMethod;
    private final Method setBlurRadiusMethod;
    private final Method setCurveLevelMethod;
    private final Method setCurveMaxXMethod;
    private final Method setCurveMaxYMethod;
    private final Method setCurveMinXMethod;
    private final Method setCurveMinYMethod;
    private final Method setDitherMethod;
    private final Method setGradientBlurMethod;
    private final Method setGradientColorMethod;
    private final Method setOffsetMethod;
    private final Method setProportionalSaturationMethod;
    private final Method setSizeMethod;
    private final Method toStringMethod;

    /* JADX WARN: Code duplicated, block: B:234:0x0271  */
    /* JADX WARN: Code duplicated, block: B:248:0x02a0  */
    public REImageFilter() {
        Object objM20541a;
        Object objNewInstance;
        Object objM20541a2;
        Object objM20541a3;
        Object objM20541a4;
        Object objM20541a5;
        Object objM20541a6;
        Object objM20541a7;
        Object objM20541a8;
        Object objM20541a9;
        Object objM20541a10;
        Object objM20541a11;
        Object objM20541a12;
        Object objM20541a13;
        Object objM20541a14;
        Object objM20541a15;
        Object objM20541a16;
        Object objM20541a17;
        Object objM20541a18;
        Object objM20541a19;
        Object objM20541a20;
        Method declaredMethod;
        Method declaredMethod2;
        Method declaredMethod3;
        Method declaredMethod4;
        Method declaredMethod5;
        Method declaredMethod6;
        Method declaredMethod7;
        Method declaredMethod8;
        Method declaredMethod9;
        Method declaredMethod10;
        Method declaredMethod11;
        Method declaredMethod12;
        Method declaredMethod13;
        Method declaredMethod14;
        Method declaredMethod15;
        Method declaredMethod16;
        Method declaredMethod17;
        Class cls = Integer.TYPE;
        Class cls2 = Float.TYPE;
        this.TAG = "REImageFilter";
        try {
            objM20541a = Class.forName("com.samsung.android.graphics.RenderEffectImageFilter");
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Class<?> cls3 = (Class) (objM20541a instanceof C6864m ? null : objM20541a);
        this.imageFilterClass = cls3;
        if (cls3 != null) {
            try {
                objNewInstance = cls3.getDeclaredConstructor(null).newInstance(null);
            } catch (Exception unused) {
                objNewInstance = null;
            }
        } else {
            objNewInstance = null;
        }
        this.instance = objNewInstance;
        try {
            Class<?> cls4 = this.imageFilterClass;
            if (cls4 == null || (declaredMethod17 = cls4.getDeclaredMethod("getRenderNode", Bitmap.class)) == null) {
                objM20541a2 = null;
            } else {
                declaredMethod17.setAccessible(true);
                objM20541a2 = declaredMethod17;
            }
        } catch (Throwable th3) {
            objM20541a2 = AbstractC11267qe.m20541a(th3);
        }
        this.getRenderNodeMethod = (Method) (objM20541a2 instanceof C6864m ? null : objM20541a2);
        try {
            Class<?> cls5 = this.imageFilterClass;
            if (cls5 == null || (declaredMethod16 = cls5.getDeclaredMethod("setBlurRadius", cls2)) == null) {
                objM20541a3 = null;
            } else {
                declaredMethod16.setAccessible(true);
                objM20541a3 = declaredMethod16;
            }
        } catch (Throwable th4) {
            objM20541a3 = AbstractC11267qe.m20541a(th4);
        }
        this.setBlurRadiusMethod = (Method) (objM20541a3 instanceof C6864m ? null : objM20541a3);
        try {
            Class<?> cls6 = this.imageFilterClass;
            if (cls6 == null || (declaredMethod15 = cls6.getDeclaredMethod("setProportionalSaturation", cls2)) == null) {
                objM20541a4 = null;
            } else {
                declaredMethod15.setAccessible(true);
                objM20541a4 = declaredMethod15;
            }
        } catch (Throwable th5) {
            objM20541a4 = AbstractC11267qe.m20541a(th5);
        }
        this.setProportionalSaturationMethod = (Method) (objM20541a4 instanceof C6864m ? null : objM20541a4);
        try {
            Class<?> cls7 = this.imageFilterClass;
            if (cls7 == null || (declaredMethod14 = cls7.getDeclaredMethod("setCurveLevel", cls2)) == null) {
                objM20541a5 = null;
            } else {
                declaredMethod14.setAccessible(true);
                objM20541a5 = declaredMethod14;
            }
        } catch (Throwable th6) {
            objM20541a5 = AbstractC11267qe.m20541a(th6);
        }
        this.setCurveLevelMethod = (Method) (objM20541a5 instanceof C6864m ? null : objM20541a5);
        try {
            Class<?> cls8 = this.imageFilterClass;
            if (cls8 == null || (declaredMethod13 = cls8.getDeclaredMethod("setCurveMaxX", cls2)) == null) {
                objM20541a6 = null;
            } else {
                declaredMethod13.setAccessible(true);
                objM20541a6 = declaredMethod13;
            }
        } catch (Throwable th7) {
            objM20541a6 = AbstractC11267qe.m20541a(th7);
        }
        this.setCurveMaxXMethod = (Method) (objM20541a6 instanceof C6864m ? null : objM20541a6);
        try {
            Class<?> cls9 = this.imageFilterClass;
            if (cls9 == null || (declaredMethod12 = cls9.getDeclaredMethod("setCurveMinX", cls2)) == null) {
                objM20541a7 = null;
            } else {
                declaredMethod12.setAccessible(true);
                objM20541a7 = declaredMethod12;
            }
        } catch (Throwable th8) {
            objM20541a7 = AbstractC11267qe.m20541a(th8);
        }
        this.setCurveMinXMethod = (Method) (objM20541a7 instanceof C6864m ? null : objM20541a7);
        try {
            Class<?> cls10 = this.imageFilterClass;
            if (cls10 == null || (declaredMethod11 = cls10.getDeclaredMethod("setCurveMaxY", cls2)) == null) {
                objM20541a8 = null;
            } else {
                declaredMethod11.setAccessible(true);
                objM20541a8 = declaredMethod11;
            }
        } catch (Throwable th9) {
            objM20541a8 = AbstractC11267qe.m20541a(th9);
        }
        this.setCurveMaxYMethod = (Method) (objM20541a8 instanceof C6864m ? null : objM20541a8);
        try {
            Class<?> cls11 = this.imageFilterClass;
            if (cls11 == null || (declaredMethod10 = cls11.getDeclaredMethod("setCurveMinY", cls2)) == null) {
                objM20541a9 = null;
            } else {
                declaredMethod10.setAccessible(true);
                objM20541a9 = declaredMethod10;
            }
        } catch (Throwable th10) {
            objM20541a9 = AbstractC11267qe.m20541a(th10);
        }
        this.setCurveMinYMethod = (Method) (objM20541a9 instanceof C6864m ? null : objM20541a9);
        try {
            Class<?> cls12 = this.imageFilterClass;
            if (cls12 == null || (declaredMethod9 = cls12.getDeclaredMethod("setDither", Boolean.TYPE)) == null) {
                objM20541a10 = null;
            } else {
                declaredMethod9.setAccessible(true);
                objM20541a10 = declaredMethod9;
            }
        } catch (Throwable th11) {
            objM20541a10 = AbstractC11267qe.m20541a(th11);
        }
        this.setDitherMethod = (Method) (objM20541a10 instanceof C6864m ? null : objM20541a10);
        try {
            Class<?> cls13 = this.imageFilterClass;
            if (cls13 == null || (declaredMethod8 = cls13.getDeclaredMethod("setBlurPreset", cls)) == null) {
                objM20541a11 = null;
            } else {
                declaredMethod8.setAccessible(true);
                objM20541a11 = declaredMethod8;
            }
        } catch (Throwable th12) {
            objM20541a11 = AbstractC11267qe.m20541a(th12);
        }
        this.setBlurPresetMethod = (Method) (objM20541a11 instanceof C6864m ? null : objM20541a11);
        try {
            Class<?> cls14 = this.imageFilterClass;
            if (cls14 == null || (declaredMethod7 = cls14.getDeclaredMethod("setSize", cls, cls)) == null) {
                objM20541a12 = null;
            } else {
                declaredMethod7.setAccessible(true);
                objM20541a12 = declaredMethod7;
            }
        } catch (Throwable th13) {
            objM20541a12 = AbstractC11267qe.m20541a(th13);
        }
        this.setSizeMethod = (Method) (objM20541a12 instanceof C6864m ? null : objM20541a12);
        try {
            Class<?> cls15 = this.imageFilterClass;
            if (cls15 == null || (declaredMethod6 = cls15.getDeclaredMethod("build", cls, cls)) == null) {
                objM20541a13 = null;
            } else {
                declaredMethod6.setAccessible(true);
                objM20541a13 = declaredMethod6;
            }
        } catch (Throwable th14) {
            objM20541a13 = AbstractC11267qe.m20541a(th14);
        }
        this.buildMethod = (Method) (objM20541a13 instanceof C6864m ? null : objM20541a13);
        try {
            Class<?> cls16 = this.imageFilterClass;
            if (cls16 == null || (declaredMethod5 = cls16.getDeclaredMethod(ExtensionConst.VALUE_SCS_OP_CLEAR, null)) == null) {
                objM20541a14 = null;
            } else {
                declaredMethod5.setAccessible(true);
                objM20541a14 = declaredMethod5;
            }
        } catch (Throwable th15) {
            objM20541a14 = AbstractC11267qe.m20541a(th15);
        }
        this.clearMethod = (Method) (objM20541a14 instanceof C6864m ? null : objM20541a14);
        try {
            Class<?> cls17 = this.imageFilterClass;
            if (cls17 == null || (declaredMethod4 = cls17.getDeclaredMethod("toString", null)) == null) {
                objM20541a15 = null;
            } else {
                declaredMethod4.setAccessible(true);
                objM20541a15 = declaredMethod4;
            }
        } catch (Throwable th16) {
            objM20541a15 = AbstractC11267qe.m20541a(th16);
        }
        this.toStringMethod = (Method) (objM20541a15 instanceof C6864m ? null : objM20541a15);
        try {
            Class<?> cls18 = this.imageFilterClass;
            if (cls18 == null || (declaredMethod3 = cls18.getDeclaredMethod("printParams", null)) == null) {
                objM20541a16 = null;
            } else {
                declaredMethod3.setAccessible(true);
                objM20541a16 = declaredMethod3;
            }
        } catch (Throwable th17) {
            objM20541a16 = AbstractC11267qe.m20541a(th17);
        }
        this.printParamsMethod = (Method) (objM20541a16 instanceof C6864m ? null : objM20541a16);
        try {
            Class<?> cls19 = this.imageFilterClass;
            if (cls19 != null) {
                Class cls20 = Float.TYPE;
                Method declaredMethod18 = cls19.getDeclaredMethod("setGradientBlur", cls20, cls20, cls20, cls20, cls20, Integer.TYPE);
                if (declaredMethod18 != null) {
                    declaredMethod18.setAccessible(true);
                    objM20541a17 = declaredMethod18;
                } else {
                    objM20541a17 = null;
                }
            } else {
                objM20541a17 = null;
            }
        } catch (Throwable th18) {
            objM20541a17 = AbstractC11267qe.m20541a(th18);
        }
        this.setGradientBlurMethod = (Method) (objM20541a17 instanceof C6864m ? null : objM20541a17);
        try {
            Class<?> cls21 = this.imageFilterClass;
            if (cls21 != null) {
                Class cls22 = Integer.TYPE;
                Class cls23 = Float.TYPE;
                Method declaredMethod19 = cls21.getDeclaredMethod("setGradientColor", cls22, cls23, cls23, cls23, cls23, cls23, int[].class);
                if (declaredMethod19 != null) {
                    declaredMethod19.setAccessible(true);
                    objM20541a18 = declaredMethod19;
                } else {
                    objM20541a18 = null;
                }
            } else {
                objM20541a18 = null;
            }
        } catch (Throwable th19) {
            objM20541a18 = AbstractC11267qe.m20541a(th19);
        }
        this.setGradientColorMethod = (Method) (objM20541a18 instanceof C6864m ? null : objM20541a18);
        try {
            Class<?> cls24 = this.imageFilterClass;
            if (cls24 == null || (declaredMethod2 = cls24.getDeclaredMethod("setOffset", cls, cls2)) == null) {
                objM20541a19 = null;
            } else {
                declaredMethod2.setAccessible(true);
                objM20541a19 = declaredMethod2;
            }
        } catch (Throwable th20) {
            objM20541a19 = AbstractC11267qe.m20541a(th20);
        }
        this.setOffsetMethod = (Method) (objM20541a19 instanceof C6864m ? null : objM20541a19);
        try {
            Class<?> cls25 = this.imageFilterClass;
            if (cls25 == null || (declaredMethod = cls25.getDeclaredMethod("setBGColorAdjustment", cls2, cls2, cls2)) == null) {
                objM20541a20 = null;
            } else {
                declaredMethod.setAccessible(true);
                objM20541a20 = declaredMethod;
            }
        } catch (Throwable th21) {
            objM20541a20 = AbstractC11267qe.m20541a(th21);
        }
        this.setBGColorAdjustmentMethod = (Method) (objM20541a20 instanceof C6864m ? null : objM20541a20);
    }

    public final RenderEffect build(int width, int height) {
        Object objM20541a;
        Object obj = null;
        try {
            Method method = this.buildMethod;
            Object objInvoke = method != null ? method.invoke(this.instance, Integer.valueOf(width), Integer.valueOf(height)) : null;
            objM20541a = objInvoke instanceof RenderEffect ? (RenderEffect) objInvoke : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            obj = objM20541a;
        } else {
            thM14262a.printStackTrace();
        }
        return (RenderEffect) obj;
    }

    public final Object clear() {
        Object objM20541a;
        try {
            Method method = this.clearMethod;
            objM20541a = null;
            if (method != null) {
                objM20541a = method.invoke(this.instance, null);
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return objM20541a;
        }
        thM14262a.printStackTrace();
        return Unit.f28134a;
    }

    public final RenderNode expandImage(Bitmap srcImage, ImageFilterParams.GradientColor gcObj, ImageFilterParams.OffsetTransition offsetObj) {
        Object objM20541a;
        AbstractC6405j.m14278f(srcImage, "srcImage");
        AbstractC6405j.m14278f(gcObj, "gcObj");
        AbstractC6405j.m14278f(offsetObj, "offsetObj");
        Object obj = null;
        try {
            Method method = this.setGradientColorMethod;
            if (method != null) {
                method.invoke(this.instance, Integer.valueOf(gcObj.direction.getNumericType()), Float.valueOf(gcObj.percent), Float.valueOf(gcObj.pivotPercent), Float.valueOf(gcObj.pivotAlphaPercent), Float.valueOf(gcObj.controlP1), Float.valueOf(gcObj.controlP2), gcObj.colors);
            }
            Method method2 = this.setOffsetMethod;
            if (method2 != null) {
                method2.invoke(this.instance, Integer.valueOf(offsetObj.direction.getNumericType()), Float.valueOf(offsetObj.percent));
            }
            Method method3 = this.getRenderNodeMethod;
            Object objInvoke = method3 != null ? method3.invoke(this.instance, srcImage) : null;
            AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type android.graphics.RenderNode");
            objM20541a = (RenderNode) objInvoke;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            obj = objM20541a;
        } else {
            thM14262a.printStackTrace();
        }
        return (RenderNode) obj;
    }

    public final RenderNode getRenderNode(Bitmap src) {
        Object objM20541a;
        AbstractC6405j.m14278f(src, "src");
        Object obj = null;
        try {
            Method method = this.getRenderNodeMethod;
            Object objInvoke = method != null ? method.invoke(this.instance, src) : null;
            objM20541a = objInvoke instanceof RenderNode ? (RenderNode) objInvoke : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            obj = objM20541a;
        } else {
            thM14262a.printStackTrace();
        }
        return (RenderNode) obj;
    }

    public final String getShaderCode() {
        Object objM20541a;
        Object obj = null;
        try {
            Method method = this.toStringMethod;
            Object objInvoke = method != null ? method.invoke(this.instance, null) : null;
            objM20541a = objInvoke instanceof String ? (String) objInvoke : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            obj = objM20541a;
        } else {
            thM14262a.printStackTrace();
        }
        return (String) obj;
    }

    public final void printMethods() {
        Method[] declaredMethods = Class.forName("com.samsung.android.graphics.RenderEffectImageFilter").getDeclaredMethods();
        AbstractC6405j.m14275c(declaredMethods);
        for (Method method : declaredMethods) {
            Log.d(this.TAG, "Method: " + method.getName());
            Class<?>[] parameterTypes = method.getParameterTypes();
            AbstractC6405j.m14277e(parameterTypes, "getParameterTypes(...)");
            for (Class<?> cls : parameterTypes) {
                Log.d(this.TAG, " Parameter: ".concat(cls.getName()));
            }
        }
    }

    public final Object printParams() {
        Object objM20541a;
        try {
            Method method = this.printParamsMethod;
            objM20541a = null;
            if (method != null) {
                objM20541a = method.invoke(this.instance, null);
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            return objM20541a;
        }
        thM14262a.printStackTrace();
        return Unit.f28134a;
    }

    public final REImageFilter setBGColorAdjustment(ImageFilterParams.BGColorAdjustment obj) {
        Object objM20541a;
        AbstractC6405j.m14278f(obj, "obj");
        try {
            Method method = this.setBGColorAdjustmentMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(obj.amount), Float.valueOf(obj.minLevel), Float.valueOf(obj.maxLevel)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setBlurPreset(int present) {
        Object objM20541a;
        try {
            Method method = this.setBlurPresetMethod;
            objM20541a = method != null ? method.invoke(this.instance, Integer.valueOf(present)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setBlurRadius(float radius) {
        Object objM20541a;
        try {
            Method method = this.setBlurRadiusMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(radius)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setCurveLevel(float curveLevel) {
        Object objM20541a;
        try {
            Method method = this.setCurveLevelMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(curveLevel)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setCurveMaxX(float maxX) {
        Object objM20541a;
        try {
            Method method = this.setCurveMaxXMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(maxX)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setCurveMaxY(float maxY) {
        Object objM20541a;
        try {
            Method method = this.setCurveMaxYMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(maxY)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setCurveMinX(float minX) {
        Object objM20541a;
        try {
            Method method = this.setCurveMinXMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(minX)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setCurveMinY(float minY) {
        Object objM20541a;
        try {
            Method method = this.setCurveMinYMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(minY)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setDither(boolean enable) {
        Object objM20541a;
        try {
            Method method = this.setDitherMethod;
            objM20541a = method != null ? method.invoke(this.instance, Boolean.valueOf(enable)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setGradientBlur(ImageFilterParams.GradientBlur obj) {
        Object objM20541a;
        AbstractC6405j.m14278f(obj, "obj");
        try {
            float f11 = obj.direction;
            if (((double) f11) % 90.0d != 0.0d) {
                throw new Exception("Degree only support 0, 90, 180, 270");
            }
            Method method = this.setGradientBlurMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(f11), Float.valueOf(obj.percent), Float.valueOf(obj.pivotPercent), Float.valueOf(obj.f18477p1), Float.valueOf(obj.f18478p2), Integer.valueOf(obj.overlayType.getNumericType())) : null;
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                thM14262a.printStackTrace();
            }
            return this;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
    }

    public final REImageFilter setGradientColor(ImageFilterParams.GradientColor obj) {
        Object objM20541a;
        AbstractC6405j.m14278f(obj, "obj");
        try {
            Method method = this.setGradientColorMethod;
            objM20541a = method != null ? method.invoke(this.instance, Integer.valueOf(obj.direction.getNumericType()), Float.valueOf(obj.percent), Float.valueOf(obj.pivotPercent), Float.valueOf(obj.pivotAlphaPercent), Float.valueOf(obj.controlP1), Float.valueOf(obj.controlP2), obj.colors) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setOffset(ImageFilterParams.OffsetTransition obj) {
        Object objM20541a;
        AbstractC6405j.m14278f(obj, "obj");
        try {
            Method method = this.setOffsetMethod;
            objM20541a = method != null ? method.invoke(this.instance, Integer.valueOf(obj.direction.getNumericType()), Float.valueOf(obj.percent)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setProportionalSaturation(float saturation) {
        Object objM20541a;
        try {
            Method method = this.setProportionalSaturationMethod;
            objM20541a = method != null ? method.invoke(this.instance, Float.valueOf(saturation)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }

    public final REImageFilter setSize(int width, int height) {
        Object objM20541a;
        try {
            Method method = this.setSizeMethod;
            objM20541a = method != null ? method.invoke(this.instance, Integer.valueOf(width), Integer.valueOf(height)) : null;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            thM14262a.printStackTrace();
        }
        return this;
    }
}
