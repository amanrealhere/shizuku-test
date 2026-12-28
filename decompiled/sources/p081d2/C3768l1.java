package p081d2;

import java.lang.reflect.Method;
import p334o2.InterfaceC7772c;
import p405qu.InterfaceC8702f;
import p517w1.InterfaceC10907l;

/* JADX INFO: renamed from: d2.l1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3768l1 implements InterfaceC8702f, InterfaceC10907l, InterfaceC7772c, InterfaceC3811w1, InterfaceC3808v1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C3768l1 f20105a = new C3768l1();

    /* JADX INFO: renamed from: b */
    public static final C3757i2 f20106b = new C3757i2();

    /* JADX INFO: renamed from: a */
    public static final boolean m11106a() {
        Class cls = C3790r.f20161p3;
        try {
            if (C3790r.f20161p3 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C3790r.f20161p3 = cls2;
                C3790r.f20162q3 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C3790r.f20162q3;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
