package p404qs;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p355os.C7997u;

/* JADX INFO: renamed from: qs.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8688b extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: c */
    public static final C8688b f36497c;

    /* JADX INFO: renamed from: d */
    public static final C8688b f36498d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f36499b;

    static {
        int i11 = 2;
        f36497c = new C8688b(i11, 0);
        f36498d = new C8688b(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8688b(int i11, int i12) {
        super(i11);
        this.f36499b = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36499b) {
            case 0:
                CharSequence s5 = (CharSequence) obj;
                int iIntValue = ((Number) obj2).intValue();
                AbstractC6405j.m14278f(s5, "s");
                return Character.valueOf(s5.charAt(iIntValue));
            default:
                C7997u m9 = (C7997u) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                AbstractC6405j.m14278f(m9, "m");
                return Character.valueOf(m9.f33906a.charAt(iIntValue2));
        }
    }
}
