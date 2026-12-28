package p225iw;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p489uw.C10473f;

/* JADX INFO: renamed from: iw.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5881m implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26441a;

    /* JADX INFO: renamed from: b */
    public final C5882n f26442b;

    public /* synthetic */ C5881m(C5882n c5882n, int i11) {
        this.f26441a = i11;
        this.f26442b = c5882n;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C10473f it = (C10473f) obj;
        switch (this.f26441a) {
            case 0:
                AbstractC6405j.m14278f(it, "it");
                return this.f26442b.m13470N(it);
            default:
                AbstractC6405j.m14278f(it, "it");
                return this.f26442b.m13471O(it);
        }
    }
}
