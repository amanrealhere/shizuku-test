package p180h0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: h0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C5208h extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f24302b = 1;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5209i f24303c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f24304d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f24305e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5208h(int i11, C5209i c5209i, Object obj) {
        super(2);
        this.f24303c = c5209i;
        this.f24304d = i11;
        this.f24305e = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f24302b) {
            case 0:
                ((Number) obj2).intValue();
                int iM18758P = C9629d.m18758P(1);
                this.f24303c.m12672a(this.f24304d, this.f24305e, (C9663o) obj, iM18758P);
                break;
            default:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                } else {
                    this.f24303c.m12672a(this.f24304d, this.f24305e, c9663o, 0);
                }
                break;
        }
        return Unit.f28134a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5208h(C5209i c5209i, int i11, Object obj, int i12) {
        super(2);
        this.f24303c = c5209i;
        this.f24304d = i11;
        this.f24305e = obj;
    }
}
