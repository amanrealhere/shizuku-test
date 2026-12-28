package p108e0;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import p021ay.AbstractC0878d0;
import p474u9.AbstractC10096d7;
import p517w1.C10916u;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9533g;

/* JADX INFO: renamed from: e0.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4115h0 extends AbstractC9533g implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ CoroutineContext f21069H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ AbstractC9533g f21070L;

    /* JADX INFO: renamed from: f */
    public int f21071f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f21072s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4115h0(CoroutineContext coroutineContext, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f21069H = coroutineContext;
        this.f21070L = (AbstractC9533g) function2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.functions.Function2, su.g] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C4115h0 c4115h0 = new C4115h0(this.f21069H, this.f21070L, continuation);
        c4115h0.f21072s = obj;
        return c4115h0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4115h0) create((C10916u) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:40|21|(2:24|25)|34) */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005b, code lost:
    
        r1 = r9;
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, w1.u] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, w1.u] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [kotlin.jvm.functions.Function2, su.g] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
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
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:12:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006c -> B:12:0x0028). Please report as a decompilation issue!!! */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ?? r11;
        ?? r1;
        ?? r5;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        ?? r12 = this.f21071f;
        CoroutineContext coroutineContext = this.f21069H;
        try {
            if (r12 == 0) {
                AbstractC11267qe.m20542b(obj);
                r11 = (C10916u) this.f21072s;
                if (AbstractC0878d0.m2383y(coroutineContext)) {
                    return Unit.f28134a;
                }
                r1 = this.f21070L;
                this.f21072s = r11;
                this.f21071f = 1;
                if (r1.invoke(r11, this) != enumC9174a) {
                    r12 = r11;
                    this.f21072s = r12;
                    this.f21071f = 2;
                    Object objM19344a = AbstractC10096d7.m19344a(r12, this);
                    r5 = r12;
                }
                return enumC9174a;
            }
            if (r12 == 1) {
                C10916u c10916u = (C10916u) this.f21072s;
                AbstractC11267qe.m20542b(obj);
                r12 = c10916u;
                this.f21072s = r12;
                this.f21071f = 2;
                Object objM19344a2 = AbstractC10096d7.m19344a(r12, this);
                r5 = r12;
            } else if (r12 == 2) {
                C10916u c10916u2 = (C10916u) this.f21072s;
                AbstractC11267qe.m20542b(obj);
                r5 = c10916u2;
            } else {
                if (r12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C10916u c10916u3 = (C10916u) this.f21072s;
                AbstractC11267qe.m20542b(obj);
                r5 = c10916u3;
            }
        } catch (CancellationException e2) {
            e = e2;
            if (!AbstractC0878d0.m2383y(coroutineContext)) {
                throw e;
            }
            this.f21072s = r12;
            this.f21071f = 3;
            Object objM19344a3 = AbstractC10096d7.m19344a(r12, this);
            r5 = r12;
        }
        r11 = r5;
        if (AbstractC0878d0.m2383y(coroutineContext)) {
            return Unit.f28134a;
        }
        r1 = this.f21070L;
        this.f21072s = r11;
        this.f21071f = 1;
        if (r1.invoke(r11, this) != enumC9174a) {
            r12 = r11;
            this.f21072s = r12;
            this.f21071f = 2;
            Object objM19344a4 = AbstractC10096d7.m19344a(r12, this);
            r5 = r12;
        }
        return enumC9174a;
    }
}
