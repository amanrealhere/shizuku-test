package p003a2;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import p494v2.EnumC10649j;
import p578y9.AbstractC12687ve;

/* JADX INFO: renamed from: a2.q */
/* JADX INFO: loaded from: classes.dex */
public final class C0050q implements InterfaceC0039k0, InterfaceC0042m {

    /* JADX INFO: renamed from: a */
    public final EnumC10649j f99a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC0042m f100b;

    public C0050q(InterfaceC0042m interfaceC0042m, EnumC10649j enumC10649j) {
        this.f99a = enumC10649j;
        this.f100b = interfaceC0042m;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: D */
    public final float mo115D(int i11) {
        return this.f100b.mo115D(i11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: E */
    public final float mo116E(float f11) {
        return this.f100b.mo116E(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: J */
    public final float mo117J() {
        return this.f100b.mo117J();
    }

    @Override // p003a2.InterfaceC0042m
    /* JADX INFO: renamed from: M */
    public final boolean mo111M() {
        return this.f100b.mo111M();
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: N */
    public final float mo118N(float f11) {
        return this.f100b.mo118N(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: T */
    public final int mo119T(float f11) {
        return this.f100b.mo119T(f11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: X */
    public final long mo120X(long j11) {
        return this.f100b.mo120X(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: Z */
    public final float mo121Z(long j11) {
        return this.f100b.mo121Z(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: b */
    public final float mo122b() {
        return this.f100b.mo122b();
    }

    @Override // p003a2.InterfaceC0042m
    public final EnumC10649j getLayoutDirection() {
        return this.f99a;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: j */
    public final long mo123j(float f11) {
        return this.f100b.mo123j(f11);
    }

    @Override // p003a2.InterfaceC0039k0
    /* JADX INFO: renamed from: n */
    public final InterfaceC0037j0 mo110n(int i11, int i12, Map map, Function1 function1) {
        if (i11 < 0) {
            i11 = 0;
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if ((i11 & (-16777216)) == 0 && ((-16777216) & i12) == 0) {
            return new C0048p(map, i11, i12);
        }
        AbstractC12687ve.m22203b("Size(" + i11 + " x " + i12 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: o */
    public final float mo124o(long j11) {
        return this.f100b.mo124o(j11);
    }

    @Override // p494v2.InterfaceC10641b
    /* JADX INFO: renamed from: y */
    public final long mo125y(float f11) {
        return this.f100b.mo125y(f11);
    }
}
