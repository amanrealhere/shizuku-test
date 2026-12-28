package p430rr;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;

/* JADX INFO: renamed from: rr.o2 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9073o2 extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C9094r2 f37641j;

    public C9073o2(C9094r2 c9094r2) {
        this.f37641j = c9094r2;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: g */
    public final String mo15617g() {
        return this.f37641j.f37706k;
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: w */
    public final AbstractC8618d mo15618w(C7480a c7480a, C8610b c8610b) {
        C9122v2 c9122v2 = this.f37641j.f37708m;
        Logger logger = C9122v2.f37803o0;
        Executor executor = c8610b.f36306b;
        if (executor == null) {
            executor = c9122v2.f37860s;
        }
        C9119v c9119v = new C9119v(c7480a, executor, c8610b, c9122v2.f37851l0, c9122v2.f37829S ? null : this.f37641j.f37708m.f37858q.f37571a.mo18264Q(), this.f37641j.f37708m.f37832V);
        c9119v.f37778w = this.f37641j.f37708m.f37866y;
        return c9119v;
    }
}
