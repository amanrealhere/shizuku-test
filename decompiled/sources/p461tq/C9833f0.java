package p461tq;

import com.sec.spac.core.infra.transparency.consistency.tlog.PendingCheckpointBinding;
import gd.C5130a;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import lu.C6864m;
import mu.AbstractC7333p;
import mu.C7339v;
import p131ey.AbstractC4374e1;
import p233j4.InterfaceC6057g;
import p302m4.C7154f;
import p522w9.AbstractC11079gf;
import p522w9.AbstractC11098hf;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import p610zc.C13107k;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: tq.f0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9833f0 {

    /* JADX INFO: renamed from: a */
    public static final C9833f0 f40334a = new C9833f0();

    /* JADX INFO: renamed from: b */
    public static final C13107k f40335b = new C13107k();

    /* JADX INFO: renamed from: c */
    public static final Type f40336c = new C5130a<List<? extends PendingCheckpointBinding>>() { // from class: com.sec.spac.core.infra.transparency.consistency.tlog.j$a
    }.getType();

    /* JADX INFO: renamed from: c */
    public static List m19051c(String str) {
        Object objM20541a;
        try {
            objM20541a = (List) f40335b.m22572e(str, f40336c);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        List list = (List) objM20541a;
        if (list == null) {
            AbstractC9875z0.m19093l("pending checkpoint binding queue was unparsable");
            return C7339v.f30921a;
        }
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC9875z0.m19082a((PendingCheckpointBinding) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public static String m19052d(String noteUtf8) {
        Object objM20541a;
        String strConcat;
        AbstractC6405j.m14278f(noteUtf8, "noteUtf8");
        try {
            objM20541a = AbstractC9875z0.m19091j(noteUtf8);
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        if (objM20541a instanceof C6864m) {
            objM20541a = null;
        }
        C9850n c9850n = (C9850n) objM20541a;
        if (c9850n != null) {
            strConcat = "spac:tlog-checkpoint:v1\n" + c9850n.f40393a + '\n' + c9850n.f40394b + '\n' + Base64.getEncoder().encodeToString(c9850n.f40395c) + '\n';
        } else {
            strConcat = "spac:tlog-checkpoint-unparsable:v1\n".concat(noteUtf8);
        }
        return AbstractC9875z0.m19102u(strConcat);
    }

    /* JADX INFO: renamed from: e */
    public static C7154f m19053e(String logPrefix) {
        AbstractC6405j.m14278f(logPrefix, "logPrefix");
        return AbstractC11079gf.m20393b("tlog_pending_bindings_" + AbstractC9875z0.m19102u(AbstractC12165o.m21670Y(logPrefix, '/')));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Serializable m19054a(InterfaceC6057g interfaceC6057g, String str, AbstractC9529c abstractC9529c) {
        C9821b0 c9821b0;
        if (abstractC9529c instanceof C9821b0) {
            c9821b0 = (C9821b0) abstractC9529c;
            int i11 = c9821b0.f40288H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9821b0.f40288H = i11 - Integer.MIN_VALUE;
            } else {
                c9821b0 = new C9821b0(this, abstractC9529c);
            }
        } else {
            c9821b0 = new C9821b0(this, abstractC9529c);
        }
        Object objM11846m = c9821b0.f40290f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c9821b0.f40288H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(objM11846m);
            C9864u c9864u = new C9864u(interfaceC6057g.getData(), str, 1);
            c9821b0.f40289e = this;
            c9821b0.f40288H = 1;
            objM11846m = AbstractC4374e1.m11846m(c9864u, c9821b0);
            if (objM11846m == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c9821b0.f40289e;
            AbstractC11267qe.m20542b(objM11846m);
        }
        String str2 = (String) objM11846m;
        if (str2 == null) {
            return C7339v.f30921a;
        }
        this.getClass();
        return (Serializable) m19051c(str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: b */
    public final Object m19055b(InterfaceC6057g interfaceC6057g, String str, PendingCheckpointBinding pendingCheckpointBinding, int i11, long j11, AbstractC9529c abstractC9529c) {
        C9827d0 c9827d0;
        Ref$BooleanRef ref$BooleanRef;
        if (abstractC9529c instanceof C9827d0) {
            c9827d0 = (C9827d0) abstractC9529c;
            int i12 = c9827d0.f40306H;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c9827d0.f40306H = i12 - Integer.MIN_VALUE;
            } else {
                c9827d0 = new C9827d0(this, abstractC9529c);
            }
        } else {
            c9827d0 = new C9827d0(this, abstractC9529c);
        }
        Object obj = c9827d0.f40308f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i13 = c9827d0.f40306H;
        if (i13 == 0) {
            AbstractC11267qe.m20542b(obj);
            C7154f c7154fM19053e = m19053e(str);
            Ref$BooleanRef ref$BooleanRef2 = new Ref$BooleanRef();
            C9830e0 c9830e0 = new C9830e0(c7154fM19053e, pendingCheckpointBinding, ref$BooleanRef2, i11, j11, null);
            c9827d0.f40307e = ref$BooleanRef2;
            c9827d0.f40306H = 1;
            if (AbstractC11098hf.m20403a(interfaceC6057g, c9830e0, c9827d0) == enumC9174a) {
                return enumC9174a;
            }
            ref$BooleanRef = ref$BooleanRef2;
        } else {
            if (i13 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$BooleanRef = c9827d0.f40307e;
            AbstractC11267qe.m20542b(obj);
        }
        return Boolean.valueOf(ref$BooleanRef.f28135a);
    }
}
