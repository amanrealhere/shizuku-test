package p355os;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.reflect.KProperty;
import p208i2.AbstractC5611h;
import p208i2.AbstractC5621r;
import p208i2.C5604a;
import p208i2.C5612i;
import p208i2.C5619p;
import p382q0.C8386e2;
import p382q0.C8418m2;

/* JADX INFO: renamed from: os.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7970a extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f33841b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f33842c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f33843d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7970a(StringBuilder sb2, boolean z9) {
        super(1);
        this.f33843d = sb2;
        this.f33842c = z9;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f33841b;
        Object obj2 = this.f33843d;
        boolean z9 = this.f33842c;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                byte bByteValue = ((Number) obj).byteValue();
                StringBuilder sb2 = (StringBuilder) obj2;
                if (AbstractC7972b.f33844a.contains(Byte.valueOf(bByteValue)) || AbstractC7972b.f33847d.contains(Byte.valueOf(bByteValue))) {
                    sb2.append((char) bByteValue);
                } else if (z9 && bByteValue == 32) {
                    sb2.append('+');
                } else {
                    sb2.append(AbstractC7972b.m17038a(bByteValue));
                }
                break;
            default:
                C5612i c5612i = (C5612i) obj;
                if (!z9) {
                    KProperty[] kPropertyArr = AbstractC5621r.f25675a;
                    c5612i.m13122f(C5619p.f25656i, unit);
                }
                C8386e2 c8386e2 = new C8386e2((C8418m2) obj2, 1);
                KProperty[] kPropertyArr2 = AbstractC5621r.f25675a;
                c5612i.m13122f(AbstractC5611h.f25595g, new C5604a(null, c8386e2));
                break;
        }
        return unit;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7970a(boolean z9, C8418m2 c8418m2) {
        super(1);
        this.f33842c = z9;
        this.f33843d = c8418m2;
    }
}
