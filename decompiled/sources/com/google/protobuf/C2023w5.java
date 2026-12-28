package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0367i1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p036bq.C1192c;
import p511vw.AbstractC10811a;
import p511vw.AbstractC10835m;
import p511vw.C10827i;
import p511vw.C10837n;
import p511vw.EnumC10834l0;

/* JADX INFO: renamed from: com.google.protobuf.w5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2023w5 implements InterfaceC2011v5 {

    /* JADX INFO: renamed from: a */
    public final Iterator f8191a;

    /* JADX INFO: renamed from: b */
    public Map.Entry f8192b;

    public C2023w5(AbstractC10835m abstractC10835m) {
        Iterator it = ((C0367i1) abstractC10835m.f43158a.f43152a.entrySet()).iterator();
        this.f8191a = it;
        if (it.hasNext()) {
            this.f8192b = (Map.Entry) it.next();
        }
    }

    @Override // com.google.protobuf.InterfaceC2011v5
    /* JADX INFO: renamed from: a */
    public void mo4711a(int i11, AbstractC1993u abstractC1993u) {
        while (true) {
            Map.Entry entry = this.f8192b;
            if (entry == null || ((C1878k4) entry.getKey()).f7734d.f8154e >= i11) {
                return;
            }
            C1915n5.m4339w((C1878k4) this.f8192b.getKey(), this.f8192b.getValue(), abstractC1993u);
            Iterator it = this.f8191a;
            if (it.hasNext()) {
                this.f8192b = (Map.Entry) it.next();
            } else {
                this.f8192b = null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m4721b(int i11, C1192c c1192c) {
        while (true) {
            Map.Entry entry = this.f8192b;
            if (entry == null || ((C10837n) entry.getKey()).f43159a >= i11) {
                return;
            }
            C10837n c10837n = (C10837n) this.f8192b.getKey();
            Object value = this.f8192b.getValue();
            C10827i c10827i = C10827i.f43151c;
            EnumC10834l0 enumC10834l0 = c10837n.f43160b;
            int i12 = c10837n.f43159a;
            if (c10837n.f43161c) {
                for (Object obj : (List) value) {
                    if (enumC10834l0 == EnumC10834l0.GROUP) {
                        c1192c.m2876E(i12, 3);
                        ((AbstractC10811a) obj).mo17395f(c1192c);
                        c1192c.m2876E(i12, 4);
                    } else {
                        c1192c.m2876E(i12, enumC10834l0.m20210b());
                        C10827i.m20201k(c1192c, enumC10834l0, obj);
                    }
                }
            } else if (enumC10834l0 == EnumC10834l0.GROUP) {
                c1192c.m2876E(i12, 3);
                ((AbstractC10811a) value).mo17395f(c1192c);
                c1192c.m2876E(i12, 4);
            } else {
                c1192c.m2876E(i12, enumC10834l0.m20210b());
                C10827i.m20201k(c1192c, enumC10834l0, value);
            }
            Iterator it = this.f8191a;
            if (it.hasNext()) {
                this.f8192b = (Map.Entry) it.next();
            } else {
                this.f8192b = null;
            }
        }
    }

    public C2023w5(AbstractC2047y5 abstractC2047y5) {
        Iterator itM4348p = abstractC2047y5.f8317c.m4348p();
        this.f8191a = itM4348p;
        if (itM4348p.hasNext()) {
            this.f8192b = (Map.Entry) itM4348p.next();
        }
    }
}
