package p079d0;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.reflect.KProperty;
import mu.AbstractC7333p;
import p042c2.C1439j0;
import p208i2.AbstractC5621r;
import p208i2.C5612i;
import p208i2.C5619p;

/* JADX INFO: renamed from: d0.k */
/* JADX INFO: loaded from: classes.dex */
public final class C3653k extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C3653k f19671c;

    /* JADX INFO: renamed from: d */
    public static final C3653k f19672d;

    /* JADX INFO: renamed from: e */
    public static final C3653k f19673e;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f19674b;

    static {
        int i11 = 1;
        f19671c = new C3653k(i11, 0);
        f19672d = new C3653k(i11, 1);
        f19673e = new C3653k(i11, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3653k(int i11, int i12) {
        super(i11);
        this.f19674b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f19674b;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                ((C1439j0) obj).m3203a();
                return unit;
            case 1:
                return unit;
            case 2:
                return new C3642f1(((Number) obj).intValue());
            default:
                C5612i c5612i = (C5612i) obj;
                KProperty[] kPropertyArr = AbstractC5621r.f25675a;
                c5612i.m13122f(C5619p.f25648a, AbstractC7333p.m15779i(""));
                AbstractC5621r.m13142c(c5612i, 5);
                return unit;
        }
    }
}
