package aq;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.InterfaceC5793k0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p023b0.C0960d;
import p079d0.C3667r;
import p108e0.C4098b1;
import p108e0.C4120j;
import p108e0.C4127l0;
import p108e0.C4143q1;
import p108e0.InterfaceC4102d;
import p155ft.C4882b;
import p267ks.C6432e;
import p450t0.C9650j1;
import p450t0.C9653k1;
import p450t0.InterfaceC9667p0;
import p517w1.C10918w;
import su.AbstractC9534h;

/* JADX INFO: renamed from: aq.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C0741k extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f3565H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f3566L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f3567M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Object f3568Q;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3569e;

    /* JADX INFO: renamed from: f */
    public int f3570f;

    /* JADX INFO: renamed from: s */
    public Object f3571s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0741k(InterfaceC5753h0 interfaceC5753h0, InterfaceC5793k0 interfaceC5793k0, CoroutineContext coroutineContext, C4882b c4882b, C6432e c6432e, Continuation continuation) {
        super(2, continuation);
        this.f3569e = 4;
        this.f3571s = interfaceC5753h0;
        this.f3565H = interfaceC5793k0;
        this.f3566L = coroutineContext;
        this.f3567M = c4882b;
        this.f3568Q = c6432e;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f3569e) {
            case 0:
                C0741k c0741k = new C0741k((String) this.f3565H, (C0745o) this.f3566L, (Function2) this.f3567M, (List) this.f3568Q, continuation, 0);
                c0741k.f3571s = obj;
                return c0741k;
            case 1:
                C0741k c0741k2 = new C0741k((InterfaceC5753h0) this.f3566L, (C5743c0) this.f3567M, (C5743c0) this.f3568Q, continuation, 1);
                c0741k2.f3571s = obj;
                return c0741k2;
            case 2:
                C0741k c0741k3 = new C0741k((C4143q1) this.f3565H, (C4120j) this.f3566L, (InterfaceC4102d) this.f3567M, (Job) this.f3568Q, continuation, 2);
                c0741k3.f3571s = obj;
                return c0741k3;
            case 3:
                C0741k c0741k4 = new C0741k((C10918w) this.f3565H, (C3667r) this.f3566L, (C0960d) this.f3567M, (C4127l0) this.f3568Q, continuation, 3);
                c0741k4.f3571s = obj;
                return c0741k4;
            case 4:
                return new C0741k((InterfaceC5753h0) this.f3571s, (InterfaceC5793k0) this.f3565H, (CoroutineContext) this.f3566L, (C4882b) this.f3567M, (C6432e) this.f3568Q, continuation);
            case 5:
                C0741k c0741k5 = new C0741k((List) this.f3568Q, (ArrayList) this.f3567M, continuation);
                c0741k5.f3566L = obj;
                return c0741k5;
            default:
                C0741k c0741k6 = new C0741k((C9653k1) this.f3566L, (C9650j1) this.f3567M, (InterfaceC9667p0) this.f3568Q, continuation, 6);
                c0741k6.f3571s = obj;
                return c0741k6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3569e) {
            case 0:
                return ((C0741k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C0741k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C0741k) create((C4098b1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C0741k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 4:
                return ((C0741k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 5:
                return ((C0741k) create(obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C0741k) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:220:0x0474 A[Catch: all -> 0x043b, TRY_LEAVE, TryCatch #14 {all -> 0x043b, blocks: (B:207:0x0435, B:218:0x046b, B:220:0x0474, B:214:0x044f), top: B:303:0x0426 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [nt.a, nt.e] */
    /* JADX WARN: Type inference failed for: r0v25, types: [nt.a, nt.e] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v5, types: [io.ktor.utils.io.c0] */
    /* JADX WARN: Type inference failed for: r1v3, types: [nt.a, nt.e] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v53, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:234:0x04c2 -> B:235:0x04c4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 1428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aq.C0741k.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0741k(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, int i11) {
        super(2, continuation);
        this.f3569e = i11;
        this.f3565H = obj;
        this.f3566L = obj2;
        this.f3567M = obj3;
        this.f3568Q = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0741k(Object obj, Object obj2, Object obj3, Continuation continuation, int i11) {
        super(2, continuation);
        this.f3569e = i11;
        this.f3566L = obj;
        this.f3567M = obj2;
        this.f3568Q = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0741k(List list, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f3569e = 5;
        this.f3568Q = list;
        this.f3567M = arrayList;
    }
}
