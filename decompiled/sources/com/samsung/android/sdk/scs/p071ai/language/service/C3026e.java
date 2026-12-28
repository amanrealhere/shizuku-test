package com.samsung.android.sdk.scs.p071ai.language.service;

import android.os.IBinder;
import java.util.Objects;
import p015ak.RunnableC0272g;
import p139f5.C4604s;
import p139f5.C4610v;

/* JADX INFO: renamed from: com.samsung.android.sdk.scs.ai.language.service.e */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3026e implements IBinder.DeathRecipient {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18400a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18401b;

    public /* synthetic */ C3026e(int i11, Object obj) {
        this.f18400a = i11;
        this.f18401b = obj;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        int i11 = this.f18400a;
        Object obj = this.f18401b;
        switch (i11) {
            case 0:
                ((SpacServiceRunnable) obj).lambda$new$0();
                break;
            default:
                C4604s c4604s = ((C4610v) obj).f22718y;
                Objects.requireNonNull(c4604s);
                c4604s.m12057c(new RunnableC0272g(25, c4604s));
                break;
        }
    }
}
