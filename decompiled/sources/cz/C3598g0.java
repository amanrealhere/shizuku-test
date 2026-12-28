package cz;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: cz.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C3598g0 extends IOException {

    /* JADX INFO: renamed from: a */
    public final EnumC3589c f19472a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3598g0(EnumC3589c errorCode) {
        super("stream was reset: " + errorCode);
        AbstractC6405j.m14278f(errorCode, "errorCode");
        this.f19472a = errorCode;
    }
}
