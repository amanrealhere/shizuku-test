package p163g0;

import java.util.WeakHashMap;
import p003a2.InterfaceC0039k0;

/* JADX INFO: renamed from: g0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4943b implements InterfaceC4957g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23453a;

    public /* synthetic */ C4943b(int i11) {
        this.f23453a = i11;
    }

    /* JADX INFO: renamed from: b */
    public static final C4940a m12381b(int i11, String str) {
        WeakHashMap weakHashMap = C4942a1.f23432u;
        return new C4940a(i11, str);
    }

    /* JADX INFO: renamed from: d */
    public static final C4994y0 m12382d(int i11, String str) {
        WeakHashMap weakHashMap = C4942a1.f23432u;
        return new C4994y0(new C4953e0(0, 0, 0, 0), str);
    }

    @Override // p163g0.InterfaceC4957g
    /* JADX INFO: renamed from: c */
    public void mo12383c(int i11, InterfaceC0039k0 interfaceC0039k0, int[] iArr, int[] iArr2) {
        switch (this.f23453a) {
            case 0:
                AbstractC4961i.m12391c(i11, iArr, iArr2, false);
                break;
            default:
                AbstractC4961i.m12390b(iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.f23453a) {
            case 0:
                return "Arrangement#Bottom";
            case 1:
                return "Arrangement#Top";
            default:
                return super.toString();
        }
    }
}
