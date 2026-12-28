package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.C7339v;
import p235j6.C6105a;
import p235j6.InterfaceC6106b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m14256d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Lj6/b;", "Landroidx/lifecycle/LifecycleOwner;", "<init>", "()V", "lifecycle-process_release"}, m14257k = 1, m14258mv = {1, 8, 0}, m14260xi = 48)
public final class ProcessLifecycleInitializer implements InterfaceC6106b {
    @Override // p235j6.InterfaceC6106b
    /* JADX INFO: renamed from: a */
    public final List mo1244a() {
        return C7339v.f30921a;
    }

    @Override // p235j6.InterfaceC6106b
    public final Object create(Context context) {
        AbstractC6405j.m14278f(context, "context");
        C6105a c6105aM13879c = C6105a.m13879c(context);
        AbstractC6405j.m14277e(c6105aM13879c, "getInstance(context)");
        if (!c6105aM13879c.f27198b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC0565u.f2204a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            AbstractC6405j.m14276d(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0563t());
        }
        C0546k0 c0546k0 = C0546k0.f2156H;
        c0546k0.getClass();
        c0546k0.f2161e = new Handler();
        c0546k0.f2162f.m1531e(EnumC0553o.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC6405j.m14276d(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C0544j0(c0546k0));
        return c0546k0;
    }
}
