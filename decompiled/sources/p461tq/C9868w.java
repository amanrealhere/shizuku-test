package p461tq;

import com.sec.spac.core.infra.transparency.consistency.tlog.PendingCheckpointBinding;
import gd.C5130a;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lu.C6864m;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p131ey.AbstractC4374e1;
import p233j4.InterfaceC6057g;
import p522w9.AbstractC11267qe;
import p610zc.C13107k;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C9868w {

    /* JADX INFO: renamed from: a */
    public static final C9868w f40473a = new C9868w();

    /* JADX INFO: renamed from: b */
    public static final C13107k f40474b = new C13107k();

    /* JADX INFO: renamed from: c */
    public static final Type f40475c = new C5130a<List<? extends PendingCheckpointBinding>>() { // from class: com.sec.spac.core.infra.transparency.consistency.tlog.f$c
    }.getType();

    /* JADX INFO: renamed from: b */
    public static ArrayList m19078b(String str) {
        Object objM20541a;
        try {
            objM20541a = (List) f40474b.m22572e(str, f40475c);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        List list = (List) objM20541a;
        if (list == null) {
            AbstractC9875z0.m19093l("disproved checkpoint record was unparsable");
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC9875z0.m19082a((PendingCheckpointBinding) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m19079a(InterfaceC6057g interfaceC6057g, String str, AbstractC9529c abstractC9529c) {
        C9858r c9858r;
        if (abstractC9529c instanceof C9858r) {
            c9858r = (C9858r) abstractC9529c;
            int i11 = c9858r.f40425s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9858r.f40425s = i11 - Integer.MIN_VALUE;
            } else {
                c9858r = new C9858r(this, abstractC9529c);
            }
        } else {
            c9858r = new C9858r(this, abstractC9529c);
        }
        Object objM19080c = c9858r.f40423e;
        Object obj = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9858r.f40425s;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM19080c);
            c9858r.f40425s = 1;
            objM19080c = m19080c(interfaceC6057g, str, c9858r);
            if (objM19080c == obj) {
                return obj;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(objM19080c);
        }
        List list = (List) objM19080c;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PendingCheckpointBinding) it.next()).getCheckpointDigest());
        }
        return AbstractC7332o.m15711A0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Serializable m19080c(InterfaceC6057g interfaceC6057g, String str, AbstractC9529c abstractC9529c) {
        C9866v c9866v;
        if (abstractC9529c instanceof C9866v) {
            c9866v = (C9866v) abstractC9529c;
            int i11 = c9866v.f40466H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9866v.f40466H = i11 - Integer.MIN_VALUE;
            } else {
                c9866v = new C9866v(this, abstractC9529c);
            }
        } else {
            c9866v = new C9866v(this, abstractC9529c);
        }
        Object objM11846m = c9866v.f40468f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9866v.f40466H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11846m);
            C9864u c9864u = new C9864u(interfaceC6057g.getData(), str, 0);
            c9866v.f40467e = this;
            c9866v.f40466H = 1;
            objM11846m = AbstractC4374e1.m11846m(c9864u, c9866v);
            if (objM11846m == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c9866v.f40467e;
            AbstractC11267qe.m20542b(objM11846m);
        }
        String str2 = (String) objM11846m;
        if (str2 == null) {
            return C7339v.f30921a;
        }
        this.getClass();
        return m19078b(str2);
    }
}
