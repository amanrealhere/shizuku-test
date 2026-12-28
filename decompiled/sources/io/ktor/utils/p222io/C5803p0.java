package io.ktor.utils.p222io;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: io.ktor.utils.io.p0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C5803p0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: c */
    public static final C5803p0 f26241c;

    /* JADX INFO: renamed from: d */
    public static final C5803p0 f26242d;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f26243b;

    static {
        int i11 = 1;
        f26241c = new C5803p0(i11, 0);
        f26242d = new C5803p0(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5803p0(int i11, int i12) {
        super(i11);
        this.f26243b = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f26243b) {
            case 0:
                Throwable it = (Throwable) obj;
                AbstractC6405j.m14278f(it, "it");
                break;
            default:
                Throwable it2 = (Throwable) obj;
                AbstractC6405j.m14278f(it2, "it");
                break;
        }
        return null;
    }
}
