package p542x6;

import android.app.Activity;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.Log;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p044c4.InterfaceC1530a;
import p083d4.C3914v;
import p257k3.InterfaceC6319c;
import p471u6.C10044i;
import p499v8.C10725d;
import p542x6.C11623g;
import p542x6.C11625i;
import r50.C8886s;

/* JADX INFO: renamed from: x6.i */
/* JADX INFO: loaded from: classes.dex */
public final class C11625i implements InterfaceC11617a {

    /* JADX INFO: renamed from: a */
    public final SidecarInterface f45002a;

    /* JADX INFO: renamed from: b */
    public final C11623g f45003b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f45004c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f45005d;

    /* JADX INFO: renamed from: e */
    public C10725d f45006e;

    public C11625i(AbstractActivityC0464l0 abstractActivityC0464l0) {
        SidecarInterface sidecarInterfaceM20925a = AbstractC11624h.m20925a(abstractActivityC0464l0);
        C11623g c11623g = new C11623g();
        this.f45002a = sidecarInterfaceM20925a;
        this.f45003b = c11623g;
        this.f45004c = new LinkedHashMap();
        this.f45005d = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final C10044i m20927a(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        WindowManager.LayoutParams attributes;
        Window window = activity.getWindow();
        IBinder iBinder = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
        if (iBinder == null) {
            return new C10044i(C7339v.f30921a);
        }
        SidecarInterface sidecarInterface = this.f45002a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinder) : null;
        SidecarInterface sidecarInterface2 = this.f45002a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f45003b.m20923d(windowLayoutInfo, sidecarDeviceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m20928b(Activity activity) {
        SidecarInterface sidecarInterface;
        WindowManager.LayoutParams attributes;
        Window window = activity.getWindow();
        IBinder iBinder = (window == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
        if (iBinder == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f45002a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinder);
        }
        LinkedHashMap linkedHashMap = this.f45005d;
        InterfaceC1530a interfaceC1530a = (InterfaceC1530a) linkedHashMap.get(activity);
        if (interfaceC1530a != null) {
            if (activity instanceof InterfaceC6319c) {
                ((InterfaceC6319c) activity).mo1358o(interfaceC1530a);
            }
            linkedHashMap.remove(activity);
        }
        C10725d c10725d = this.f45006e;
        if (c10725d != null) {
            ReentrantLock reentrantLock = (ReentrantLock) c10725d.f42840c;
            reentrantLock.lock();
            try {
                ((WeakHashMap) c10725d.f42841d).put(activity, null);
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        LinkedHashMap linkedHashMap2 = this.f45004c;
        boolean z9 = linkedHashMap2.size() == 1;
        linkedHashMap2.remove(iBinder);
        if (!z9 || (sidecarInterface = this.f45002a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m20929c(IBinder iBinder, Activity activity) {
        SidecarInterface sidecarInterface;
        LinkedHashMap linkedHashMap = this.f45004c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f45002a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        if (linkedHashMap.size() == 1 && (sidecarInterface = this.f45002a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        C10725d c10725d = this.f45006e;
        if (c10725d != null) {
            c10725d.m20064f(activity, m20927a(activity));
        }
        LinkedHashMap linkedHashMap2 = this.f45005d;
        if (linkedHashMap2.get(activity) == null && (activity instanceof InterfaceC6319c)) {
            C3914v c3914v = new C3914v(1, this, activity);
            linkedHashMap2.put(activity, c3914v);
            ((InterfaceC6319c) activity).mo1348b(c3914v);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m20930d(C8886s c8886s) {
        this.f45006e = new C10725d(c8886s);
        SidecarInterface sidecarInterface = this.f45002a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f45003b, new SidecarInterface.SidecarCallback() { // from class: androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
                public void onDeviceStateChanged(SidecarDeviceState newDeviceState) {
                    SidecarInterface sidecarInterface2;
                    Window window;
                    WindowManager.LayoutParams attributes;
                    AbstractC6405j.m14278f(newDeviceState, "newDeviceState");
                    Collection<Activity> collectionValues = this.f3420a.f45004c.values();
                    C11625i c11625i = this.f3420a;
                    for (Activity activity : collectionValues) {
                        SidecarWindowLayoutInfo windowLayoutInfo = null;
                        IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                        if (iBinder != null && (sidecarInterface2 = c11625i.f45002a) != null) {
                            windowLayoutInfo = sidecarInterface2.getWindowLayoutInfo(iBinder);
                        }
                        C10725d c10725d = c11625i.f45006e;
                        if (c10725d != null) {
                            c10725d.m20064f(activity, c11625i.f45003b.m20923d(windowLayoutInfo, newDeviceState));
                        }
                    }
                }

                public void onWindowLayoutChanged(IBinder windowToken, SidecarWindowLayoutInfo newLayout) {
                    SidecarDeviceState sidecarDeviceState;
                    AbstractC6405j.m14278f(windowToken, "windowToken");
                    AbstractC6405j.m14278f(newLayout, "newLayout");
                    Activity activity = (Activity) this.f3420a.f45004c.get(windowToken);
                    if (activity == null) {
                        Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                        return;
                    }
                    C11625i c11625i = this.f3420a;
                    C11623g c11623g = c11625i.f45003b;
                    SidecarInterface sidecarInterface2 = c11625i.f45002a;
                    if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
                        sidecarDeviceState = new SidecarDeviceState();
                    }
                    C10044i c10044iM20923d = c11623g.m20923d(newLayout, sidecarDeviceState);
                    C10725d c10725d = this.f3420a.f45006e;
                    if (c10725d != null) {
                        c10725d.m20064f(activity, c10044iM20923d);
                    }
                }
            }));
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m20931e() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f45002a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!AbstractC6405j.m14274b(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f45002a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f45002a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f45002a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!AbstractC6405j.m14274b(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f45002a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!AbstractC6405j.m14274b(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f45002a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!AbstractC6405j.m14274b(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            AbstractC6405j.m14277e(rect, "displayFeature.rect");
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return true;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                AbstractC6405j.m14276d(objInvoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                if (arrayList.equals((List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }
}
