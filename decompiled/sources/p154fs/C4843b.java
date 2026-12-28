package p154fs;

import bs.C1196a;
import gt.AbstractC5163e;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import p267ks.C6431d;
import p355os.AbstractC7976d;
import p355os.AbstractC7994r;
import p355os.C7978e;
import p355os.C7990n;
import p355os.InterfaceC7996t;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11941y;
import rs.AbstractC9154f;
import rs.C9156h;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: fs.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4843b extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f23203H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f23204e;

    /* JADX INFO: renamed from: f */
    public int f23205f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ AbstractC5163e f23206s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4843b(int i11, Continuation continuation, int i12) {
        super(i11, continuation);
        this.f23204e = i12;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AbstractC5163e abstractC5163e = (AbstractC5163e) obj;
        Continuation continuation = (Continuation) obj3;
        switch (this.f23204e) {
            case 0:
                C4843b c4843b = new C4843b(3, continuation, 0);
                c4843b.f23206s = abstractC5163e;
                c4843b.f23203H = obj2;
                return c4843b.invokeSuspend(Unit.f28134a);
            default:
                C4843b c4843b2 = new C4843b(3, continuation, 1);
                c4843b2.f23206s = abstractC5163e;
                c4843b2.f23203H = obj2;
                return c4843b2.invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        AbstractC9154f c4863l;
        int i11 = this.f23204e;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f23205f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                AbstractC5163e abstractC5163e = this.f23206s;
                Object obj2 = this.f23203H;
                Function3 function3 = (Function3) ((C6431d) abstractC5163e.f24158a).f28191f.m10777e(AbstractC4847d.f23213a);
                if (function3 == null) {
                    return unit;
                }
                AbstractC6405j.m14276d(obj2, "null cannot be cast to non-null type io.ktor.http.content.OutgoingContent");
                C1196a c1196a = new C1196a((AbstractC9154f) obj2, ((C6431d) abstractC5163e.f24158a).f28190e, function3);
                this.f23206s = null;
                this.f23205f = 1;
                return abstractC5163e.mo12621e(c1196a, this) == enumC9174a ? enumC9174a : unit;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f23205f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                AbstractC5163e abstractC5163e2 = this.f23206s;
                Object body = this.f23203H;
                Object obj3 = abstractC5163e2.f24158a;
                C7990n c7990n = ((C6431d) obj3).f28188c;
                List list = AbstractC7994r.f33901a;
                if (c7990n.m2705O0("Accept") == null) {
                    ((C6431d) obj3).f28188c.m2697G0("Accept", "*/*");
                }
                C7978e c7978eM21328b = AbstractC11941y.m21328b((InterfaceC7996t) obj3);
                if (body instanceof String) {
                    String str = (String) body;
                    if (c7978eM21328b == null) {
                        c7978eM21328b = AbstractC7976d.f33862a;
                    }
                    c4863l = new C9156h(str, c7978eM21328b);
                } else if (body instanceof byte[]) {
                    c4863l = new C4861k(c7978eM21328b, body);
                } else if (body instanceof InterfaceC5753h0) {
                    c4863l = new C4863l(abstractC5163e2, c7978eM21328b, body);
                } else if (body instanceof AbstractC9154f) {
                    c4863l = (AbstractC9154f) body;
                } else {
                    C6431d context = (C6431d) obj3;
                    AbstractC6405j.m14278f(context, "context");
                    AbstractC6405j.m14278f(body, "body");
                    c4863l = body instanceof InputStream ? new C4863l(context, c7978eM21328b, body) : null;
                }
                if ((c4863l != null ? c4863l.mo2900b() : null) == null) {
                    return unit;
                }
                C6431d c6431d = (C6431d) obj3;
                ((Map) c6431d.f28188c.f4851b).remove("Content-Type");
                AbstractC4865m.f23258a.mo12798d("Transformed with default transformers request body for " + c6431d.f28186a + " from " + AbstractC6416u.f28156a.mo14287b(body.getClass()));
                this.f23206s = null;
                this.f23205f = 1;
                return abstractC5163e2.mo12621e(c4863l, this) == enumC9174a2 ? enumC9174a2 : unit;
        }
    }
}
