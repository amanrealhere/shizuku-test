package lv;

import java.lang.reflect.Field;
import java.lang.reflect.Member;
import kotlin.jvm.internal.AbstractC6398c;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.reflect.KProperty;
import lu.EnumC6861j;
import mv.InterfaceC7353g;
import p224iv.InterfaceC5848l;
import p257k3.AbstractC6317a;
import p432rv.InterfaceC9212m0;
import p448sw.C9552c;
import p448sw.C9553d;
import p489uw.C10469b;
import p489uw.C10473f;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11323te;
import p522w9.AbstractC11377we;
import p522w9.AbstractC11395xe;
import p578y9.AbstractC12577pc;
import rw.InterfaceC9244f;

/* JADX INFO: renamed from: lv.q1 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6939q1 extends AbstractC6949u implements KProperty {

    /* JADX INFO: renamed from: Z */
    public static final Object f29974Z = new Object();

    /* JADX INFO: renamed from: H */
    public final AbstractC6911i0 f29975H;

    /* JADX INFO: renamed from: L */
    public final String f29976L;

    /* JADX INFO: renamed from: M */
    public final String f29977M;

    /* JADX INFO: renamed from: Q */
    public final Object f29978Q;

    /* JADX INFO: renamed from: X */
    public final Object f29979X;

    /* JADX INFO: renamed from: Y */
    public final C6889c2 f29980Y;

    public AbstractC6939q1(AbstractC6911i0 abstractC6911i0, String str, String str2, InterfaceC9212m0 interfaceC9212m0, Object obj) {
        this.f29975H = abstractC6911i0;
        this.f29976L = str;
        this.f29977M = str2;
        this.f29978Q = obj;
        this.f29979X = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C6920k1(this, 0));
        this.f29980Y = AbstractC11377we.m20634a(interfaceC9212m0, new C6920k1(this, 1));
    }

    public final boolean equals(Object obj) {
        AbstractC6939q1 abstractC6939q1M15087c = AbstractC6917j2.m15087c(obj);
        return abstractC6939q1M15087c != null && AbstractC6405j.m14274b(this.f29975H, abstractC6939q1M15087c.f29975H) && AbstractC6405j.m14274b(this.f29976L, abstractC6939q1M15087c.f29976L) && AbstractC6405j.m14274b(this.f29977M, abstractC6939q1M15087c.f29977M) && AbstractC6405j.m14274b(this.f29978Q, abstractC6939q1M15087c.f29978Q);
    }

    @Override // p224iv.InterfaceC5834c
    public final String getName() {
        return this.f29976L;
    }

    public final int hashCode() {
        return this.f29977M.hashCode() + AbstractC6317a.m14159c(this.f29975H.hashCode() * 31, 31, this.f29976L);
    }

    @Override // p224iv.InterfaceC5834c
    public final boolean isSuspend() {
        return false;
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: m */
    public final InterfaceC7353g mo15097m() {
        return mo15068w().mo15097m();
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: o */
    public final AbstractC6911i0 mo15098o() {
        return this.f29975H;
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: p */
    public final InterfaceC7353g mo15099p() {
        mo15068w().getClass();
        return null;
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: t */
    public final boolean mo15101t() {
        return this.f29978Q != AbstractC6398c.NO_RECEIVER;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        AbstractC11395xe.m20662a(sb2, this);
        sb2.append(this instanceof InterfaceC5848l ? "var " : "val ");
        AbstractC11395xe.m20663b(sb2, this);
        sb2.append(AbstractC12577pc.m22093a(C10473f.m19773e(this.f29976L)));
        sb2.append(": ");
        sb2.append(AbstractC11395xe.m20665d(getReturnType()));
        return sb2.toString();
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX INFO: renamed from: u */
    public final Member m15107u() {
        if (!mo15100q().mo16229H()) {
            return null;
        }
        C10469b c10469b = AbstractC6909h2.f29920a;
        AbstractC11323te abstractC11323teM15073b = AbstractC6909h2.m15073b(mo15100q());
        if (abstractC11323teM15073b instanceof C6934p) {
            C6934p c6934p = (C6934p) abstractC11323teM15073b;
            InterfaceC9244f interfaceC9244f = c6934p.f29964d;
            C9553d c9553d = c6934p.f29963c;
            if ((c9553d.f39211b & 16) == 16) {
                C9552c c9552c = c9553d.f39216s;
                int i11 = c9552c.f39201b;
                if ((i11 & 1) != 1 || (i11 & 2) != 2) {
                    return null;
                }
                return this.f29975H.m15080o(interfaceC9244f.getString(c9552c.f39202c), interfaceC9244f.getString(c9552c.f39203d));
            }
        }
        return (Field) this.f29979X.getValue();
    }

    @Override // lv.AbstractC6949u
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final InterfaceC9212m0 mo15100q() {
        Object objInvoke = this.f29980Y.invoke();
        AbstractC6405j.m14277e(objInvoke, "invoke(...)");
        return (InterfaceC9212m0) objInvoke;
    }

    /* JADX INFO: renamed from: w */
    public abstract AbstractC6930n1 mo15068w();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC6939q1(AbstractC6911i0 abstractC6911i0, String name, String signature, Object obj) {
        this(abstractC6911i0, name, signature, null, obj);
        AbstractC6405j.m14278f(name, "name");
        AbstractC6405j.m14278f(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC6939q1(AbstractC6911i0 abstractC6911i0, InterfaceC9212m0 descriptor) {
        AbstractC6405j.m14278f(descriptor, "descriptor");
        String strM19776b = descriptor.getName().m19776b();
        AbstractC6405j.m14277e(strM19776b, "asString(...)");
        this(abstractC6911i0, strM19776b, AbstractC6909h2.m15073b(descriptor).mo15106a(), descriptor, AbstractC6398c.NO_RECEIVER);
    }
}
