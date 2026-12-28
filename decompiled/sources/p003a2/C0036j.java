package p003a2;

import p042c2.EnumC1446l1;
import p042c2.EnumC1449m1;
import p494v2.C10640a;

/* JADX INFO: renamed from: a2.j */
/* JADX INFO: loaded from: classes.dex */
public final class C0036j implements InterfaceC0032h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f85a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0032h0 f86b;

    /* JADX INFO: renamed from: c */
    public final Enum f87c;

    /* JADX INFO: renamed from: d */
    public final Enum f88d;

    public /* synthetic */ C0036j(InterfaceC0032h0 interfaceC0032h0, Enum r5, Enum r11, int i11) {
        this.f85a = i11;
        this.f86b = interfaceC0032h0;
        this.f87c = r5;
        this.f88d = r11;
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: B */
    public final Object mo89B() {
        switch (this.f85a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f86b.mo89B();
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: R */
    public final int mo90R(int i11) {
        switch (this.f85a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f86b.mo90R(i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: d */
    public final int mo91d(int i11) {
        switch (this.f85a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f86b.mo91d(i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: w */
    public final int mo92w(int i11) {
        switch (this.f85a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f86b.mo92w(i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: x */
    public final int mo93x(int i11) {
        switch (this.f85a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.f86b.mo93x(i11);
    }

    @Override // p003a2.InterfaceC0032h0
    /* JADX INFO: renamed from: z */
    public final AbstractC0055s0 mo94z(long j11) {
        switch (this.f85a) {
            case 0:
                EnumC0044n enumC0044n = (EnumC0044n) this.f87c;
                EnumC0046o enumC0046o = (EnumC0046o) this.f88d;
                EnumC0046o enumC0046o2 = EnumC0046o.Width;
                InterfaceC0032h0 interfaceC0032h0 = this.f86b;
                if (enumC0046o == enumC0046o2) {
                    return new C0038k(enumC0044n == EnumC0044n.Max ? interfaceC0032h0.mo93x(C10640a.m19964g(j11)) : interfaceC0032h0.mo92w(C10640a.m19964g(j11)), C10640a.m19960c(j11) ? C10640a.m19964g(j11) : 32767, 0);
                }
                return new C0038k(C10640a.m19961d(j11) ? C10640a.m19965h(j11) : 32767, enumC0044n == EnumC0044n.Max ? interfaceC0032h0.mo91d(C10640a.m19965h(j11)) : interfaceC0032h0.mo90R(C10640a.m19965h(j11)), 0);
            case 1:
                EnumC0041l0 enumC0041l0 = (EnumC0041l0) this.f87c;
                EnumC0043m0 enumC0043m0 = (EnumC0043m0) this.f88d;
                EnumC0043m0 enumC0043m1 = EnumC0043m0.Width;
                InterfaceC0032h0 interfaceC0032h1 = this.f86b;
                if (enumC0043m0 == enumC0043m1) {
                    return new C0038k(enumC0041l0 == EnumC0041l0.Max ? interfaceC0032h1.mo93x(C10640a.m19964g(j11)) : interfaceC0032h1.mo92w(C10640a.m19964g(j11)), C10640a.m19960c(j11) ? C10640a.m19964g(j11) : 32767, 1);
                }
                return new C0038k(C10640a.m19961d(j11) ? C10640a.m19965h(j11) : 32767, enumC0041l0 == EnumC0041l0.Max ? interfaceC0032h1.mo91d(C10640a.m19965h(j11)) : interfaceC0032h1.mo90R(C10640a.m19965h(j11)), 1);
            default:
                EnumC1446l1 enumC1446l1 = (EnumC1446l1) this.f87c;
                EnumC1449m1 enumC1449m1 = (EnumC1449m1) this.f88d;
                EnumC1449m1 enumC1449m2 = EnumC1449m1.Width;
                InterfaceC0032h0 interfaceC0032h2 = this.f86b;
                if (enumC1449m1 == enumC1449m2) {
                    return new C0038k(enumC1446l1 == EnumC1446l1.Max ? interfaceC0032h2.mo93x(C10640a.m19964g(j11)) : interfaceC0032h2.mo92w(C10640a.m19964g(j11)), C10640a.m19960c(j11) ? C10640a.m19964g(j11) : 32767, 2);
                }
                return new C0038k(C10640a.m19961d(j11) ? C10640a.m19965h(j11) : 32767, enumC1446l1 == EnumC1446l1.Max ? interfaceC0032h2.mo91d(C10640a.m19965h(j11)) : interfaceC0032h2.mo90R(C10640a.m19965h(j11)), 2);
        }
    }
}
