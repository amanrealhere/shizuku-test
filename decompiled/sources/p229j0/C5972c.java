package p229j0;

import androidx.lifecycle.C0548l0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import kotlinx.coroutines.CoroutineScope;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p042c2.AbstractC1440j1;
import p042c2.C1448m0;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: j0.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5972c extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ AbstractC6406k f26800H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C1448m0 f26801L;

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f26802e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C5973d f26803f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ AbstractC1440j1 f26804s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5972c(C5973d c5973d, AbstractC1440j1 abstractC1440j1, Function0 function0, C1448m0 c1448m0, Continuation continuation) {
        super(2, continuation);
        this.f26803f = c5973d;
        this.f26804s = abstractC1440j1;
        this.f26800H = (AbstractC6406k) function0;
        this.f26801L = c1448m0;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C5972c c5972c = new C5972c(this.f26803f, this.f26804s, this.f26800H, this.f26801L, continuation);
        c5972c.f26802e = obj;
        return c5972c;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C5972c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f26802e;
        C5973d c5973d = this.f26803f;
        AbstractC0878d0.m2345C(coroutineScope, null, null, new C0154r0(c5973d, this.f26804s, (Function0) this.f26800H, (Continuation) null), 3);
        return AbstractC0878d0.m2345C(coroutineScope, null, null, new C0548l0(c5973d, this.f26801L, null, 23), 3);
    }
}
