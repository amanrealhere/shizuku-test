package p578y9;

import io.ktor.client.engine.cio.C5715c;
import io.ktor.client.engine.cio.C5716d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.Job;
import p021ay.C0940y;
import p334o2.C7774e;
import p405qu.InterfaceC8701e;
import p619zr.C13175a;
import p619zr.C13177c;
import p619zr.C13179e;

/* JADX INFO: renamed from: y9.tf */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12652tf {
    /* JADX INFO: renamed from: a */
    public static final C13177c m22174a(Function1 function1) {
        C13179e c13179e = new C13179e();
        function1.invoke(c13179e);
        C13175a block = c13179e.f48414d;
        AbstractC6405j.m14278f(block, "block");
        C5716d c5716d = new C5716d();
        block.invoke(c5716d);
        C5715c c5715c = new C5715c(c5716d);
        C13177c c13177c = new C13177c(c5715c, c13179e);
        InterfaceC8701e interfaceC8701eMo2090U = c13177c.f48406d.mo2090U(C0940y.f3999b);
        AbstractC6405j.m14275c(interfaceC8701eMo2090U);
        ((Job) interfaceC8701eMo2090U).mo2405J(new C7774e(12, c5715c));
        return c13177c;
    }
}
