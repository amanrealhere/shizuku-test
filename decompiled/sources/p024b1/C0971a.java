package p024b1;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.InterfaceC4519l;
import p256k2.C6286c0;
import p382q0.AbstractC8429p1;
import p382q0.AbstractC8454v2;
import p450t0.C9629d;
import p450t0.C9638f1;
import p450t0.C9663o;
import p578y9.AbstractC12596qd;

/* JADX INFO: renamed from: b1.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0971a extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f4092b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f4093c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f4094d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f4095e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0971a(Object obj, C0972b c0972b, int i11, int i12) {
        super(2);
        this.f4092b = i12;
        this.f4095e = obj;
        this.f4093c = c0972b;
        this.f4094d = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f4092b) {
            case 0:
                ((Number) obj2).intValue();
                C0972b c0972b = (C0972b) this.f4093c;
                int iM18758P = C9629d.m18758P(this.f4094d) | 1;
                c0972b.m2510d(this.f4095e, (C9663o) obj, iM18758P);
                break;
            case 1:
                ((Number) obj2).intValue();
                AbstractC8429p1.m17519c((Function2) this.f4095e, (C0972b) this.f4093c, (C9663o) obj, C9629d.m18758P(this.f4094d | 1));
                break;
            case 2:
                ((Number) obj2).intValue();
                AbstractC8454v2.m17527a((C6286c0) this.f4093c, (Function2) this.f4095e, (C9663o) obj, C9629d.m18758P(this.f4094d | 1));
                break;
            case 3:
                ((Number) obj2).intValue();
                C9638f1[] c9638f1Arr = (C9638f1[]) this.f4093c;
                C9629d.m18761b((C9638f1[]) Arrays.copyOf(c9638f1Arr, c9638f1Arr.length), (Function2) this.f4095e, (C9663o) obj, C9629d.m18758P(this.f4094d | 1));
                break;
            case 4:
                ((Number) obj2).intValue();
                C9629d.m18760a((C9638f1) this.f4093c, (Function2) this.f4095e, (C9663o) obj, C9629d.m18758P(this.f4094d | 1));
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC12596qd.m22127b((InterfaceC4519l) this.f4095e, (C0972b) this.f4093c, (C9663o) obj, C9629d.m18758P(this.f4094d | 1));
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0971a(Object obj, Object obj2, int i11, int i12) {
        super(2);
        this.f4092b = i12;
        this.f4093c = obj;
        this.f4095e = obj2;
        this.f4094d = i11;
    }
}
