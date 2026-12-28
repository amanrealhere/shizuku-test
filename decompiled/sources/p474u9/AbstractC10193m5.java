package p474u9;

import androidx.fragment.app.C0436e0;
import com.sec.spac.core.domain.model.ContentType;
import com.sec.spac.shaded.google.protobuf.AbstractC3455h0;
import fo.C4767d;
import fo.C4773f;
import fo.C4776g;
import fo.C4779h;
import fo.C4794m;
import fo.C4797n;
import fo.C4806q;
import fo.C4809r;
import p557xo.AbstractC12049m;
import p557xo.C12047k;
import p557xo.C12048l;
import p557xo.C12051o;
import p557xo.C12052p;
import p578y9.AbstractC12756zc;

/* JADX INFO: renamed from: u9.m5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10193m5 {
    /* JADX INFO: renamed from: a */
    public static void m19467a(C4767d c4767d, AbstractC12756zc abstractC12756zc) {
        AbstractC3455h0 abstractC3455h0M10466a;
        if (abstractC12756zc instanceof C12052p) {
            C4776g c4776gM12236v = C4779h.m12236v();
            String value = ContentType.TEXT.getValue();
            c4776gM12236v.m10468c();
            C4779h.m12233s((C4779h) c4776gM12236v.f19181b, value);
            C4806q c4806qM12263t = C4809r.m12263t();
            c4806qM12263t.m10468c();
            C4809r.m12262s((C4809r) c4806qM12263t.f19181b, "");
            C4809r c4809r = (C4809r) c4806qM12263t.m10466a();
            c4776gM12236v.m10468c();
            C4779h.m12234t((C4779h) c4776gM12236v.f19181b, c4809r);
            C4779h c4779h = (C4779h) c4776gM12236v.m10466a();
            c4767d.m10468c();
            C4773f.m12225t((C4773f) c4767d.f19181b, c4779h);
            return;
        }
        if (!(abstractC12756zc instanceof C12051o)) {
            throw new C0436e0(7);
        }
        for (AbstractC12049m abstractC12049m : ((C12051o) abstractC12756zc).f45896a) {
            C4776g c4776gM12236v2 = C4779h.m12236v();
            if (abstractC12049m instanceof C12048l) {
                String value2 = ContentType.TEXT.getValue();
                c4776gM12236v2.m10468c();
                C4779h.m12233s((C4779h) c4776gM12236v2.f19181b, value2);
                C4806q c4806qM12263t2 = C4809r.m12263t();
                String str = ((C12048l) abstractC12049m).f45888a;
                c4806qM12263t2.m10468c();
                C4809r.m12262s((C4809r) c4806qM12263t2.f19181b, str);
                C4809r c4809r2 = (C4809r) c4806qM12263t2.m10466a();
                c4776gM12236v2.m10468c();
                C4779h.m12234t((C4779h) c4776gM12236v2.f19181b, c4809r2);
                abstractC3455h0M10466a = c4776gM12236v2.m10466a();
            } else {
                if (!(abstractC12049m instanceof C12047k)) {
                    throw new C0436e0(7);
                }
                String value3 = ContentType.IMAGE.getValue();
                c4776gM12236v2.m10468c();
                C4779h.m12233s((C4779h) c4776gM12236v2.f19181b, value3);
                C4794m c4794mM12253u = C4797n.m12253u();
                String str2 = ((C12047k) abstractC12049m).f45887a;
                c4794mM12253u.m10468c();
                C4797n.m12251s((C4797n) c4794mM12253u.f19181b, str2);
                c4794mM12253u.m10468c();
                C4797n.m12252t((C4797n) c4794mM12253u.f19181b);
                C4797n c4797n = (C4797n) c4794mM12253u.m10466a();
                c4776gM12236v2.m10468c();
                C4779h.m12235u((C4779h) c4776gM12236v2.f19181b, c4797n);
                abstractC3455h0M10466a = c4776gM12236v2.m10466a();
            }
            c4767d.m10468c();
            C4773f.m12225t((C4773f) c4767d.f19181b, (C4779h) abstractC3455h0M10466a);
        }
    }
}
