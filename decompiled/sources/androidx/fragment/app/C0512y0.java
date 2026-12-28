package androidx.fragment.app;

import com.samsung.android.ocr.AbstractC2834b;
import p600z.C12938f0;

/* JADX INFO: renamed from: androidx.fragment.app.y0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0512y0 {

    /* JADX INFO: renamed from: b */
    public static final C12938f0 f2098b = new C12938f0(0);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0441f1 f2099a;

    public C0512y0(AbstractC0441f1 abstractC0441f1) {
        this.f2099a = abstractC0441f1;
    }

    /* JADX INFO: renamed from: b */
    public static Class m1470b(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C12938f0 c12938f0 = f2098b;
        C12938f0 c12938f1 = (C12938f0) c12938f0.get(classLoader);
        if (c12938f1 == null) {
            c12938f1 = new C12938f0(0);
            c12938f0.put(classLoader, c12938f1);
        }
        Class cls = (Class) c12938f1.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c12938f1.put(str, cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: c */
    public static Class m1471c(ClassLoader classLoader, String str) {
        try {
            return m1470b(classLoader, str);
        } catch (ClassCastException e2) {
            throw new C0436e0(0, AbstractC2834b.m8493j("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e2);
        } catch (ClassNotFoundException e11) {
            throw new C0436e0(0, AbstractC2834b.m8493j("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }

    /* JADX INFO: renamed from: a */
    public final Fragment m1472a(String str) {
        return Fragment.instantiate(this.f2099a.f1892w.f2046b, str, null);
    }
}
