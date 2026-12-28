package bo;

import androidx.datastore.preferences.protobuf.C0394r1;
import com.sec.spac.shaded.google.protobuf.C3512w;
import fr.AbstractC4840c;
import fr.C4839b;
import io.C5690c;
import io.C5692e;
import kn.AbstractC6381g;
import kn.C6377c;
import kn.C6380f;
import p081d2.AbstractC3726b;
import p084d5.C3929c;
import p243jn.AbstractC6161j;
import p243jn.C6157f;
import p243jn.C6160i;
import p263kd.C6359a;
import p316n5.C7480a;
import p403qr.AbstractC8618d;
import p403qr.C8610b;
import p403qr.EnumC8623e1;
import p500v9.C10736h;
import p560xr.AbstractC12078a;
import p560xr.AbstractC12084g;
import p578y9.AbstractC12754za;

/* JADX INFO: renamed from: bo.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C1156g extends AbstractC12078a {

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f5028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1156g(AbstractC8618d abstractC8618d, C8610b c8610b, int i11) {
        super(abstractC8618d, c8610b);
        this.f5028d = i11;
    }

    /* JADX INFO: renamed from: A */
    public C5692e m2820A(C5690c c5690c) {
        AbstractC8618d abstractC8618d = (AbstractC8618d) this.f19914b;
        C7480a c7480aM11360b = C0394r1.f1720b;
        if (c7480aM11360b == null) {
            synchronized (C0394r1.class) {
                try {
                    c7480aM11360b = C0394r1.f1720b;
                    if (c7480aM11360b == null) {
                        C3929c c3929cM16005b = C7480a.m16005b();
                        c3929cM16005b.f20522d = EnumC8623e1.UNARY;
                        c3929cM16005b.f20523e = C7480a.m16004a("spac.policy.v1.api.PolicyService", "GetPolicies");
                        c3929cM16005b.f20519a = true;
                        C5690c c5690cM13205s = C5690c.m13205s();
                        C3512w c3512w = AbstractC4840c.f23198a;
                        c3929cM16005b.f20520b = new C4839b(c5690cM13205s);
                        c3929cM16005b.f20521c = new C4839b(C5692e.m13207s());
                        c7480aM11360b = c3929cM16005b.m11360b();
                        C0394r1.f1720b = c7480aM11360b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (C5692e) AbstractC12084g.m21520b(abstractC8618d, c7480aM11360b, (C8610b) this.f19915c, c5690c);
    }

    /* JADX INFO: renamed from: B */
    public C6380f m2821B(C6377c c6377c) {
        AbstractC8618d abstractC8618d = (AbstractC8618d) this.f19914b;
        C7480a c7480aM11360b = AbstractC6381g.f28122a;
        if (c7480aM11360b == null) {
            synchronized (AbstractC6381g.class) {
                try {
                    c7480aM11360b = AbstractC6381g.f28122a;
                    if (c7480aM11360b == null) {
                        C3929c c3929cM16005b = C7480a.m16005b();
                        c3929cM16005b.f20522d = EnumC8623e1.UNARY;
                        c3929cM16005b.f20523e = C7480a.m16004a("scs.token.ScsToken", "ScsTokenCreate");
                        c3929cM16005b.f20519a = true;
                        c3929cM16005b.f20520b = AbstractC12754za.m22255a(C6377c.f28106f);
                        c3929cM16005b.f20521c = AbstractC12754za.m22255a(C6380f.f28115L);
                        c3929cM16005b.f20524f = new C10736h(9);
                        c7480aM11360b = c3929cM16005b.m11360b();
                        AbstractC6381g.f28122a = c7480aM11360b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (C6380f) AbstractC12084g.m21520b(abstractC8618d, c7480aM11360b, (C8610b) this.f19915c, c6377c);
    }

    @Override // p081d2.AbstractC3726b
    /* JADX INFO: renamed from: d */
    public final AbstractC3726b mo2822d(AbstractC8618d abstractC8618d, C8610b c8610b) {
        switch (this.f5028d) {
            case 0:
                return new C1156g(abstractC8618d, c8610b, 0);
            case 1:
                return new C1156g(abstractC8618d, c8610b, 1);
            case 2:
                return new C1156g(abstractC8618d, c8610b, 2);
            default:
                return new C1156g(abstractC8618d, c8610b, 3);
        }
    }

    /* JADX INFO: renamed from: z */
    public C6160i m2823z(C6157f c6157f) {
        AbstractC8618d abstractC8618d = (AbstractC8618d) this.f19914b;
        C7480a c7480aM11360b = AbstractC6161j.f27482a;
        if (c7480aM11360b == null) {
            synchronized (AbstractC6161j.class) {
                try {
                    c7480aM11360b = AbstractC6161j.f27482a;
                    if (c7480aM11360b == null) {
                        C3929c c3929cM16005b = C7480a.m16005b();
                        c3929cM16005b.f20522d = EnumC8623e1.UNARY;
                        c3929cM16005b.f20523e = C7480a.m16004a("scs.config.ScsConfig", "GetEndpoint");
                        c3929cM16005b.f20519a = true;
                        c3929cM16005b.f20520b = AbstractC12754za.m22255a(C6157f.f27464f);
                        c3929cM16005b.f20521c = AbstractC12754za.m22255a(C6160i.f27474M);
                        c3929cM16005b.f20524f = new C6359a(9);
                        c7480aM11360b = c3929cM16005b.m11360b();
                        AbstractC6161j.f27482a = c7480aM11360b;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return (C6160i) AbstractC12084g.m21520b(abstractC8618d, c7480aM11360b, (C8610b) this.f19915c, c6157f);
    }
}
