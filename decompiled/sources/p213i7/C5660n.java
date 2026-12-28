package p213i7;

import androidx.work.impl.WorkDatabase;
import aq.C0726b0;
import p170g7.InterfaceC5089a;
import p187h7.C5354w;
import p606z6.C13066y;
import p606z6.InterfaceC13052o;

/* JADX INFO: renamed from: i7.n */
/* JADX INFO: loaded from: classes.dex */
public final class C5660n implements InterfaceC13052o {

    /* JADX INFO: renamed from: a */
    public final InterfaceC5089a f25765a;

    /* JADX INFO: renamed from: b */
    public final C5354w f25766b;

    static {
        C13066y.m22548g("WMFgUpdater");
    }

    public C5660n(WorkDatabase workDatabase, InterfaceC5089a interfaceC5089a, C0726b0 c0726b0) {
        this.f25765a = interfaceC5089a;
        this.f25766b = workDatabase.mo2143h();
    }
}
