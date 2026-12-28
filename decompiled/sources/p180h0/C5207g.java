package p180h0;

import ac.C0222h;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p024b1.C0972b;
import p206i0.C5558h;
import p450t0.C9663o;

/* JADX INFO: renamed from: h0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C5207g extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5209i f24300b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f24301c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5207g(C5209i c5209i, int i11) {
        super(2);
        this.f24300b = c5209i;
        this.f24301c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9663o c9663o = (C9663o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
            c9663o.m18838L();
        } else {
            C5209i c5209i = this.f24300b;
            C0222h c0222h = c5209i.f24307b.f24299a;
            int i11 = this.f24301c;
            C5558h c5558hM540m = c0222h.m540m(i11);
            ((C0972b) c5558hM540m.f25462c.f22898c).mo373f(c5209i.f24308c, Integer.valueOf(i11 - c5558hM540m.f25460a), c9663o, 0);
        }
        return Unit.f28134a;
    }
}
