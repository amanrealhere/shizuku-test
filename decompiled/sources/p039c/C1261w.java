package p039c;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: c.w */
/* JADX INFO: loaded from: classes.dex */
public final class C1261w implements OnBackAnimationCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1259u f5237a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1259u f5238b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1260v f5239c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1260v f5240d;

    public C1261w(C1259u c1259u, C1259u c1259u2, C1260v c1260v, C1260v c1260v2) {
        this.f5237a = c1259u;
        this.f5238b = c1259u2;
        this.f5239c = c1260v;
        this.f5240d = c1260v2;
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        this.f5240d.invoke();
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.f5239c.invoke();
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent) {
        AbstractC6405j.m14278f(backEvent, "backEvent");
        this.f5238b.invoke(new C1235a(backEvent));
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent) {
        AbstractC6405j.m14278f(backEvent, "backEvent");
        this.f5237a.invoke(new C1235a(backEvent));
    }
}
