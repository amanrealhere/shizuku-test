package io.ktor.utils.p222io.internal;

import io.ktor.utils.p222io.InterfaceC5809s0;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.t */
/* JADX INFO: loaded from: classes2.dex */
public final class C5775t implements InterfaceC5809s0 {

    /* JADX INFO: renamed from: b */
    public static final C5775t f26147b = new C5775t();

    @Override // io.ktor.utils.p222io.InterfaceC5809s0
    /* JADX INFO: renamed from: a */
    public final ByteBuffer mo13303a(int i11) {
        return null;
    }

    @Override // io.ktor.utils.p222io.InterfaceC5809s0
    /* JADX INFO: renamed from: c */
    public final Object mo13307c(int i11, Continuation continuation) {
        return Boolean.FALSE;
    }

    @Override // io.ktor.utils.p222io.InterfaceC5809s0
    /* JADX INFO: renamed from: d */
    public final void mo13309d(int i11) {
        if (i11 > 0) {
            throw new IllegalStateException(AbstractC8471a.m17546g(i11, "Unable to mark ", " bytes consumed for already terminated channel"));
        }
    }
}
