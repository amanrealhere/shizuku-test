package p086d7;

import android.net.ConnectivityManager;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0154r0;
import p106dy.EnumC4052c;
import p114e7.InterfaceC4201d;
import p131ey.C4366c;
import p187h7.C5349r;
import p405qu.C8703g;
import p606z6.C13032e;

/* JADX INFO: renamed from: d7.d */
/* JADX INFO: loaded from: classes.dex */
public final class C3946d implements InterfaceC4201d {

    /* JADX INFO: renamed from: a */
    public final ConnectivityManager f20555a;

    public C3946d(ConnectivityManager connectivityManager) {
        this.f20555a = connectivityManager;
    }

    @Override // p114e7.InterfaceC4201d
    /* JADX INFO: renamed from: a */
    public final C4366c mo11377a(C13032e constraints) {
        AbstractC6405j.m14278f(constraints, "constraints");
        return new C4366c(new C0154r0(constraints, this, (Continuation) null, 8), C8703g.f36530a, -2, EnumC4052c.SUSPEND);
    }

    @Override // p114e7.InterfaceC4201d
    /* JADX INFO: renamed from: b */
    public final boolean mo11378b(C5349r workSpec) {
        AbstractC6405j.m14278f(workSpec, "workSpec");
        return workSpec.f24779j.m22532a() != null;
    }
}
