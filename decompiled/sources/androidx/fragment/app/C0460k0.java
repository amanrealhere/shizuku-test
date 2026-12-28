package androidx.fragment.app;

import android.view.View;
import android.view.Window;
import androidx.lifecycle.AbstractC0557q;
import androidx.lifecycle.C0534f1;
import androidx.lifecycle.InterfaceC0537g1;
import p039c.C1248j;
import p039c.C1264z;
import p039c.InterfaceC1238b0;
import p044c4.InterfaceC1530a;
import p083d4.InterfaceC3876g;
import p085d6.C3939e;
import p085d6.InterfaceC3941g;
import p133f.InterfaceC4452i;
import p232j3.InterfaceC6032i;
import p232j3.InterfaceC6033j;
import p257k3.InterfaceC6319c;
import p257k3.InterfaceC6320d;

/* JADX INFO: renamed from: androidx.fragment.app.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0460k0 extends AbstractC0484q0 implements InterfaceC6319c, InterfaceC6320d, InterfaceC6032i, InterfaceC6033j, InterfaceC0537g1, InterfaceC1238b0, InterfaceC4452i, InterfaceC3941g, InterfaceC0461k1, InterfaceC3876g {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractActivityC0464l0 f1946e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0460k0(AbstractActivityC0464l0 abstractActivityC0464l0) {
        super(abstractActivityC0464l0);
        this.f1946e = abstractActivityC0464l0;
    }

    @Override // p257k3.InterfaceC6320d
    /* JADX INFO: renamed from: a */
    public final void mo1347a(InterfaceC1530a interfaceC1530a) {
        this.f1946e.mo1347a(interfaceC1530a);
    }

    @Override // p257k3.InterfaceC6319c
    /* JADX INFO: renamed from: b */
    public final void mo1348b(InterfaceC1530a interfaceC1530a) {
        this.f1946e.mo1348b(interfaceC1530a);
    }

    @Override // p133f.InterfaceC4452i
    /* JADX INFO: renamed from: c */
    public final C1248j mo1349c() {
        return this.f1946e.f5206L;
    }

    @Override // p232j3.InterfaceC6032i
    /* JADX INFO: renamed from: d */
    public final void mo1350d(InterfaceC1530a interfaceC1530a) {
        this.f1946e.mo1350d(interfaceC1530a);
    }

    @Override // androidx.fragment.app.InterfaceC0461k1
    /* JADX INFO: renamed from: e */
    public final void mo1351e(Fragment fragment) {
    }

    @Override // p083d4.InterfaceC3876g
    /* JADX INFO: renamed from: f */
    public final void mo715f(C0509x0 c0509x0) {
        this.f1946e.mo715f(c0509x0);
    }

    @Override // androidx.fragment.app.AbstractC0476o0
    /* JADX INFO: renamed from: g */
    public final View mo1352g(int i11) {
        return this.f1946e.findViewById(i11);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final AbstractC0557q getLifecycle() {
        return this.f1946e.f1955n2;
    }

    @Override // p039c.InterfaceC1238b0
    public final C1264z getOnBackPressedDispatcher() {
        return this.f1946e.getOnBackPressedDispatcher();
    }

    @Override // p085d6.InterfaceC3941g
    public final C3939e getSavedStateRegistry() {
        return this.f1946e.f5216d.f20548b;
    }

    @Override // androidx.lifecycle.InterfaceC0537g1
    public final C0534f1 getViewModelStore() {
        return this.f1946e.getViewModelStore();
    }

    @Override // androidx.fragment.app.AbstractC0476o0
    /* JADX INFO: renamed from: h */
    public final boolean mo1353h() {
        Window window = this.f1946e.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p232j3.InterfaceC6033j
    /* JADX INFO: renamed from: i */
    public final void mo1354i(InterfaceC1530a interfaceC1530a) {
        this.f1946e.mo1354i(interfaceC1530a);
    }

    @Override // p232j3.InterfaceC6033j
    /* JADX INFO: renamed from: k */
    public final void mo1355k(InterfaceC1530a interfaceC1530a) {
        this.f1946e.mo1355k(interfaceC1530a);
    }

    @Override // p257k3.InterfaceC6320d
    /* JADX INFO: renamed from: l */
    public final void mo1356l(InterfaceC1530a interfaceC1530a) {
        this.f1946e.mo1356l(interfaceC1530a);
    }

    @Override // p083d4.InterfaceC3876g
    /* JADX INFO: renamed from: m */
    public final void mo720m(C0509x0 c0509x0) {
        this.f1946e.mo720m(c0509x0);
    }

    @Override // p232j3.InterfaceC6032i
    /* JADX INFO: renamed from: n */
    public final void mo1357n(InterfaceC1530a interfaceC1530a) {
        this.f1946e.mo1357n(interfaceC1530a);
    }

    @Override // p257k3.InterfaceC6319c
    /* JADX INFO: renamed from: o */
    public final void mo1358o(InterfaceC1530a interfaceC1530a) {
        this.f1946e.mo1358o(interfaceC1530a);
    }
}
