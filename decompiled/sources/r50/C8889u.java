package r50;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;
import p227iz.AbstractC5910k;
import p227iz.C5906g;
import p227iz.InterfaceC5908i;

/* JADX INFO: renamed from: r50.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C8889u extends AbstractC5910k {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8890v f37042b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8889u(C8890v c8890v, InterfaceC5908i interfaceC5908i) {
        super(interfaceC5908i);
        this.f37042b = c8890v;
    }

    @Override // p227iz.InterfaceC5924y
    /* JADX INFO: renamed from: O */
    public final long mo2962O(C5906g sink, long j11) throws IOException {
        try {
            AbstractC6405j.m14278f(sink, "sink");
            return this.f26517a.mo2962O(sink, j11);
        } catch (IOException e2) {
            this.f37042b.f37045d = e2;
            throw e2;
        }
    }
}
