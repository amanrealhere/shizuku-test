package p244jq;

import kotlin.jvm.internal.AbstractC6405j;
import okhttp3.Call;
import p513vy.AbstractC10876o;
import p513vy.C10852a0;
import p513vy.C10869j;
import p624zy.C13226k;

/* JADX INFO: renamed from: jq.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6184d extends AbstractC10876o {
    @Override // p513vy.AbstractC10876o
    /* JADX INFO: renamed from: a */
    public final void mo13999a(Call call, C13226k connection) {
        C10852a0 c10852a0;
        C10869j c10869j;
        AbstractC6405j.m14278f(connection, "connection");
        if (AbstractC6185e.f27522e.get()) {
            synchronized (AbstractC6185e.f27520c) {
                c10852a0 = AbstractC6185e.f27521d;
            }
            if (c10852a0 == null || (c10869j = c10852a0.f43202b) == null) {
                return;
            }
            c10869j.m20249a();
        }
    }
}
