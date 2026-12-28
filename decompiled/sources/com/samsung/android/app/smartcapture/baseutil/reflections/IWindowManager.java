package com.samsung.android.app.smartcapture.baseutil.reflections;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.IBinder;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class IWindowManager extends ClassReflector {

    public static class Stub {
        /* JADX INFO: renamed from: a */
        public static IWindowManager m6575a(IBinder iBinder) {
            return new IWindowManager(MethodReflector.m6576a("android.view.IWindowManager$Stub", "asInterface", new Class[]{IBinder.class}, iBinder));
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6573b(int i11) {
        int[] iArr = {1, 2, 4, 8, 16, 32};
        String[] strArr = {"INVALID_DISPLAY", "INVALID_SYSTEM_WINDOW", "INVALID_DEFAULT_TASK_DISPLAY_AREA", "EMPTY_BITMAP", "SECURE_FLAGS", "MDM_POLICY"};
        ArrayList arrayList = new ArrayList();
        for (int i12 = 0; i12 < 6; i12++) {
            if ((iArr[i12] & i11) != 0) {
                arrayList.add(strArr[i12]);
            }
        }
        if ((i11 & (-64)) != 0) {
            arrayList.add("UNKNOWN_BITS");
        }
        return arrayList.isEmpty() ? "UNSPECIFIED" : String.join("|", arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m6574c(int i11, int i12, boolean z9, Rect rect, int i13, int i14) {
        Class cls = Boolean.TYPE;
        Class cls2 = Integer.TYPE;
        Class[] clsArr = {cls2, cls2, cls, Rect.class, cls2, cls2, cls, cls};
        Integer numValueOf = Integer.valueOf(i11);
        Integer numValueOf2 = Integer.valueOf(i12);
        Boolean boolValueOf = Boolean.valueOf(z9);
        Integer numValueOf3 = Integer.valueOf(i13);
        Integer numValueOf4 = Integer.valueOf(i14);
        Boolean bool = Boolean.FALSE;
        Object objM6572a = m6572a("takeScreenshotToTargetWindow", clsArr, numValueOf, numValueOf2, boolValueOf, rect, numValueOf3, numValueOf4, bool, bool);
        if (objM6572a == null) {
            Log.m6507g("IWindowManager", "Screen capture failed: reason=RESULT_UNAVAILABLE displayId=" + i11 + " targetWindowType=" + i12);
            return null;
        }
        try {
            Object objInvoke = objM6572a.getClass().getMethod("getCapturedBitmap", null).invoke(objM6572a, null);
            if (objInvoke instanceof Bitmap) {
                return (Bitmap) objInvoke;
            }
            int iIntValue = ((Number) objM6572a.getClass().getMethod("getFailedReason", null).invoke(objM6572a, null)).intValue();
            Object objInvoke2 = objM6572a.getClass().getMethod("getSecuredWindowName", null).invoke(objM6572a, null);
            String str = objInvoke2 instanceof String ? (String) objInvoke2 : "";
            if (!str.matches("(?:[A-Za-z_][A-Za-z0-9_]*\\.)+[A-Za-z_][A-Za-z0-9_]*(?:/\\.?[A-Za-z_$][A-Za-z0-9_.$]*)?")) {
                str = "unavailable";
            }
            Log.m6507g("IWindowManager", "Screen capture failed: reason=" + m6573b(iIntValue) + " mask=0x" + Integer.toHexString(iIntValue) + " displayId=" + i11 + " targetWindowType=" + i12 + " blockingWindow=" + str);
            return null;
        } catch (ReflectiveOperationException | RuntimeException e2) {
            Log.m6507g("IWindowManager", "Screen capture failed: reason=RESULT_READ_FAILED exception=" + e2.getClass().getSimpleName() + " displayId=" + i11 + " targetWindowType=" + i12);
            return null;
        }
    }
}
