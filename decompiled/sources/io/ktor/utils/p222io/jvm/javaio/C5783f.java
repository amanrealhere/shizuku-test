package io.ktor.utils.p222io.jvm.javaio;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: io.ktor.utils.io.jvm.javaio.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C5783f implements InterfaceC5789l {

    /* JADX INFO: renamed from: b */
    public static final C5783f f26172b = new C5783f(0);

    /* JADX INFO: renamed from: c */
    public static final C5783f f26173c = new C5783f(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26174a;

    public /* synthetic */ C5783f(int i11) {
        this.f26174a = i11;
    }

    @Override // io.ktor.utils.p222io.jvm.javaio.InterfaceC5789l
    /* JADX INFO: renamed from: a */
    public final void mo13377a(long j11) {
        switch (this.f26174a) {
            case 0:
                if (j11 < 0) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                LockSupport.parkNanos(j11);
                return;
            default:
                throw new UnsupportedOperationException("Parking is prohibited on this thread. Most likely you are using blocking operation on the wrong thread/dispatcher that doesn't allow blocking. Consider wrapping you blocking code withContext(Dispatchers.IO) {...}.");
        }
    }

    @Override // io.ktor.utils.p222io.jvm.javaio.InterfaceC5789l
    /* JADX INFO: renamed from: b */
    public final void mo13378b(Object obj) {
        switch (this.f26174a) {
            case 0:
                Thread token = (Thread) obj;
                AbstractC6405j.m14278f(token, "token");
                LockSupport.unpark(token);
                break;
            default:
                Thread token2 = (Thread) obj;
                AbstractC6405j.m14278f(token2, "token");
                LockSupport.unpark(token2);
                break;
        }
    }
}
