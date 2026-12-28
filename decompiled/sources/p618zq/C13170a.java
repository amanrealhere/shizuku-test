package p618zq;

import kotlin.jvm.internal.AbstractC6405j;
import p400qo.C8603c;

/* JADX INFO: renamed from: zq.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C13170a {

    /* JADX INFO: renamed from: a */
    public final C8603c f48383a;

    public C13170a(C8603c c8603c) {
        this.f48383a = c8603c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C13170a) && AbstractC6405j.m14274b(this.f48383a, ((C13170a) obj).f48383a);
    }

    public final int hashCode() {
        return this.f48383a.hashCode();
    }

    public final String toString() {
        return "ChatComponent(chatCompletionsUseCase=" + this.f48383a + ")";
    }
}
