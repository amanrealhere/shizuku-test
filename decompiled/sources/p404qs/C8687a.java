package p404qs;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p355os.C7997u;

/* JADX INFO: renamed from: qs.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C8687a extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C8687a f36494c;

    /* JADX INFO: renamed from: d */
    public static final C8687a f36495d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f36496b;

    static {
        int i11 = 1;
        f36494c = new C8687a(i11, 0);
        f36495d = new C8687a(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8687a(int i11, int i12) {
        super(i11);
        this.f36496b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f36496b) {
            case 0:
                CharSequence it = (CharSequence) obj;
                AbstractC6405j.m14278f(it, "it");
                return Integer.valueOf(it.length());
            default:
                C7997u it2 = (C7997u) obj;
                AbstractC6405j.m14278f(it2, "it");
                return Integer.valueOf(it2.f33906a.length());
        }
    }
}
