package p003a2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p041c1.C1323h;
import p135f1.InterfaceC4519l;
import p206i0.C5563j0;
import p450t0.C9629d;
import p450t0.C9663o;
import p572y2.C12254k;
import p578y9.AbstractC12596qd;

/* JADX INFO: renamed from: a2.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0012a1 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f37b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f38c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f39d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f40e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Object f41f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0012a1(Object obj, Object obj2, Object obj3, int i11, int i12) {
        super(2);
        this.f37b = i12;
        this.f39d = obj;
        this.f40e = obj2;
        this.f41f = obj3;
        this.f38c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f37b) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC0015b1.m58b((C0024e1) this.f39d, (InterfaceC4519l) this.f40e, (Function2) this.f41f, (C9663o) obj, C9629d.m18758P(this.f38c | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                C0972b c0972b = (C0972b) this.f39d;
                int iM18758P = C9629d.m18758P(this.f38c) | 1;
                c0972b.m2509a(this.f40e, this.f41f, (C9663o) obj, iM18758P);
                break;
            case 2:
                ((Number) obj2).intValue();
                C1323h c1323h = (C1323h) this.f39d;
                C0972b c0972b2 = (C0972b) this.f41f;
                int iM18758P2 = C9629d.m18758P(this.f38c | 1);
                c1323h.mo3037d(this.f40e, c0972b2, (C9663o) obj, iM18758P2);
                break;
            case 3:
                ((Number) obj2).intValue();
                C5563j0 c5563j0 = (C5563j0) this.f39d;
                C0972b c0972b3 = (C0972b) this.f41f;
                int iM18758P3 = C9629d.m18758P(this.f38c | 1);
                c5563j0.mo3037d(this.f40e, c0972b3, (C9663o) obj, iM18758P3);
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC12596qd.m22126a((Function0) this.f39d, (C12254k) this.f40e, (C0972b) this.f41f, (C9663o) obj, C9629d.m18758P(this.f38c | 1));
                break;
        }
        return Unit.f28134a;
    }
}
