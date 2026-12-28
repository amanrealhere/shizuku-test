package p208i2;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.reflect.KProperty;
import mu.AbstractC7333p;

/* JADX INFO: renamed from: i2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C5614k extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25619b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f25620c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5614k(String str, int i11) {
        super(1);
        this.f25619b = i11;
        this.f25620c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f25619b;
        Unit unit = Unit.f28134a;
        String str = this.f25620c;
        switch (i11) {
            case 0:
                KProperty[] kPropertyArr = AbstractC5621r.f25675a;
                ((C5612i) obj).m13122f(C5619p.f25648a, AbstractC7333p.m15779i(str));
                break;
            default:
                KProperty[] kPropertyArr2 = AbstractC5621r.f25675a;
                C5622s c5622s = C5619p.f25651d;
                KProperty kProperty = AbstractC5621r.f25675a[2];
                c5622s.m13143a((C5612i) obj, str);
                break;
        }
        return unit;
    }
}
