package p228j;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import ca.ExecutorC1613k;
import java.lang.ref.WeakReference;
import p600z.C12927a;
import p600z.C12937f;

/* JADX INFO: renamed from: j.u */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5964u {

    /* JADX INFO: renamed from: a */
    public static final ExecutorC5963t f26784a = new ExecutorC5963t(new ExecutorC1613k(1));

    /* JADX INFO: renamed from: b */
    public static final int f26785b = -100;

    /* JADX INFO: renamed from: c */
    public static Boolean f26786c = null;

    /* JADX INFO: renamed from: d */
    public static boolean f26787d = false;

    /* JADX INFO: renamed from: e */
    public static final C12937f f26788e = new C12937f(null);

    /* JADX INFO: renamed from: f */
    public static final Object f26789f = new Object();

    /* JADX INFO: renamed from: s */
    public static final Object f26790s = null;

    /* JADX INFO: renamed from: e */
    public static boolean m13671e(Context context) {
        if (f26786c == null) {
            try {
                int i11 = AbstractServiceC5949l0.f26723a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC5949l0.class), AbstractC5947k0.m13620a() | 128).metaData;
                if (bundle != null) {
                    f26786c = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f26786c = Boolean.FALSE;
            }
        }
        return f26786c.booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public static void m13672i(LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0) {
        synchronized (f26789f) {
            try {
                C12937f c12937f = f26788e;
                c12937f.getClass();
                C12927a c12927a = new C12927a(c12937f);
                while (c12927a.hasNext()) {
                    AbstractC5964u abstractC5964u = (AbstractC5964u) ((WeakReference) c12927a.next()).get();
                    if (abstractC5964u == layoutInflaterFactory2C5937f0 || abstractC5964u == null) {
                        c12927a.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo13589c();

    /* JADX INFO: renamed from: d */
    public abstract void mo13590d();

    /* JADX INFO: renamed from: f */
    public abstract void mo13591f();

    /* JADX INFO: renamed from: g */
    public abstract void mo13592g();

    /* JADX INFO: renamed from: h */
    public abstract void mo13593h();

    /* JADX INFO: renamed from: j */
    public abstract boolean mo13594j(int i11);

    /* JADX INFO: renamed from: k */
    public abstract void mo13595k(int i11);

    /* JADX INFO: renamed from: l */
    public abstract void mo13596l(View view);

    /* JADX INFO: renamed from: m */
    public abstract void mo13597m(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: n */
    public abstract void mo13598n(CharSequence charSequence);
}
