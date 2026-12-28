package p199hs;

import cz.C3590c0;
import h50.AbstractC5324b;
import j50.C6101b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6406k;
import p115e8.C4208e;
import p143f9.C4679l;

/* JADX INFO: renamed from: hs.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5463h extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public static final C5463h f25187b = new C5463h(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i11 = AbstractC5464i.f25188a;
        C4208e c4208e = new C4208e(15);
        try {
            return !(AbstractC5324b.m12801c() instanceof C6101b) ? new C3590c0(c4208e) : new C3590c0(new C4679l(Class.forName("android.util.Log"), c4208e));
        } catch (ClassNotFoundException unused) {
            return new C3590c0(c4208e);
        }
    }
}
