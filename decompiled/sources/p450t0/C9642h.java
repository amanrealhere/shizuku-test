package p450t0;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: t0.h */
/* JADX INFO: loaded from: classes.dex */
public final class C9642h extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: c */
    public static final C9642h f39803c;

    /* JADX INFO: renamed from: d */
    public static final C9642h f39804d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f39805b;

    static {
        int i11 = 2;
        f39803c = new C9642h(i11, 0);
        f39804d = new C9642h(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9642h(int i11, int i12) {
        super(i11);
        this.f39805b = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f39805b) {
            case 0:
                C9663o c9663o = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o.m18879x()) {
                    c9663o.m18838L();
                }
                break;
            default:
                C9663o c9663o2 = (C9663o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c9663o2.m18879x()) {
                    c9663o2.m18838L();
                }
                break;
        }
        return Unit.f28134a;
    }
}
