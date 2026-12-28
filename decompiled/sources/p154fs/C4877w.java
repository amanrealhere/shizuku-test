package p154fs;

import as.C0770b;
import com.samsung.android.ocr.AbstractC2834b;
import gt.AbstractC5163e;
import h50.InterfaceC5323a;
import ht.C5470a;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import ls.C6836c;
import lt.C6846d;
import p267ks.C6431d;
import p268kt.AbstractC6436a;
import p355os.AbstractC7976d;
import p355os.AbstractC7994r;
import p355os.C7978e;
import p355os.C7990n;
import p355os.InterfaceC7996t;
import p522w9.AbstractC11210ne;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11917w;
import p545x9.AbstractC11941y;
import rs.C9156h;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: fs.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C4877w extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f23285H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C4878x f23286L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f23287e;

    /* JADX INFO: renamed from: f */
    public int f23288f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ AbstractC5163e f23289s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4877w(C4878x c4878x, Continuation continuation, int i11) {
        super(3, continuation);
        this.f23287e = i11;
        this.f23286L = c4878x;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AbstractC5163e abstractC5163e = (AbstractC5163e) obj;
        switch (this.f23287e) {
            case 0:
                C4877w c4877w = new C4877w(this.f23286L, (Continuation) obj3, 0);
                c4877w.f23289s = abstractC5163e;
                c4877w.f23285H = obj2;
                return c4877w.invokeSuspend(Unit.f28134a);
            default:
                C4877w c4877w2 = new C4877w(this.f23286L, (Continuation) obj3, 1);
                c4877w2.f23289s = abstractC5163e;
                c4877w2.f23285H = (C6836c) obj2;
                return c4877w2.invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Charset charset;
        AbstractC5163e abstractC5163e;
        C5470a c5470a;
        int i11 = this.f23287e;
        C4878x c4878x = this.f23286L;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f23288f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                AbstractC5163e abstractC5163e2 = this.f23289s;
                Object obj2 = this.f23285H;
                Object obj3 = abstractC5163e2.f24158a;
                C6431d context = (C6431d) obj3;
                String value = c4878x.f23294c;
                AbstractC6405j.m14278f(context, "context");
                C7990n c7990n = context.f28188c;
                List list = AbstractC7994r.f33901a;
                if (c7990n.m2705O0("Accept-Charset") == null) {
                    InterfaceC5323a interfaceC5323a = AbstractC4879y.f23295a;
                    StringBuilder sbM8501r = AbstractC2834b.m8501r("Adding Accept-Charset=", value, " to ");
                    sbM8501r.append(context.f28186a);
                    interfaceC5323a.mo12798d(sbM8501r.toString());
                    AbstractC6405j.m14278f(value, "value");
                    c7990n.mo2712V0(value);
                    List listM2701K0 = c7990n.m2701K0("Accept-Charset");
                    listM2701K0.clear();
                    listM2701K0.add(value);
                }
                if (!(obj2 instanceof String)) {
                    return unit;
                }
                C7978e c7978eM21328b = AbstractC11941y.m21328b((InterfaceC7996t) obj3);
                if (c7978eM21328b != null && !AbstractC6405j.m14274b(c7978eM21328b.f33868d, AbstractC7976d.f33862a.f33868d)) {
                    return unit;
                }
                C6431d c6431d = (C6431d) obj3;
                String str = (String) obj2;
                C7978e c7978e = c7978eM21328b == null ? AbstractC7976d.f33862a : c7978eM21328b;
                if (c7978eM21328b == null || (charset = AbstractC11917w.m21308a(c7978eM21328b)) == null) {
                    charset = c4878x.f23293b;
                }
                AbstractC4879y.f23295a.mo12798d("Sending request body to " + c6431d.f28186a + " as text/plain with charset " + charset);
                AbstractC6405j.m14278f(c7978e, "<this>");
                AbstractC6405j.m14278f(charset, "charset");
                C9156h c9156h = new C9156h(str, c7978e.m17050A(AbstractC6436a.m14323d(charset)));
                this.f23289s = null;
                this.f23288f = 1;
                return abstractC5163e2.mo12621e(c9156h, this) == enumC9174a ? enumC9174a : unit;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f23288f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    AbstractC5163e abstractC5163e3 = this.f23289s;
                    C6836c c6836c = (C6836c) this.f23285H;
                    C5470a c5470a2 = c6836c.f29773a;
                    Object obj4 = c6836c.f29774b;
                    if (!AbstractC6405j.m14274b(c5470a2.f25209a, AbstractC6416u.f28156a.mo14287b(String.class)) || !(obj4 instanceof InterfaceC5753h0)) {
                        return unit;
                    }
                    this.f23289s = abstractC5163e3;
                    this.f23285H = c5470a2;
                    this.f23288f = 1;
                    Object objM13292P = ((C5743c0) ((InterfaceC5753h0) obj4)).m13292P(Long.MAX_VALUE, this);
                    if (objM13292P != enumC9174a2) {
                        abstractC5163e = abstractC5163e3;
                        obj = objM13292P;
                        c5470a = c5470a2;
                    }
                    return enumC9174a2;
                }
                if (i13 != 1) {
                    if (i13 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                c5470a = (C5470a) this.f23285H;
                abstractC5163e = this.f23289s;
                AbstractC11267qe.m20542b(obj);
                C6846d body = (C6846d) obj;
                C0770b call = (C0770b) abstractC5163e.f24158a;
                c4878x.getClass();
                AbstractC6405j.m14278f(call, "call");
                AbstractC6405j.m14278f(body, "body");
                C7978e c7978eM21327a = AbstractC11941y.m21327a(call.m2298e());
                Charset charsetM21308a = c7978eM21327a != null ? AbstractC11917w.m21308a(c7978eM21327a) : null;
                if (charsetM21308a == null) {
                    charsetM21308a = c4878x.f23292a;
                }
                AbstractC4879y.f23295a.mo12798d("Reading response body for " + call.m2297c().mo2302s() + " as String with charset " + charsetM21308a);
                C6836c c6836c2 = new C6836c(c5470a, AbstractC11210ne.m20508d(body, charsetM21308a));
                this.f23289s = null;
                this.f23285H = null;
                this.f23288f = 2;
                if (abstractC5163e.mo12621e(c6836c2, this) != enumC9174a2) {
                    return unit;
                }
                return enumC9174a2;
        }
    }
}
