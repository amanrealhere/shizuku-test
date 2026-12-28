package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.C0120a0;
import p010a9.C0179d;
import p235j6.InterfaceC6106b;
import p578y9.AbstractC12490kf;
import p606z6.C13066y;

/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC6106b {

    /* JADX INFO: renamed from: a */
    public static final String f3442a = C13066y.m22548g("WrkMgrInitializer");

    @Override // p235j6.InterfaceC6106b
    /* JADX INFO: renamed from: a */
    public final List mo1244a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p235j6.InterfaceC6106b
    public final Object create(Context context) {
        C13066y.m22547e().m22549a(f3442a, "Initializing WorkManager with default configuration.");
        Configuration configuration = new Configuration(new C0179d(22, false));
        AbstractC6405j.m14278f(context, "context");
        C0120a0.m342e(context, configuration);
        return AbstractC12490kf.m22000a(context);
    }
}
