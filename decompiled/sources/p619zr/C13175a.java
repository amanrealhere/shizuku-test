package p619zr;

import gt.C5165g;
import h50.InterfaceC5323a;
import io.ktor.client.engine.cio.C5716d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import ls.C6834a;
import p076cs.C3529c;
import p086d7.C3951i;
import p154fs.AbstractC4865m;
import p154fs.C4843b;
import p267ks.C6433f;

/* JADX INFO: renamed from: zr.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C13175a extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C13175a f48391c;

    /* JADX INFO: renamed from: d */
    public static final C13175a f48392d;

    /* JADX INFO: renamed from: e */
    public static final C13175a f48393e;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f48394b;

    static {
        int i11 = 1;
        f48391c = new C13175a(i11, 0);
        f48392d = new C13175a(i11, 1);
        f48393e = new C13175a(i11, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C13175a(int i11, int i12) {
        super(i11);
        this.f48394b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f48394b;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                C13177c install = (C13177c) obj;
                AbstractC6405j.m14278f(install, "$this$install");
                InterfaceC5323a interfaceC5323a = AbstractC4865m.f23258a;
                int i12 = 3;
                Continuation continuation = null;
                install.f48407e.m12629f(C6433f.f28202j, new C4843b(i12, continuation, 1));
                C6834a c6834a = install.f48408f;
                C5165g c5165g = C6834a.f29767k;
                c6834a.m12629f(c5165g, new C3529c(i12, continuation));
                c6834a.m12629f(c5165g, new C3951i(i12, continuation, 2));
                break;
            case 1:
                AbstractC6405j.m14278f((C5716d) obj, "$this$null");
                break;
            default:
                AbstractC6405j.m14278f(obj, "$this$null");
                break;
        }
        return unit;
    }
}
