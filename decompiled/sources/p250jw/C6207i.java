package p250jw;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mx.C7398f;
import mx.InterfaceC7396d;
import p130ex.InterfaceC4354o;
import p295lx.AbstractC6977b0;
import p295lx.AbstractC6978b1;
import p295lx.AbstractC7007p0;
import p295lx.AbstractC7010r;
import p295lx.AbstractC7022x;
import p295lx.C6993i0;
import p432rv.InterfaceC9196f;
import p432rv.InterfaceC9203i;
import p533ww.C11536h;
import p533ww.C11539k;
import p545x9.AbstractC11732g6;
import p566xx.AbstractC12165o;

/* JADX INFO: renamed from: jw.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C6207i extends AbstractC7010r {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6207i(AbstractC6977b0 lowerBound, AbstractC6977b0 upperBound) {
        super(lowerBound, upperBound);
        AbstractC6405j.m14278f(lowerBound, "lowerBound");
        AbstractC6405j.m14278f(upperBound, "upperBound");
        InterfaceC7396d.f31016a.m15938b(lowerBound, upperBound);
    }

    /* JADX INFO: renamed from: F0 */
    public static final ArrayList m14014F0(C11539k c11539k, AbstractC7022x abstractC7022x) throws IOException {
        List<AbstractC7007p0> listMo15166R = abstractC7022x.mo15166R();
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listMo15166R, 10));
        for (AbstractC7007p0 typeProjection : listMo15166R) {
            AbstractC6405j.m14278f(typeProjection, "typeProjection");
            StringBuilder sb2 = new StringBuilder();
            AbstractC7332o.m15726N(AbstractC7333p.m15779i(typeProjection), sb2, ArcCommonLog.TAG_COMMA, null, null, new C11536h(c11539k, 0), 60);
            arrayList.add(sb2.toString());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G0 */
    public static final String m14015G0(String str, String str2) {
        if (!AbstractC12165o.m21673t(str, '<')) {
            return str;
        }
        return AbstractC12165o.m21667V(str, '<') + '<' + str2 + '>' + AbstractC12165o.m21665T('>', str, str);
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: A0 */
    public final AbstractC6978b1 mo14016A0(C6993i0 newAttributes) {
        AbstractC6405j.m14278f(newAttributes, "newAttributes");
        return new C6207i(this.f30101b.mo14016A0(newAttributes), this.f30102c.mo14016A0(newAttributes));
    }

    @Override // p295lx.AbstractC7010r
    /* JADX INFO: renamed from: C0 */
    public final AbstractC6977b0 mo14017C0() {
        return this.f30101b;
    }

    @Override // p295lx.AbstractC7010r
    /* JADX INFO: renamed from: E0 */
    public final String mo14018E0(C11539k c11539k, C11539k c11539k2) throws IOException {
        AbstractC6977b0 abstractC6977b0 = this.f30101b;
        String strM20766X = c11539k.m20766X(abstractC6977b0);
        AbstractC6977b0 abstractC6977b1 = this.f30102c;
        String strM20766X2 = c11539k.m20766X(abstractC6977b1);
        if (c11539k2.f44598a.m20800n()) {
            return "raw (" + strM20766X + ".." + strM20766X2 + ')';
        }
        if (abstractC6977b1.mo15166R().isEmpty()) {
            return c11539k.m20749F(strM20766X, strM20766X2, AbstractC11732g6.m21027e(this));
        }
        ArrayList arrayListM14014F0 = m14014F0(c11539k, abstractC6977b0);
        ArrayList arrayListM14014F1 = m14014F0(c11539k, abstractC6977b1);
        String strM15727O = AbstractC7332o.m15727O(arrayListM14014F0, ArcCommonLog.TAG_COMMA, null, null, C6206h.f27558a, 30);
        ArrayList arrayListM15715C0 = AbstractC7332o.m15715C0(arrayListM14014F0, arrayListM14014F1);
        if (!arrayListM15715C0.isEmpty()) {
            Iterator it = arrayListM15715C0.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strM20766X2 = m14015G0(strM20766X2, strM15727O);
                    break;
                }
                Pair pair = (Pair) it.next();
                String str = (String) pair.f28131a;
                String str2 = (String) pair.f28132b;
                if (!AbstractC6405j.m14274b(str, AbstractC12165o.m21655J(str2, "out ")) && !str2.equals("*")) {
                    break;
                }
            }
        } else {
            strM20766X2 = m14015G0(strM20766X2, strM15727O);
            break;
        }
        String strM14015G0 = m14015G0(strM20766X, strM15727O);
        return AbstractC6405j.m14274b(strM14015G0, strM20766X2) ? strM14015G0 : c11539k.m20749F(strM14015G0, strM20766X2, AbstractC11732g6.m21027e(this));
    }

    @Override // p295lx.AbstractC7010r, p295lx.AbstractC7022x
    /* JADX INFO: renamed from: O */
    public final InterfaceC4354o mo14019O() {
        InterfaceC9203i interfaceC9203iMo13435f = mo15168i0().mo13435f();
        InterfaceC9196f interfaceC9196f = interfaceC9203iMo13435f instanceof InterfaceC9196f ? (InterfaceC9196f) interfaceC9203iMo13435f : null;
        if (interfaceC9196f != null) {
            InterfaceC4354o interfaceC4354oMo18461V = interfaceC9196f.mo18461V(new C6205g());
            AbstractC6405j.m14277e(interfaceC4354oMo18461V, "getMemberScope(...)");
            return interfaceC4354oMo18461V;
        }
        throw new IllegalStateException(("Incorrect classifier: " + mo15168i0().mo13435f()).toString());
    }

    @Override // p295lx.AbstractC7022x
    /* JADX INFO: renamed from: n0 */
    public final AbstractC7022x mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC6977b0 type = this.f30101b;
        AbstractC6405j.m14278f(type, "type");
        AbstractC6977b0 type2 = this.f30102c;
        AbstractC6405j.m14278f(type2, "type");
        return new C6207i(type, type2);
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: u0 */
    public final AbstractC6978b1 mo14021u0(boolean z9) {
        return new C6207i(this.f30101b.mo14021u0(z9), this.f30102c.mo14021u0(z9));
    }

    @Override // p295lx.AbstractC6978b1
    /* JADX INFO: renamed from: z0 */
    public final AbstractC6978b1 mo14022z0(C7398f kotlinTypeRefiner) {
        AbstractC6405j.m14278f(kotlinTypeRefiner, "kotlinTypeRefiner");
        AbstractC6977b0 type = this.f30101b;
        AbstractC6405j.m14278f(type, "type");
        AbstractC6977b0 type2 = this.f30102c;
        AbstractC6405j.m14278f(type2, "type");
        return new C6207i(type, type2);
    }
}
