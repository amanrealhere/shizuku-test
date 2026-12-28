package ls;

import as.C0770b;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import io.ktor.utils.p222io.InterfaceC5753h0;
import kotlinx.coroutines.CoroutineScope;
import p155ft.C4882b;
import p355os.C7998v;
import p355os.C7999w;
import p355os.InterfaceC7995s;

/* JADX INFO: renamed from: ls.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6835b implements InterfaceC7995s, CoroutineScope {
    /* JADX INFO: renamed from: b */
    public abstract C0770b mo2303b();

    /* JADX INFO: renamed from: c */
    public abstract InterfaceC5753h0 mo2304c();

    /* JADX INFO: renamed from: e */
    public abstract C4882b mo2305e();

    /* JADX INFO: renamed from: f */
    public abstract C4882b mo2306f();

    /* JADX INFO: renamed from: g */
    public abstract C7999w mo2307g();

    /* JADX INFO: renamed from: h */
    public abstract C7998v mo2308h();

    public final String toString() {
        return "HttpResponse[" + mo2303b().m2297c().mo2302s() + ArcCommonLog.TAG_COMMA + mo2307g() + ']';
    }
}
