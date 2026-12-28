package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p040c0.C1302s0;
import p042c2.AbstractC1426f;
import p115e8.C4206c;
import p134f0.C4462i;
import p363p0.AbstractC8089o;
import p363p0.AbstractC8090p;
import p363p0.AbstractC8094t;
import p363p0.C8076b;
import p363p0.C8077c;

/* JADX INFO: renamed from: q0.n0 */
/* JADX INFO: loaded from: classes.dex */
public final class C8420n0 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35714b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8424o0 f35715c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8420n0(C8424o0 c8424o0, int i11) {
        super(0);
        this.f35714b = i11;
        this.f35715c = c8424o0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = this.f35714b;
        C8424o0 c8424o0 = this.f35715c;
        switch (i11) {
            case 0:
                return AbstractC8468z0.f35931a;
            default:
                if (((C8464y0) AbstractC1426f.m3124i(c8424o0, AbstractC8366a1.f35422b)) == null) {
                    AbstractC8090p abstractC8090p = c8424o0.f35743l2;
                    if (abstractC8090p != null) {
                        c8424o0.m3265w0(abstractC8090p);
                    }
                } else if (c8424o0.f35743l2 == null) {
                    C4206c c4206c = new C4206c(27, c8424o0);
                    C8420n0 c8420n0 = new C8420n0(c8424o0, 0);
                    C4462i c4462i = c8424o0.f35739h2;
                    boolean z9 = c8424o0.f35740i2;
                    float f11 = c8424o0.f35741j2;
                    C1302s0 c1302s0 = AbstractC8089o.f34201a;
                    AbstractC8090p c8077c = AbstractC8094t.f34216a ? new C8077c(c4462i, z9, f11, c4206c, c8420n0) : new C8076b(c4462i, z9, f11, c4206c, c8420n0);
                    c8424o0.m3264v0(c8077c);
                    c8424o0.f35743l2 = c8077c;
                }
                return Unit.f28134a;
        }
    }
}
