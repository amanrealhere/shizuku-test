package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import p021ay.C0891h1;
import p021ay.InterfaceC0905m0;
import p021ay.InterfaceC0913p;
import p405qu.InterfaceC8701e;
import p534wx.InterfaceC11562j;

/* JADX INFO: loaded from: classes2.dex */
public interface Job extends InterfaceC8701e {
    /* JADX INFO: renamed from: J */
    InterfaceC0905m0 mo2405J(Function1 function1);

    /* JADX INFO: renamed from: T */
    boolean mo2411T();

    /* JADX INFO: renamed from: X */
    InterfaceC0913p mo2413X(C0891h1 c0891h1);

    /* JADX INFO: renamed from: a */
    boolean mo2415a();

    /* JADX INFO: renamed from: e */
    void mo2419e(CancellationException cancellationException);

    InterfaceC11562j getChildren();

    boolean isCancelled();

    /* JADX INFO: renamed from: l */
    Object mo2426l(Continuation continuation);

    /* JADX INFO: renamed from: r */
    InterfaceC0905m0 mo2431r(boolean z9, boolean z11, Function1 function1);

    boolean start();

    /* JADX INFO: renamed from: t */
    CancellationException mo2432t();
}
