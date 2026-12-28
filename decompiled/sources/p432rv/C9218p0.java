package p432rv;

import p159fx.InterfaceC4908d;
import p295lx.AbstractC7022x;

/* JADX INFO: renamed from: rv.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9218p0 implements InterfaceC4908d, InterfaceC9216o0 {

    /* JADX INFO: renamed from: b */
    public static final C9218p0 f38095b = new C9218p0(0);

    /* JADX INFO: renamed from: c */
    public static final C9218p0 f38096c = new C9218p0(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f38097a;

    public /* synthetic */ C9218p0(int i11) {
        this.f38097a = i11;
    }

    @Override // p159fx.InterfaceC4908d
    public AbstractC7022x getType() {
        switch (this.f38097a) {
            case 2:
                throw new IllegalStateException("This method should not be called");
            case 3:
                throw new IllegalStateException("This method should not be called");
            default:
                throw new IllegalStateException("This method should not be called");
        }
    }

    public String toString() {
        switch (this.f38097a) {
            case 6:
                return "NO_SOURCE";
            default:
                return super.toString();
        }
    }
}
