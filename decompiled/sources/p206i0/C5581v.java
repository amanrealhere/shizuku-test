package p206i0;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import p003a2.InterfaceC0027f1;
import p003a2.InterfaceC0037j0;
import p003a2.InterfaceC0039k0;
import p180h0.C5209i;
import p494v2.EnumC10649j;

/* JADX INFO: renamed from: i0.v */
/* JADX INFO: loaded from: classes.dex */
public final class C5581v implements InterfaceC0039k0 {

    /* JADX INFO: renamed from: a */
    public final C5577r f25521a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0027f1 f25522b;

    /* JADX INFO: renamed from: c */
    public final C5209i f25523c;

    /* JADX INFO: renamed from: d */
    public final HashMap f25524d = new HashMap();

    public C5581v(C5577r c5577r, InterfaceC0027f1 interfaceC0027f1) {
        this.f25521a = c5577r;
        this.f25522b = interfaceC0027f1;
        this.f25523c = (C5209i) c5577r.f25509b.invoke();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: D */
    public final float mo115D(int i11) {
        return this.f25522b.mo115D(i11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: E */
    public final float mo116E(float f11) {
        return this.f25522b.mo116E(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f25522b.mo117J();
    }

    @Override // p003a2.InterfaceC0042m
    /* JADX INFO: renamed from: M */
    public final boolean mo111M() {
        return this.f25522b.mo111M();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: N */
    public final float mo118N(float f11) {
        return this.f25522b.mo118N(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: T */
    public final int mo119T(float f11) {
        return this.f25522b.mo119T(f11);
    }

    @Override // p003a2.InterfaceC0039k0
    /* JADX INFO: renamed from: U */
    public final InterfaceC0037j0 mo109U(int i11, int i12, Map map, Function1 function1) {
        return this.f25522b.mo109U(i11, i12, map, function1);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: X */
    public final long mo120X(long j11) {
        return this.f25522b.mo120X(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: Z */
    public final float mo121Z(long j11) {
        return this.f25522b.mo121Z(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f25522b.mo122b();
    }

    @Override // p003a2.InterfaceC0042m
    public final EnumC10649j getLayoutDirection() {
        return this.f25522b.getLayoutDirection();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: j */
    public final long mo123j(float f11) {
        return this.f25522b.mo123j(f11);
    }

    @Override // p003a2.InterfaceC0039k0
    /* JADX INFO: renamed from: n */
    public final InterfaceC0037j0 mo110n(int i11, int i12, Map map, Function1 function1) {
        return this.f25522b.mo110n(i11, i12, map, function1);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: o */
    public final float mo124o(long j11) {
        return this.f25522b.mo124o(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: y */
    public final long mo125y(float f11) {
        return this.f25522b.mo125y(f11);
    }
}
