package p511vw;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: vw.l */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10833l extends AbstractC10831k implements InterfaceC10847x {

    /* JADX INFO: renamed from: b */
    public C10827i f43156b = C10827i.f43151c;

    /* JADX INFO: renamed from: c */
    public boolean f43157c;

    /* JADX INFO: renamed from: f */
    public final void m20208f(AbstractC10835m abstractC10835m) {
        C10812a0 c10812a0;
        if (!this.f43157c) {
            this.f43156b = this.f43156b.clone();
            this.f43157c = true;
        }
        C10827i c10827i = this.f43156b;
        C10827i c10827i2 = abstractC10835m.f43158a;
        c10827i.getClass();
        int i11 = 0;
        while (true) {
            c10812a0 = c10827i2.f43152a;
            if (i11 >= c10812a0.f43118b.size()) {
                break;
            }
            c10827i.m20205g((Map.Entry) c10812a0.f43118b.get(i11));
            i11++;
        }
        Iterator it = c10812a0.m20147c().iterator();
        while (it.hasNext()) {
            c10827i.m20205g((Map.Entry) it.next());
        }
    }
}
