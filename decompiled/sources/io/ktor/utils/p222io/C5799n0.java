package io.ktor.utils.p222io;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.AbstractC6422a;
import kotlinx.coroutines.C6425d;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0899k0;
import p021ay.C0940y;
import p405qu.InterfaceC8701e;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.utils.io.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5799n0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5743c0 f26224H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ AbstractC9534h f26225L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ AbstractC6422a f26226M;

    /* JADX INFO: renamed from: e */
    public int f26227e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ Object f26228f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f26229s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5799n0(boolean z9, C5743c0 c5743c0, Function2 function2, AbstractC6422a abstractC6422a, Continuation continuation) {
        super(2, continuation);
        this.f26229s = z9;
        this.f26224H = c5743c0;
        this.f26225L = (AbstractC9534h) function2;
        this.f26226M = abstractC6422a;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C5799n0 c5799n0 = new C5799n0(this.f26229s, this.f26224H, this.f26225L, this.f26226M, continuation);
        c5799n0.f26228f = obj;
        return c5799n0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C5799n0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlin.jvm.functions.Function2, su.h] */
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
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f26227e;
        C5743c0 c5743c0 = this.f26224H;
        try {
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.f26228f;
                if (this.f26229s) {
                    InterfaceC8701e interfaceC8701eMo2090U = coroutineScope.mo1514d().mo2090U(C0940y.f3999b);
                    AbstractC6405j.m14275c(interfaceC8701eMo2090U);
                    c5743c0.m13314h((Job) interfaceC8701eMo2090U);
                }
                C5797m0 c5797m0 = new C5797m0(coroutineScope, c5743c0);
                ?? r11 = this.f26225L;
                this.f26227e = 1;
                Object objInvoke = r11.invoke(c5797m0, this);
                this = objInvoke;
                if (objInvoke == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                this = this;
            }
        } catch (Throwable th2) {
            C6425d c6425d = AbstractC0899k0.f3949b;
            AbstractC6422a abstractC6422a = this.f26226M;
            if (!AbstractC6405j.m14274b(abstractC6422a, c6425d) && abstractC6422a != null) {
                throw th2;
            }
            c5743c0.mo13305b(th2);
        }
        return Unit.f28134a;
    }
}
