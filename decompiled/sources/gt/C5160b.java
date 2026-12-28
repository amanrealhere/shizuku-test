package gt;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: gt.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5160b extends AbstractC5163e {

    /* JADX INFO: renamed from: b */
    public final List f24145b;

    /* JADX INFO: renamed from: c */
    public final CoroutineContext f24146c;

    /* JADX INFO: renamed from: d */
    public Object f24147d;

    /* JADX INFO: renamed from: e */
    public int f24148e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5160b(Object context, List interceptors, Object subject, CoroutineContext coroutineContext) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(interceptors, "interceptors");
        AbstractC6405j.m14278f(subject, "subject");
        this.f24145b = interceptors;
        this.f24146c = coroutineContext;
        this.f24147d = subject;
    }

    @Override // gt.AbstractC5163e
    /* JADX INFO: renamed from: a */
    public final Object mo12618a(Object obj, AbstractC9529c abstractC9529c) {
        this.f24148e = 0;
        AbstractC6405j.m14278f(obj, "<set-?>");
        this.f24147d = obj;
        return mo12620c(abstractC9529c);
    }

    @Override // gt.AbstractC5163e
    /* JADX INFO: renamed from: b */
    public final Object mo12619b() {
        return this.f24147d;
    }

    @Override // gt.AbstractC5163e
    /* JADX INFO: renamed from: c */
    public final Object mo12620c(Continuation continuation) {
        int i11 = this.f24148e;
        if (i11 < 0) {
            return this.f24147d;
        }
        if (i11 < this.f24145b.size()) {
            return m12622f(continuation);
        }
        this.f24148e = -1;
        return this.f24147d;
    }

    @Override // kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: d */
    public final CoroutineContext mo1514d() {
        return this.f24146c;
    }

    @Override // gt.AbstractC5163e
    /* JADX INFO: renamed from: e */
    public final Object mo12621e(Object obj, Continuation continuation) {
        AbstractC6405j.m14278f(obj, "<set-?>");
        this.f24147d = obj;
        return mo12620c(continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m12622f(Continuation continuation) {
        C5159a c5159a;
        Function3 function3;
        Object obj;
        if (continuation instanceof C5159a) {
            c5159a = (C5159a) continuation;
            int i11 = c5159a.f24141H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5159a.f24141H = i11 - Integer.MIN_VALUE;
            } else {
                c5159a = new C5159a(this, continuation);
            }
        } else {
            c5159a = new C5159a(this, continuation);
        }
        Object obj2 = c5159a.f24143f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5159a.f24141H;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c5159a.f24142e;
        }
        AbstractC11267qe.m20542b(obj2);
        do {
            int i13 = this.f24148e;
            if (i13 != -1) {
                List list = this.f24145b;
                if (i13 >= list.size()) {
                    this.f24148e = -1;
                } else {
                    function3 = (Function3) list.get(i13);
                    this.f24148e = i13 + 1;
                    AbstractC6405j.m14276d(function3, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<io.ktor.util.pipeline.PipelineContext<TSubject of io.ktor.util.pipeline.DebugPipelineContext, TContext of io.ktor.util.pipeline.DebugPipelineContext>, TSubject of io.ktor.util.pipeline.DebugPipelineContext, kotlin.Unit>{ io.ktor.util.pipeline.PipelineKt.PipelineInterceptor<TSubject of io.ktor.util.pipeline.DebugPipelineContext, TContext of io.ktor.util.pipeline.DebugPipelineContext> }");
                    obj = this.f24147d;
                    c5159a.f24142e = this;
                    c5159a.f24141H = 1;
                }
            }
            return this.f24147d;
        } while (function3.invoke(this, obj, c5159a) != enumC9174a);
        return enumC9174a;
    }
}
