package p081d2;

import android.view.View;
import androidx.fragment.app.C0468m0;
import androidx.lifecycle.EnumC0553o;
import androidx.lifecycle.InterfaceC0567v;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineStart;
import p021ay.AbstractC0878d0;
import p021ay.C0904m;
import p021ay.InterfaceC0898k;
import p040c0.C1277g;
import p203hy.C5518c;
import p450t0.C9653k1;

/* JADX INFO: renamed from: d2.n2 */
/* JADX INFO: loaded from: classes.dex */
public final class C3777n2 implements InterfaceC0567v {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5518c f20124a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3807v0 f20125b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C9653k1 f20126c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C6415t f20127d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ View f20128e;

    public C3777n2(C5518c c5518c, C3807v0 c3807v0, C9653k1 c9653k1, C6415t c6415t, View view) {
        this.f20124a = c5518c;
        this.f20125b = c3807v0;
        this.f20126c = c9653k1;
        this.f20127d = c6415t;
        this.f20128e = view;
    }

    @Override // androidx.lifecycle.InterfaceC0567v
    /* JADX INFO: renamed from: e */
    public final void mo1258e(LifecycleOwner lifecycleOwner, EnumC0553o enumC0553o) {
        boolean z9;
        int i11 = AbstractC3769l2.f20107a[enumC0553o.ordinal()];
        InterfaceC0898k interfaceC0898kM18815t = null;
        if (i11 == 1) {
            AbstractC0878d0.m2345C(this.f20124a, null, CoroutineStart.UNDISPATCHED, new C1277g(this.f20127d, this.f20126c, lifecycleOwner, this, this.f20128e, null, 1), 1);
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                if (i11 != 4) {
                    return;
                }
                this.f20126c.m18814s();
                return;
            } else {
                C9653k1 c9653k1 = this.f20126c;
                synchronized (c9653k1.f39838b) {
                    c9653k1.f39853q = true;
                }
                return;
            }
        }
        C3807v0 c3807v0 = this.f20125b;
        if (c3807v0 != null) {
            C0468m0 c0468m0 = (C0468m0) c3807v0.f20292c;
            synchronized (c0468m0.f1981c) {
                try {
                    synchronized (c0468m0.f1981c) {
                        z9 = c0468m0.f1980b;
                    }
                    if (!z9) {
                        ArrayList arrayList = (ArrayList) c0468m0.f1982d;
                        c0468m0.f1982d = (ArrayList) c0468m0.f1983e;
                        c0468m0.f1983e = arrayList;
                        c0468m0.f1980b = true;
                        int size = arrayList.size();
                        for (int i12 = 0; i12 < size; i12++) {
                            ((Continuation) arrayList.get(i12)).resumeWith(Unit.f28134a);
                        }
                        arrayList.clear();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C9653k1 c9653k2 = this.f20126c;
        synchronized (c9653k2.f39838b) {
            if (c9653k2.f39853q) {
                c9653k2.f39853q = false;
                interfaceC0898kM18815t = c9653k2.m18815t();
            }
        }
        if (interfaceC0898kM18815t != null) {
            ((C0904m) interfaceC0898kM18815t).resumeWith(Unit.f28134a);
        }
    }
}
