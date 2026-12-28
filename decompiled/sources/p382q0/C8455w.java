package p382q0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.reflect.KProperty;
import p208i2.AbstractC5621r;
import p208i2.C5612i;
import p208i2.C5619p;
import p208i2.C5622s;

/* JADX INFO: renamed from: q0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C8455w extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C8455w f35873c;

    /* JADX INFO: renamed from: d */
    public static final C8455w f35874d;

    /* JADX INFO: renamed from: e */
    public static final C8455w f35875e;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f35876b;

    static {
        int i11 = 1;
        f35873c = new C8455w(i11, 0);
        f35874d = new C8455w(i11, 1);
        f35875e = new C8455w(i11, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8455w(int i11, int i12) {
        super(i11);
        this.f35876b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f35876b;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                AbstractC5621r.m13142c((C5612i) obj, 0);
                break;
            case 1:
                AbstractC5621r.m13142c((C5612i) obj, 3);
                break;
            default:
                KProperty[] kPropertyArr = AbstractC5621r.f25675a;
                C5622s c5622s = C5619p.f25659l;
                KProperty kProperty = AbstractC5621r.f25675a[5];
                c5622s.m13143a((C5612i) obj, Boolean.TRUE);
                break;
        }
        return unit;
    }
}
