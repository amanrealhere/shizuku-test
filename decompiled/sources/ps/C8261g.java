package ps;

import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: ps.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C8261g extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: c */
    public static final C8261g f34807c;

    /* JADX INFO: renamed from: d */
    public static final C8261g f34808d;

    /* JADX INFO: renamed from: e */
    public static final C8261g f34809e;

    /* JADX INFO: renamed from: f */
    public static final C8261g f34810f;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f34811b;

    static {
        int i11 = 2;
        f34807c = new C8261g(i11, 0);
        f34808d = new C8261g(i11, 1);
        f34809e = new C8261g(i11, 2);
        f34810f = new C8261g(i11, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8261g(int i11, int i12) {
        super(i11);
        this.f34811b = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f34811b) {
            case 0:
                Pair t5 = (Pair) obj;
                int iIntValue = ((Number) obj2).intValue();
                AbstractC6405j.m14278f(t5, "t");
                return Character.valueOf(((String) t5.f28131a).charAt(iIntValue));
            case 1:
                ((Character) obj).getClass();
                ((Number) obj2).intValue();
                return Boolean.FALSE;
            case 2:
                ((Character) obj).getClass();
                ((Number) obj2).intValue();
                return Boolean.FALSE;
            default:
                char cCharValue = ((Character) obj).charValue();
                ((Number) obj2).intValue();
                return Boolean.valueOf(cCharValue == ' ');
        }
    }
}
