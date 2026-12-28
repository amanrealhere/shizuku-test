package bt;

import gd.C5130a;
import ht.C5470a;
import io.ktor.utils.p222io.InterfaceC5753h0;
import io.ktor.utils.p222io.jvm.javaio.AbstractC5782e;
import io.ktor.utils.p222io.jvm.javaio.C5786i;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import lu.C6866o;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: bt.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C1199c extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C5470a f5092H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC5753h0 f5093e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Charset f5094f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ C1202f f5095s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1199c(InterfaceC5753h0 interfaceC5753h0, Charset charset, C1202f c1202f, C5470a c5470a, Continuation continuation) {
        super(2, continuation);
        this.f5093e = interfaceC5753h0;
        this.f5094f = charset;
        this.f5095s = c1202f;
        this.f5092H = c5470a;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C1199c(this.f5093e, this.f5094f, this.f5095s, this.f5092H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1199c) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        C6866o c6866o = AbstractC5782e.f26169a;
        InterfaceC5753h0 interfaceC5753h0 = this.f5093e;
        AbstractC6405j.m14278f(interfaceC5753h0, "<this>");
        return this.f5095s.f5104a.m22570c(new InputStreamReader(new C5786i(null, interfaceC5753h0), this.f5094f), C5130a.get(this.f5092H.f25210b));
    }
}
