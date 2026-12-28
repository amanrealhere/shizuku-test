package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p003a2.C0069z0;
import p085d6.C3939e;
import p085d6.InterfaceC3938d;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: androidx.lifecycle.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0570w0 implements InterfaceC3938d {

    /* JADX INFO: renamed from: a */
    public final C3939e f2209a;

    /* JADX INFO: renamed from: b */
    public boolean f2210b;

    /* JADX INFO: renamed from: c */
    public Bundle f2211c;

    /* JADX INFO: renamed from: d */
    public final C6866o f2212d;

    public C0570w0(C3939e savedStateRegistry, InterfaceC0537g1 interfaceC0537g1) {
        AbstractC6405j.m14278f(savedStateRegistry, "savedStateRegistry");
        this.f2209a = savedStateRegistry;
        this.f2212d = AbstractC11248pe.m20529b(new C0069z0(1, interfaceC0537g1));
    }

    @Override // p085d6.InterfaceC3938d
    /* JADX INFO: renamed from: a */
    public final Bundle mo1335a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2211c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((C0572x0) this.f2212d.getValue()).f2215b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo1335a = ((SavedStateHandle) entry.getValue()).f2112e.mo1335a();
            if (!AbstractC6405j.m14274b(bundleMo1335a, Bundle.EMPTY)) {
                bundle.putBundle(str, bundleMo1335a);
            }
        }
        this.f2210b = false;
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public final void m1527b() {
        if (this.f2210b) {
            return;
        }
        Bundle bundleM11370a = this.f2209a.m11370a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f2211c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (bundleM11370a != null) {
            bundle.putAll(bundleM11370a);
        }
        this.f2211c = bundle;
        this.f2210b = true;
    }
}
