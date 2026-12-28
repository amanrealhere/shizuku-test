package p461tq;

import com.sec.spac.core.infra.transparency.consistency.tlog.PendingCheckpointBinding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import mu.AbstractC7325h0;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p302m4.C7149a;
import p302m4.C7154f;
import p522w9.AbstractC11267qe;
import p610zc.C13107k;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: tq.e0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C9830e0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Ref$BooleanRef f40319H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ int f40320L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ long f40321M;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f40322e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C7154f f40323f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ PendingCheckpointBinding f40324s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9830e0(C7154f c7154f, PendingCheckpointBinding pendingCheckpointBinding, Ref$BooleanRef ref$BooleanRef, int i11, long j11, Continuation continuation) {
        super(2, continuation);
        this.f40323f = c7154f;
        this.f40324s = pendingCheckpointBinding;
        this.f40319H = ref$BooleanRef;
        this.f40320L = i11;
        this.f40321M = j11;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C9830e0 c9830e0 = new C9830e0(this.f40323f, this.f40324s, this.f40319H, this.f40320L, this.f40321M, continuation);
        c9830e0.f40322e = obj;
        return c9830e0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9830e0 c9830e0 = (C9830e0) create((C7149a) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        c9830e0.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        List<PendingCheckpointBinding> listM19051c;
        PendingCheckpointBinding pendingCheckpointBinding;
        Object next;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        C7149a c7149a = (C7149a) this.f40322e;
        C7154f c7154f = this.f40323f;
        String str = (String) c7149a.m15494c(c7154f);
        if (str != null) {
            C9833f0 c9833f0 = C9833f0.f40334a;
            listM19051c = C9833f0.m19051c(str);
        } else {
            listM19051c = C7339v.f30921a;
        }
        Iterator it = listM19051c.iterator();
        do {
            boolean zHasNext = it.hasNext();
            pendingCheckpointBinding = this.f40324s;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC6405j.m14274b(((PendingCheckpointBinding) next).getCheckpointDigest(), pendingCheckpointBinding.getCheckpointDigest()));
        PendingCheckpointBinding pendingCheckpointBinding2 = (PendingCheckpointBinding) next;
        Ref$BooleanRef ref$BooleanRef = this.f40319H;
        Unit unit = Unit.f28134a;
        if (pendingCheckpointBinding2 == null) {
            if (listM19051c.size() < this.f40320L) {
                if (!listM19051c.isEmpty()) {
                    Iterator it2 = listM19051c.iterator();
                    while (it2.hasNext()) {
                        if (((PendingCheckpointBinding) it2.next()).getFirstSeenEpochMs() < this.f40321M) {
                        }
                    }
                }
                c7149a.m15497f(c7154f, C9833f0.f40335b.m22577j(AbstractC7332o.m15745g0(listM19051c, pendingCheckpointBinding)));
                ref$BooleanRef.f28135a = true;
                return unit;
            }
            return unit;
        }
        PendingCheckpointBinding pendingCheckpointBindingM10413a = PendingCheckpointBinding.m10413a(pendingCheckpointBinding2, null, AbstractC7325h0.m15657e(pendingCheckpointBinding2.getSourceTypes(), pendingCheckpointBinding.getSourceTypes()), 7);
        if (!pendingCheckpointBindingM10413a.equals(pendingCheckpointBinding2)) {
            C13107k c13107k = C9833f0.f40335b;
            ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM19051c, 10));
            for (PendingCheckpointBinding pendingCheckpointBinding3 : listM19051c) {
                if (AbstractC6405j.m14274b(pendingCheckpointBinding3.getCheckpointDigest(), pendingCheckpointBinding.getCheckpointDigest())) {
                    pendingCheckpointBinding3 = pendingCheckpointBindingM10413a;
                }
                arrayList.add(pendingCheckpointBinding3);
            }
            c7149a.m15497f(c7154f, c13107k.m22577j(arrayList));
        }
        ref$BooleanRef.f28135a = true;
        return unit;
    }
}
