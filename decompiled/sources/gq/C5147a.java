package gq;

import b50.AbstractC1064d;
import c10.AbstractC1333b;
import com.sec.spac.shaded.google.protobuf.AbstractC3426a;
import com.sec.spac.shaded.google.protobuf.AbstractC3458i;
import com.sec.spac.shaded.google.protobuf.AbstractC3474m;
import com.sec.spac.shaded.google.protobuf.C3454h;
import com.sec.spac.shaded.google.protobuf.C3462j;
import com.sec.spac.shaded.google.protobuf.C3512w;
import fr.AbstractC4840c;
import fr.C4839b;
import h00.C5265x;
import io.grpc.Metadata;
import iq.C5825a;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.AbstractC6405j;
import p084d5.C3929c;
import p115e8.C4206c;
import p197ho.AbstractC5440j;
import p197ho.C5432b;
import p197ho.C5433c;
import p197ho.C5436f;
import p197ho.C5438h;
import p197ho.C5439i;
import p197ho.C5442l;
import p197ho.C5444n;
import p316n5.C7480a;
import p376pp.C8243b;
import p376pp.C8246e;
import p403qr.AbstractC8608a1;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.C8633i;
import p403qr.C8642l;
import p403qr.C8676w0;
import p403qr.EnumC8623e1;
import p504vm.C10762a;
import p560xr.AbstractC12084g;
import p560xr.C12079b;
import p566xx.AbstractC12172v;
import q00.AbstractC8471a;
import r00.C8821d;
import r00.C8822e;

/* JADX INFO: renamed from: gq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5147a extends AbstractC8618d {

    /* JADX INFO: renamed from: j */
    public final C7480a f24101j;

    /* JADX INFO: renamed from: k */
    public final C8610b f24102k;

    /* JADX INFO: renamed from: l */
    public final AbstractC8618d f24103l;

    /* JADX INFO: renamed from: m */
    public final String f24104m;

    /* JADX INFO: renamed from: n */
    public final Set f24105n;

    /* JADX INFO: renamed from: o */
    public final C4206c f24106o;

    /* JADX INFO: renamed from: p */
    public final C8642l f24107p;

    /* JADX INFO: renamed from: q */
    public AbstractC8618d f24108q;

    /* JADX INFO: renamed from: r */
    public C12079b f24109r;

    public C5147a(C7480a method, C8610b callOptions, AbstractC8618d next, C5825a c5825a, String str, String keyId, Set preEncryptedFieldNumbers) {
        AbstractC6405j.m14278f(method, "method");
        AbstractC6405j.m14278f(callOptions, "callOptions");
        AbstractC6405j.m14278f(next, "next");
        AbstractC6405j.m14278f(keyId, "keyId");
        AbstractC6405j.m14278f(preEncryptedFieldNumbers, "preEncryptedFieldNumbers");
        this.f24101j = method;
        this.f24102k = callOptions;
        this.f24103l = next;
        this.f24104m = keyId;
        this.f24105n = preEncryptedFieldNumbers;
        C8821d c8821d = new C8821d((short) 16);
        AbstractC1333b abstractC1333bM18069a = c8821d.m18069a(Base64.getDecoder().decode(str));
        Charset charset = StandardCharsets.UTF_8;
        C4206c c4206c = new C4206c(c8821d.m18070b(abstractC1333bM18069a, AbstractC8471a.m17564y(charset, "UTF_8", "application/ohttp-arcane", charset, "getBytes(...)")), c5825a);
        this.f24106o = c4206c;
        this.f24107p = new C8642l(15, c4206c);
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: F */
    public final void mo12612F(int i11) {
        AbstractC8618d abstractC8618d = this.f24108q;
        if (abstractC8618d != null) {
            abstractC8618d.mo12612F(i11);
        } else {
            AbstractC6405j.m14283k("ohttpCall");
            throw null;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: H */
    public final void mo12613H(Object obj) {
        AbstractC6405j.m14276d(obj, "null cannot be cast to non-null type com.google.protobuf.MessageLite");
        byte[] bArrM10433c = ((AbstractC3426a) obj).m10433c();
        try {
            Set targetFieldNumbers = this.f24105n;
            AbstractC6405j.m14278f(targetFieldNumbers, "targetFieldNumbers");
            C3462j c3462jM10642f = AbstractC3474m.m10642f(bArrM10433c, 0, bArrM10433c.length, false);
            while (!c3462jM10642f.mo10602e()) {
                int iMo10620x = c3462jM10642f.mo10620x();
                if (targetFieldNumbers.contains(Integer.valueOf(iMo10620x >>> 3))) {
                    C5432b c5432bM12968x = C5433c.m12968x();
                    C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArrM10433c.length, bArrM10433c);
                    c5432bM12968x.m10468c();
                    C5433c.m12966v((C5433c) c5432bM12968x.f19181b, c3454hM10582h);
                    C5433c c5433c = (C5433c) c5432bM12968x.m10466a();
                    C12079b c12079b = this.f24109r;
                    if (c12079b != null) {
                        c12079b.onNext(c5433c);
                        return;
                    } else {
                        AbstractC6405j.m14283k("ohttpRequestStream");
                        throw null;
                    }
                }
                c3462jM10642f.mo10589A(iMo10620x);
            }
            try {
                byte[] bArrM17789I = this.f24107p.m17789I(bArrM10433c);
                C5432b c5432bM12968x2 = C5433c.m12968x();
                C3454h c3454hM10582h2 = AbstractC3458i.m10582h(0, bArrM17789I.length, bArrM17789I);
                c5432bM12968x2.m10468c();
                C5433c.m12965u((C5433c) c5432bM12968x2.f19181b, c3454hM10582h2);
                C5433c c5433c2 = (C5433c) c5432bM12968x2.m10466a();
                C12079b c12079b2 = this.f24109r;
                if (c12079b2 != null) {
                    c12079b2.onNext(c5433c2);
                } else {
                    AbstractC6405j.m14283k("ohttpRequestStream");
                    throw null;
                }
            } catch (C5265x e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "Invalid Cypher Text";
                }
                throw new C8243b(800008, message, e2);
            }
        } catch (IOException e11) {
            String message2 = e11.getMessage();
            if (message2 == null) {
                message2 = "Unknown Field";
            }
            throw new C8246e(800009, e11, message2);
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: K */
    public final void mo12322K(AbstractC8618d responseListener, Metadata headers) {
        AbstractC6405j.m14278f(responseListener, "responseListener");
        AbstractC6405j.m14278f(headers, "headers");
        C10762a c10762a = new C10762a(this.f24106o, responseListener, this.f24101j);
        AbstractC8618d abstractC8618d = this.f24103l;
        C7480a c7480aM11360b = AbstractC5440j.f25150a;
        if (c7480aM11360b == null) {
            synchronized (AbstractC5440j.class) {
                try {
                    c7480aM11360b = AbstractC5440j.f25150a;
                    if (c7480aM11360b == null) {
                        C3929c c3929cM16005b = C7480a.m16005b();
                        c3929cM16005b.f20522d = EnumC8623e1.BIDI_STREAMING;
                        c3929cM16005b.f20523e = C7480a.m16004a("spac.ohttp_gateway.v1.api.OhttpGatewayService", "ExchangeOhttpStream");
                        c3929cM16005b.f20519a = true;
                        C5433c c5433cM12967w = C5433c.m12967w();
                        C3512w c3512w = AbstractC4840c.f23198a;
                        c3929cM16005b.f20520b = new C4839b(c5433cM12967w);
                        c3929cM16005b.f20521c = new C4839b(C5436f.m12970s());
                        c7480aM11360b = c3929cM16005b.m11360b();
                        AbstractC5440j.f25150a = c7480aM11360b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        AbstractC8618d abstractC8618dMo15618w = abstractC8618d.mo15618w(c7480aM11360b, this.f24102k);
        this.f24108q = abstractC8618dMo15618w;
        if (abstractC8618dMo15618w == null) {
            AbstractC6405j.m14283k("ohttpCall");
            throw null;
        }
        this.f24109r = AbstractC12084g.m21519a(abstractC8618dMo15618w, c10762a);
        byte[] bArrM2647h = AbstractC1064d.m2647h(((C8822e) ((C4206c) this.f24107p.f36396b).f21320b).f36786f);
        AbstractC6405j.m14277e(bArrM2647h, "getEncapsulation(...)");
        String str = this.f24104m;
        try {
            C5438h c5438hM12987x = C5439i.m12987x();
            c5438hM12987x.m10468c();
            C5439i.m12982s((C5439i) c5438hM12987x.f19181b, str);
            c5438hM12987x.m10468c();
            C5439i.m12984u((C5439i) c5438hM12987x.f19181b);
            c5438hM12987x.m10468c();
            C5439i.m12985v((C5439i) c5438hM12987x.f19181b);
            c5438hM12987x.m10468c();
            C5439i.m12986w((C5439i) c5438hM12987x.f19181b);
            C3454h c3454hM10582h = AbstractC3458i.m10582h(0, bArrM2647h.length, bArrM2647h);
            c5438hM12987x.m10468c();
            C5439i.m12983t((C5439i) c5438hM12987x.f19181b, c3454hM10582h);
            C5439i c5439i = (C5439i) c5438hM12987x.m10466a();
            C12079b c12079b = this.f24109r;
            if (c12079b == null) {
                AbstractC6405j.m14283k("ohttpRequestStream");
                throw null;
            }
            C5432b c5432bM12968x = C5433c.m12968x();
            c5432bM12968x.m10468c();
            C5433c.m12963s((C5433c) c5432bM12968x.f19181b, c5439i);
            c12079b.onNext(c5432bM12968x.m10466a());
            C7480a c7480a = this.f24101j;
            C5442l c5442lM12992v = C5444n.m12992v();
            String str2 = c7480a.f31295b;
            c5442lM12992v.m10468c();
            C5444n.m12989s((C5444n) c5442lM12992v.f19181b, str2);
            String strName = ((EnumC8623e1) c7480a.f31297d).name();
            c5442lM12992v.m10468c();
            C5444n.m12990t((C5444n) c5442lM12992v.f19181b, strName);
            HashMap map = new HashMap();
            for (String str3 : headers.m13228e()) {
                AbstractC6405j.m14275c(str3);
                if (!AbstractC12172v.m21686g(str3, "-bin", false)) {
                    C8633i c8633i = Metadata.f25846e;
                    BitSet bitSet = AbstractC8608a1.f36298d;
                    String str4 = (String) headers.m13226c(new C8676w0(str3, c8633i));
                    if (str4 != null) {
                        map.put(str3, str4);
                    }
                }
            }
            c5442lM12992v.m10468c();
            C5444n.m12991u((C5444n) c5442lM12992v.f19181b).putAll(map);
            C5444n c5444n = (C5444n) c5442lM12992v.m10466a();
            try {
                C12079b c12079b2 = this.f24109r;
                if (c12079b2 == null) {
                    AbstractC6405j.m14283k("ohttpRequestStream");
                    throw null;
                }
                C5432b c5432bM12968x2 = C5433c.m12968x();
                byte[] bArrM17789I = this.f24107p.m17789I(c5444n.m10433c());
                C3454h c3454hM10582h2 = AbstractC3458i.m10582h(0, bArrM17789I.length, bArrM17789I);
                c5432bM12968x2.m10468c();
                C5433c.m12964t((C5433c) c5432bM12968x2.f19181b, c3454hM10582h2);
                c12079b2.onNext(c5432bM12968x2.m10466a());
            } catch (C5265x e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "Invalid Cypher Text";
                }
                throw new C8243b(800008, message, e2);
            }
        } catch (NoSuchAlgorithmException e11) {
            String message2 = e11.getMessage();
            if (message2 == null) {
                message2 = "Invalid Algorithm";
            }
            throw new C8243b(800008, message2, e11);
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: h */
    public final void mo12614h(String str, Throwable th2) {
        AbstractC8618d abstractC8618d = this.f24108q;
        if (abstractC8618d != null) {
            abstractC8618d.mo12614h(str, th2);
        } else {
            AbstractC6405j.m14283k("ohttpCall");
            throw null;
        }
    }

    @Override // p403qr.AbstractC8618d
    /* JADX INFO: renamed from: q */
    public final void mo12615q() {
        C12079b c12079b = this.f24109r;
        if (c12079b != null) {
            c12079b.onCompleted();
        } else {
            AbstractC6405j.m14283k("ohttpRequestStream");
            throw null;
        }
    }
}
