package p163g0;

import p003a2.InterfaceC0039k0;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;

/* JADX INFO: renamed from: g0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C4946c implements InterfaceC4952e, InterfaceC4957g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23459a;

    /* JADX INFO: renamed from: b */
    public float f23460b;

    public /* synthetic */ C4946c(boolean z9) {
        this.f23459a = 4;
    }

    @Override // p163g0.InterfaceC4952e, p163g0.InterfaceC4957g
    /* JADX INFO: renamed from: a */
    public float mo12384a() {
        switch (this.f23459a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f23460b;
    }

    @Override // p163g0.InterfaceC4952e
    /* JADX INFO: renamed from: b */
    public void mo12385b(InterfaceC10641b interfaceC10641b, int i11, int[] iArr, EnumC10649j enumC10649j, int[] iArr2) {
        switch (this.f23459a) {
            case 0:
                if (enumC10649j != EnumC10649j.Ltr) {
                    AbstractC4961i.m12389a(i11, iArr, iArr2, true);
                } else {
                    AbstractC4961i.m12389a(i11, iArr, iArr2, false);
                }
                break;
            case 1:
                if (enumC10649j != EnumC10649j.Ltr) {
                    AbstractC4961i.m12392d(i11, iArr, iArr2, true);
                } else {
                    AbstractC4961i.m12392d(i11, iArr, iArr2, false);
                }
                break;
            case 2:
                if (enumC10649j != EnumC10649j.Ltr) {
                    AbstractC4961i.m12393e(i11, iArr, iArr2, true);
                } else {
                    AbstractC4961i.m12393e(i11, iArr, iArr2, false);
                }
                break;
            default:
                if (enumC10649j != EnumC10649j.Ltr) {
                    AbstractC4961i.m12394f(i11, iArr, iArr2, true);
                } else {
                    AbstractC4961i.m12394f(i11, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // p163g0.InterfaceC4957g
    /* JADX INFO: renamed from: c */
    public void mo12383c(int i11, InterfaceC0039k0 interfaceC0039k0, int[] iArr, int[] iArr2) {
        switch (this.f23459a) {
            case 0:
                AbstractC4961i.m12389a(i11, iArr, iArr2, false);
                break;
            case 1:
                AbstractC4961i.m12392d(i11, iArr, iArr2, false);
                break;
            case 2:
                AbstractC4961i.m12393e(i11, iArr, iArr2, false);
                break;
            default:
                AbstractC4961i.m12394f(i11, iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.f23459a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            case 3:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }

    public C4946c(int i11) {
        this.f23459a = i11;
        switch (i11) {
            case 1:
                this.f23460b = 0;
                break;
            case 2:
                this.f23460b = 0;
                break;
            case 3:
                this.f23460b = 0;
                break;
            case 4:
                this.f23460b = 0.0f;
                break;
            default:
                this.f23460b = 0;
                break;
        }
    }
}
