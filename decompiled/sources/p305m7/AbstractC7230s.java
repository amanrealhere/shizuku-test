package p305m7;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import java.util.Collections;
import java.util.List;
import p008a7.C0120a0;
import p008a7.C0155s;
import p522w9.AbstractC11154kf;
import p606z6.C13027b0;
import p606z6.EnumC13048m;
import tm.C9809a;

/* JADX INFO: renamed from: m7.s */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7230s {
    /* JADX INFO: renamed from: b */
    public static AbstractC7230s m15537b(Context context) {
        C0120a0 c0120a0M341d = C0120a0.m341d(context);
        if (c0120a0M341d.f322j == null) {
            synchronized (C0120a0.f312o) {
                try {
                    if (c0120a0M341d.f322j == null) {
                        c0120a0M341d.m347h();
                        if (c0120a0M341d.f322j == null && !TextUtils.isEmpty(c0120a0M341d.f314b.f3432l)) {
                            throw new IllegalStateException("Invalid multiprocess configuration. Define an `implementation` dependency on :work:work-multiprocess library");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        AbstractC7230s abstractC7230s = c0120a0M341d.f322j;
        if (abstractC7230s != null) {
            return abstractC7230s;
        }
        throw new IllegalStateException("Unable to initialize RemoteWorkManager");
    }

    /* JADX INFO: renamed from: a */
    public final void m15538a(String str, EnumC13048m enumC13048m, C13027b0 c13027b0) {
        List listSingletonList = Collections.singletonList(c13027b0);
        RemoteWorkManagerClient remoteWorkManagerClient = (RemoteWorkManagerClient) this;
        C0120a0 c0120a0 = remoteWorkManagerClient.f3481c;
        c0120a0.getClass();
        if (listSingletonList.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        AbstractC11154kf.m20447a(remoteWorkManagerClient.m2150d(new C9809a(27, new C0155s(c0120a0, str, enumC13048m, listSingletonList, null))), RemoteWorkManagerClient.f3478k, remoteWorkManagerClient.f3482d);
    }
}
