package com.samsung.android.app.smartcapture.baseutil.view;

import af.C0244b;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.baseutil.reflections.ServiceManager;
import com.samsung.android.app.smartcapture.baseutil.view.ExcludingScreenCapture;
import java.lang.ref.Reference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.function.ObjIntConsumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/view/ExcludingScreenCapture;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ExcludingScreenCapture {

    /* JADX INFO: renamed from: a */
    public static final ExcludingScreenCapture f13454a = new ExcludingScreenCapture();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f13455b;

    /* JADX INFO: renamed from: c */
    public static final C6866o f13456c;

    static {
        Logger.f13199a.getClass();
        f13455b = Logger.Companion.m6513b("ExcludingScreenCapture");
        f13456c = AbstractC11248pe.m20529b(new C0244b(27));
    }

    private ExcludingScreenCapture() {
    }

    /* JADX INFO: renamed from: a */
    public static Bitmap m6731a(Context context, SurfaceControl[] surfaceControlArr) {
        Pair pair;
        Class cls = (Class) f13456c.getValue();
        if (cls != null) {
            try {
                int displayId = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay().getDisplayId();
                if (DeviceUtils.m6323k0(context)) {
                    Rect rectM6336r = DeviceUtils.m6336r(context);
                    Rect rectM6721f = CaptureUtils.m6721f(context, new Rect(rectM6336r));
                    pair = rectM6721f.isEmpty() ? null : new Pair(rectM6721f, Float.valueOf(rectM6336r.width() / rectM6721f.width()));
                }
                Object objM6732b = m6732b(cls, displayId, surfaceControlArr, pair);
                if (objM6732b != null) {
                    try {
                        Object objInvoke = objM6732b.getClass().getMethod("asBitmap", null).invoke(objM6732b, null);
                        Bitmap bitmap = objInvoke instanceof Bitmap ? (Bitmap) objInvoke : null;
                        if (bitmap != null) {
                            Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                            bitmapCopy.setDensity((int) (context.getResources().getDisplayMetrics().density * 160.0f));
                            bitmap.recycle();
                            try {
                                Object objInvoke2 = objM6732b.getClass().getMethod("getHardwareBuffer", null).invoke(objM6732b, null);
                                HardwareBuffer hardwareBuffer = objInvoke2 instanceof HardwareBuffer ? (HardwareBuffer) objInvoke2 : null;
                                if (hardwareBuffer != null) {
                                    hardwareBuffer.close();
                                }
                            } catch (Throwable th2) {
                                AbstractC11267qe.m20541a(th2);
                            }
                            return bitmapCopy;
                        }
                        try {
                            Object objInvoke3 = objM6732b.getClass().getMethod("getHardwareBuffer", null).invoke(objM6732b, null);
                            HardwareBuffer hardwareBuffer2 = objInvoke3 instanceof HardwareBuffer ? (HardwareBuffer) objInvoke3 : null;
                            if (hardwareBuffer2 != null) {
                                hardwareBuffer2.close();
                                return null;
                            }
                        } catch (Throwable th3) {
                            AbstractC11267qe.m20541a(th3);
                        }
                    } catch (Throwable th4) {
                        try {
                            Object objInvoke4 = objM6732b.getClass().getMethod("getHardwareBuffer", null).invoke(objM6732b, null);
                            HardwareBuffer hardwareBuffer3 = objInvoke4 instanceof HardwareBuffer ? (HardwareBuffer) objInvoke4 : null;
                            if (hardwareBuffer3 != null) {
                                hardwareBuffer3.close();
                            }
                        } catch (Throwable th5) {
                            AbstractC11267qe.m20541a(th5);
                        }
                        throw th4;
                    }
                    f13455b.mo6510b(AbstractC10177l0.m19440f(e, "capture : "), new Object[0]);
                    return null;
                }
            } catch (Exception e2) {
                f13455b.mo6510b(AbstractC10177l0.m19440f(e2, "capture : "), new Object[0]);
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Object m6732b(Class cls, int i11, SurfaceControl[] surfaceControlArr, Pair pair) throws IllegalAccessException, InterruptedException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        Object objInvoke;
        Class cls2 = Integer.TYPE;
        Class<?> cls3 = Class.forName(cls.getName().concat("$CaptureArgs$Builder"));
        Object objNewInstance = cls3.getConstructor(null).newInstance(null);
        cls3.getMethod("setExcludeLayers", SurfaceControl[].class).invoke(objNewInstance, surfaceControlArr);
        if (pair != null) {
            Rect rect = (Rect) pair.f28131a;
            float fFloatValue = ((Number) pair.f28132b).floatValue();
            cls3.getMethod("setSourceCrop", Rect.class).invoke(objNewInstance, rect);
            cls3.getMethod("setFrameScale", Float.TYPE).invoke(objNewInstance, Float.valueOf(fFloatValue));
        }
        try {
            cls3.getMethod("setExclusionMask", cls2).invoke(objNewInstance, 15);
        } catch (Throwable th2) {
            AbstractC11267qe.m20541a(th2);
        }
        Object objInvoke2 = cls3.getMethod("build", null).invoke(objNewInstance, null);
        final Object[] objArr = new Object[1];
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        Object objNewProxyInstance = Proxy.newProxyInstance(ObjIntConsumer.class.getClassLoader(), new Class[]{ObjIntConsumer.class}, new InvocationHandler() { // from class: ej.b
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:32:0x006c  */
            /* JADX WARN: Code duplicated, block: B:35:0x0071 A[Catch: all -> 0x006a, TryCatch #0 {all -> 0x006a, blocks: (B:27:0x0059, B:29:0x0065, B:33:0x006d, B:35:0x0071, B:38:0x0077), top: B:52:0x0059 }] */
            /* JADX WARN: Code duplicated, block: B:36:0x0074  */
            /* JADX WARN: Code duplicated, block: B:38:0x0077 A[Catch: all -> 0x006a, TRY_LEAVE, TryCatch #0 {all -> 0x006a, blocks: (B:27:0x0059, B:29:0x0065, B:33:0x006d, B:35:0x0071, B:38:0x0077), top: B:52:0x0059 }] */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr2) {
                Object objInvoke3;
                HardwareBuffer hardwareBuffer;
                ExcludingScreenCapture excludingScreenCapture = ExcludingScreenCapture.f13454a;
                String name = method.getName();
                if (name != null) {
                    switch (name.hashCode()) {
                        case -1776922004:
                            if (name.equals("toString")) {
                                return "captureConsumer";
                            }
                            break;
                        case -1423461112:
                            if (name.equals("accept")) {
                                CountDownLatch countDownLatch2 = countDownLatch;
                                if (countDownLatch2.getCount() != 0) {
                                    objArr[0] = objArr2[0];
                                    if (objArr2[0] == null) {
                                        ExcludingScreenCapture.f13455b.mo6510b(AbstractC0073a.m158j(objArr2[1], "capture failed with "), new Object[0]);
                                    }
                                    countDownLatch2.countDown();
                                    return null;
                                }
                                ExcludingScreenCapture excludingScreenCapture2 = ExcludingScreenCapture.f13454a;
                                Object obj2 = objArr2[0];
                                excludingScreenCapture2.getClass();
                                if (obj2 == null) {
                                    objInvoke3 = null;
                                    if (objInvoke3 instanceof HardwareBuffer) {
                                        hardwareBuffer = (HardwareBuffer) objInvoke3;
                                    } else {
                                        hardwareBuffer = null;
                                    }
                                    if (hardwareBuffer != null) {
                                        hardwareBuffer.close();
                                    }
                                } else {
                                    try {
                                        Method method2 = obj2.getClass().getMethod("getHardwareBuffer", null);
                                        if (method2 != null) {
                                            objInvoke3 = method2.invoke(obj2, null);
                                        } else {
                                            objInvoke3 = null;
                                        }
                                        if (objInvoke3 instanceof HardwareBuffer) {
                                            hardwareBuffer = (HardwareBuffer) objInvoke3;
                                        } else {
                                            hardwareBuffer = null;
                                        }
                                        if (hardwareBuffer != null) {
                                            hardwareBuffer.close();
                                        }
                                    } catch (Throwable th3) {
                                        AbstractC11267qe.m20541a(th3);
                                    }
                                }
                            }
                            break;
                        case -1295482945:
                            if (name.equals("equals")) {
                                return Boolean.valueOf(objArr2[0] == obj);
                            }
                            break;
                        case 147696667:
                            if (name.equals("hashCode")) {
                                return Integer.valueOf(System.identityHashCode(obj));
                            }
                            break;
                    }
                }
                return null;
            }
        });
        Class<?> cls4 = Class.forName(cls.getName().concat("$ScreenCaptureListener"));
        Object objNewInstance2 = cls4.getConstructor(ObjIntConsumer.class).newInstance(objNewProxyInstance);
        IBinder iBinderM6595a = ServiceManager.m6595a();
        if (iBinderM6595a == null || (objInvoke = Class.forName("android.view.IWindowManager$Stub").getMethod("asInterface", IBinder.class).invoke(null, iBinderM6595a)) == null) {
            return null;
        }
        Class.forName("android.view.IWindowManager").getMethod("captureDisplay", cls2, Class.forName(cls.getName().concat("$CaptureArgs")), cls4).invoke(objInvoke, Integer.valueOf(i11), objInvoke2, objNewInstance2);
        boolean zAwait = countDownLatch.await(2L, TimeUnit.SECONDS);
        Reference.reachabilityFence(objNewProxyInstance);
        Reference.reachabilityFence(objNewInstance2);
        if (!zAwait) {
            f13455b.mo6510b("capture timed out", new Object[0]);
        }
        return objArr[0];
    }

    /* JADX INFO: renamed from: c */
    public static SurfaceControl m6733c(View view) {
        AbstractC6405j.m14278f(view, "view");
        try {
            Object objInvoke = View.class.getMethod("getViewRootImpl", null).invoke(view, null);
            if (objInvoke != null) {
                Object objInvoke2 = objInvoke.getClass().getMethod("getSurfaceControl", null).invoke(objInvoke, null);
                SurfaceControl surfaceControl = objInvoke2 instanceof SurfaceControl ? (SurfaceControl) objInvoke2 : null;
                if (surfaceControl != null && surfaceControl.isValid()) {
                    return surfaceControl;
                }
            }
            return null;
        } catch (Exception e2) {
            f13455b.mo6510b(AbstractC10177l0.m19440f(e2, "surfaceControlOf : "), new Object[0]);
            return null;
        }
    }
}
