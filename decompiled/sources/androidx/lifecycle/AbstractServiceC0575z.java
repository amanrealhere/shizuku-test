package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.C0076d;

/* JADX INFO: renamed from: androidx.lifecycle.z */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceC0575z extends Service implements LifecycleOwner {

    /* JADX INFO: renamed from: a */
    public final C0076d f2230a = new C0076d(this);

    @Override // androidx.lifecycle.LifecycleOwner
    public final AbstractC0557q getLifecycle() {
        return (C0573y) this.f2230a.f178b;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC6405j.m14278f(intent, "intent");
        this.f2230a.m199B(EnumC0553o.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f2230a.m199B(EnumC0553o.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        EnumC0553o enumC0553o = EnumC0553o.ON_STOP;
        C0076d c0076d = this.f2230a;
        c0076d.m199B(enumC0553o);
        c0076d.m199B(EnumC0553o.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i11) {
        this.f2230a.m199B(EnumC0553o.ON_START);
        super.onStart(intent, i11);
    }
}
