package p079d0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.reflect.KProperty;
import p200hv.C5475d;
import p208i2.AbstractC5621r;
import p208i2.C5608e;
import p208i2.C5612i;
import p208i2.C5619p;
import p208i2.C5622s;

/* JADX INFO: renamed from: d0.a1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3627a1 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ float f19580b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5475d f19581c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3627a1(float f11, C5475d c5475d) {
        super(1);
        this.f19580b = f11;
        this.f19581c = c5475d;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C5612i c5612i = (C5612i) obj;
        Float fValueOf = Float.valueOf(this.f19580b);
        C5475d c5475d = this.f19581c;
        float f11 = c5475d.f25221b;
        float f12 = c5475d.f25220a;
        if (f12 > f11) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + c5475d + '.');
        }
        if (c5475d.m13015a(fValueOf, Float.valueOf(f12)) && !c5475d.m13015a(Float.valueOf(f12), fValueOf)) {
            fValueOf = Float.valueOf(f12);
        } else if (c5475d.m13015a(Float.valueOf(f11), fValueOf) && !c5475d.m13015a(fValueOf, Float.valueOf(f11))) {
            fValueOf = Float.valueOf(f11);
        }
        C5608e c5608e = new C5608e(fValueOf.floatValue(), c5475d);
        KProperty[] kPropertyArr = AbstractC5621r.f25675a;
        C5622s c5622s = C5619p.f25650c;
        KProperty kProperty = AbstractC5621r.f25675a[1];
        c5622s.m13143a(c5612i, c5608e);
        return Unit.f28134a;
    }
}
