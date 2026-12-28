package p382q0;

import androidx.compose.material3.AbstractC0296a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6406k;
import p135f1.InterfaceC4519l;
import p450t0.C9629d;
import p450t0.C9663o;

/* JADX INFO: renamed from: q0.s2 */
/* JADX INFO: loaded from: classes.dex */
public final class C8442s2 extends AbstractC6406k implements Function2 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f35817b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Function1 f35818c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4519l f35819d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f35820e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C8438r2 f35821f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8442s2(boolean z9, Function1 function1, InterfaceC4519l interfaceC4519l, boolean z11, C8438r2 c8438r2, int i11) {
        super(2);
        this.f35817b = z9;
        this.f35818c = function1;
        this.f35819d = interfaceC4519l;
        this.f35820e = z11;
        this.f35821f = c8438r2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iM18758P = C9629d.m18758P(1);
        AbstractC0296a.m773a(this.f35817b, this.f35818c, this.f35819d, this.f35820e, this.f35821f, (C9663o) obj, iM18758P);
        return Unit.f28134a;
    }
}
