package p208i2;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import lu.InterfaceC6856e;
import mu.AbstractC7332o;

/* JADX INFO: renamed from: i2.o */
/* JADX INFO: loaded from: classes.dex */
public final class C5618o extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: H */
    public static final C5618o f25631H;

    /* JADX INFO: renamed from: L */
    public static final C5618o f25632L;

    /* JADX INFO: renamed from: M */
    public static final C5618o f25633M;

    /* JADX INFO: renamed from: Q */
    public static final C5618o f25634Q;

    /* JADX INFO: renamed from: X */
    public static final C5618o f25635X;

    /* JADX INFO: renamed from: Y */
    public static final C5618o f25636Y;

    /* JADX INFO: renamed from: c */
    public static final C5618o f25637c;

    /* JADX INFO: renamed from: d */
    public static final C5618o f25638d;

    /* JADX INFO: renamed from: e */
    public static final C5618o f25639e;

    /* JADX INFO: renamed from: f */
    public static final C5618o f25640f;

    /* JADX INFO: renamed from: s */
    public static final C5618o f25641s;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25642b;

    static {
        int i11 = 2;
        f25637c = new C5618o(i11, 0);
        f25638d = new C5618o(i11, 1);
        f25639e = new C5618o(i11, 2);
        f25640f = new C5618o(i11, 3);
        f25641s = new C5618o(i11, 4);
        f25631H = new C5618o(i11, 5);
        f25632L = new C5618o(i11, 6);
        f25633M = new C5618o(i11, 7);
        f25634Q = new C5618o(i11, 8);
        f25635X = new C5618o(i11, 9);
        f25636Y = new C5618o(i11, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5618o(int i11, int i12) {
        super(i11);
        this.f25642b = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        InterfaceC6856e interfaceC6856e;
        switch (this.f25642b) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListM15766x0 = AbstractC7332o.m15766x0(list);
                arrayListM15766x0.addAll(list2);
                return arrayListM15766x0;
            case 1:
                return (Unit) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 3:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 4:
                C5609f c5609f = (C5609f) obj;
                int i11 = ((C5609f) obj2).f25586a;
                return c5609f;
            case 5:
                return (String) obj;
            case 6:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayListM15766x1 = AbstractC7332o.m15766x0(list3);
                arrayListM15766x1.addAll(list4);
                return arrayListM15766x1;
            case 7:
                Float f11 = (Float) obj;
                ((Number) obj2).floatValue();
                return f11;
            case 8:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 9:
                C5604a c5604a = (C5604a) obj;
                C5604a c5604a2 = (C5604a) obj2;
                if (c5604a == null || (str = c5604a.f25576a) == null) {
                    str = c5604a2.f25576a;
                }
                if (c5604a == null || (interfaceC6856e = c5604a.f25577b) == null) {
                    interfaceC6856e = c5604a2.f25577b;
                }
                return new C5604a(str, interfaceC6856e);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
