package p542x6;

import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;

/* JADX INFO: renamed from: x6.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11618b {
    /* JADX INFO: renamed from: a */
    public static int m20912a(SidecarDeviceState sidecarDeviceState) {
        AbstractC6405j.m14278f(sidecarDeviceState, "sidecarDeviceState");
        try {
            try {
                return sidecarDeviceState.posture;
            } catch (NoSuchFieldError unused) {
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.Int");
                return ((Integer) objInvoke).intValue();
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m20913b(SidecarDeviceState sidecarDeviceState) {
        AbstractC6405j.m14278f(sidecarDeviceState, "sidecarDeviceState");
        int iM20912a = m20912a(sidecarDeviceState);
        if (iM20912a < 0 || iM20912a > 4) {
            return 0;
        }
        return iM20912a;
    }

    /* JADX INFO: renamed from: c */
    public static List m20914c(SidecarWindowLayoutInfo info) {
        C7339v c7339v = C7339v.f30921a;
        AbstractC6405j.m14278f(info, "info");
        try {
            try {
                List list = info.displayFeatures;
                return list == null ? c7339v : list;
            } catch (NoSuchFieldError unused) {
                Object objInvoke = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(info, null);
                AbstractC6405j.m14276d(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.window.sidecar.SidecarDisplayFeature>");
                return (List) objInvoke;
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m20915d(SidecarDeviceState sidecarDeviceState, int i11) {
        try {
            try {
                sidecarDeviceState.posture = i11;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        } catch (NoSuchFieldError unused2) {
            SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, Integer.valueOf(i11));
        }
    }
}
