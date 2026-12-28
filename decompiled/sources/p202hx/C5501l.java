package p202hx;

import java.util.ArrayList;
import kotlin.jvm.internal.AbstractC6405j;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC7022x;
import p432rv.EnumC9237z;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9196f;
import pw.C8334t0;
import pw.EnumC8297d0;

/* JADX INFO: renamed from: hx.l */
/* JADX INFO: loaded from: classes2.dex */
public final class C5501l implements InterfaceC5503n, InterfaceC5505p, InterfaceC5504o {

    /* JADX INFO: renamed from: b */
    public static final C5501l f25301b = new C5501l(0);

    /* JADX INFO: renamed from: c */
    public static final C5501l f25302c = new C5501l(1);

    /* JADX INFO: renamed from: d */
    public static final C5501l f25303d = new C5501l(2);

    /* JADX INFO: renamed from: e */
    public static final C5501l f25304e = new C5501l(3);

    /* JADX INFO: renamed from: f */
    public static final C5501l f25305f = new C5501l(4);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25306a;

    public /* synthetic */ C5501l(int i11) {
        this.f25306a = i11;
    }

    /* JADX INFO: renamed from: e */
    public static EnumC9237z m13027e(EnumC8297d0 enumC8297d0) {
        int i11 = enumC8297d0 == null ? -1 : AbstractC5514y.f25349a[enumC8297d0.ordinal()];
        if (i11 == 1) {
            return EnumC9237z.FINAL;
        }
        if (i11 == 2) {
            return EnumC9237z.OPEN;
        }
        if (i11 != 3) {
            return i11 != 4 ? EnumC9237z.FINAL : EnumC9237z.SEALED;
        }
        return EnumC9237z.ABSTRACT;
    }

    @Override // p202hx.InterfaceC5504o
    /* JADX INFO: renamed from: a */
    public void mo13028a(InterfaceC9190d interfaceC9190d) {
        if (interfaceC9190d == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1", "reportCannotInferVisibility"));
        }
    }

    @Override // p202hx.InterfaceC5503n
    /* JADX INFO: renamed from: b */
    public Boolean mo13029b() {
        switch (this.f25306a) {
            case 1:
                return null;
            default:
                return Boolean.TRUE;
        }
    }

    @Override // p202hx.InterfaceC5504o
    /* JADX INFO: renamed from: c */
    public void mo13030c(InterfaceC9196f interfaceC9196f, ArrayList arrayList) {
    }

    @Override // p202hx.InterfaceC5505p
    /* JADX INFO: renamed from: d */
    public AbstractC7022x mo13031d(C8334t0 proto, String flexibleId, AbstractC6977b0 lowerBound, AbstractC6977b0 upperBound) {
        AbstractC6405j.m14278f(proto, "proto");
        AbstractC6405j.m14278f(flexibleId, "flexibleId");
        AbstractC6405j.m14278f(lowerBound, "lowerBound");
        AbstractC6405j.m14278f(upperBound, "upperBound");
        throw new IllegalArgumentException("This method should not be used.");
    }
}
