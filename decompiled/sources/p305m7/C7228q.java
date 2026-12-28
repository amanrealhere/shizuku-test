package p305m7;

import android.os.IBinder;
import p405qu.C8704h;
import p522w9.AbstractC11267qe;

/* JADX INFO: renamed from: m7.q */
/* JADX INFO: loaded from: classes.dex */
public final class C7228q implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8704h f30673a;

    public C7228q(C8704h c8704h) {
        this.f30673a = c8704h;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.f30673a.resumeWith(AbstractC11267qe.m20541a(new RuntimeException("Binder died")));
    }
}
