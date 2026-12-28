package aq;

import com.sec.spac.core.domain.model.Attestation;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p020av.InterfaceC0796l;
import p099dq.AbstractC4012c;
import p106dy.C4061j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: aq.a0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0724a0 extends AbstractC9534h implements InterfaceC0796l {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0726b0 f3510H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ String f3511L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ List f3512M;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ byte[] f3513e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ byte[] f3514f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Attestation f3515s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0724a0(C0726b0 c0726b0, String str, List list, Continuation continuation) {
        super(4, continuation);
        this.f3510H = c0726b0;
        this.f3511L = str;
        this.f3512M = list;
    }

    @Override // p020av.InterfaceC0796l
    /* JADX INFO: renamed from: f */
    public final Object mo373f(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = this.f3511L;
        List list = this.f3512M;
        C0724a0 c0724a0 = new C0724a0(this.f3510H, str, list, (Continuation) obj4);
        c0724a0.f3513e = (byte[]) obj;
        c0724a0.f3514f = (byte[]) obj2;
        c0724a0.f3515s = (Attestation) obj3;
        Unit unit = Unit.f28134a;
        c0724a0.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Object next;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        byte[] nodeId = this.f3513e;
        byte[] keyId = this.f3514f;
        Attestation attestation = this.f3515s;
        C0726b0 c0726b0 = this.f3510H;
        c0726b0.getClass();
        List attestations = this.f3512M;
        AbstractC6405j.m14278f(attestations, "attestations");
        AbstractC6405j.m14278f(nodeId, "nodeId");
        AbstractC6405j.m14278f(keyId, "keyId");
        String str = this.f3511L;
        if (str != null) {
            if (attestation == null) {
                Iterator it = attestations.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    Attestation attestation2 = (Attestation) next;
                    if (Arrays.equals(attestation2.getNodeId(), nodeId) && Arrays.equals(attestation2.getKeyId(), keyId)) {
                        break;
                    }
                }
                attestation = (Attestation) next;
            }
            if (attestation == null) {
                AbstractC4012c.m11454f("Request", "SetupAck named a node with no matching local attestation; report left empty", null);
            } else {
                ((C4061j) c0726b0.f3522e).mo11473c(new C0732e0(str, attestation));
            }
        }
        return Unit.f28134a;
    }
}
