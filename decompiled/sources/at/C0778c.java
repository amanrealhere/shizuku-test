package at;

import androidx.room.C0643g1;
import ht.C5470a;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p086d7.C3952j;
import p131ey.InterfaceC4387j;
import p131ey.InterfaceC4390k;
import ru.EnumC9174a;

/* JADX INFO: renamed from: at.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C0778c implements InterfaceC4387j {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3952j f3763a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Charset f3764b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5470a f3765c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC5753h0 f3766d;

    public C0778c(C3952j c3952j, Charset charset, C5470a c5470a, InterfaceC5753h0 interfaceC5753h0) {
        this.f3763a = c3952j;
        this.f3764b = charset;
        this.f3765c = c5470a;
        this.f3766d = interfaceC5753h0;
    }

    @Override // p131ey.InterfaceC4387j
    /* JADX INFO: renamed from: c */
    public final Object mo2086c(InterfaceC4390k interfaceC4390k, Continuation continuation) throws Throwable {
        Object objMo2086c = this.f3763a.mo2086c(new C0643g1(interfaceC4390k, this.f3764b, this.f3765c, this.f3766d), continuation);
        return objMo2086c == EnumC9174a.COROUTINE_SUSPENDED ? objMo2086c : Unit.f28134a;
    }
}
