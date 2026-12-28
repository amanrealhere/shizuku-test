package io.ktor.utils.p222io.internal;

import io.ktor.utils.p222io.C5743c0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.AbstractC6405j;
import mt.C7308b;
import p247jt.AbstractC6191b;

/* JADX INFO: renamed from: io.ktor.utils.io.internal.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5764i {

    /* JADX INFO: renamed from: a */
    public final C5743c0 f26124a;

    /* JADX INFO: renamed from: b */
    public int f26125b;

    /* JADX INFO: renamed from: c */
    public C7308b f26126c = C7308b.f30891l;

    public C5764i(C5743c0 c5743c0) {
        this.f26124a = c5743c0;
    }

    /* JADX INFO: renamed from: a */
    public final void m13353a(C7308b c7308b) {
        int i11 = this.f26125b;
        C7308b c7308b2 = this.f26126c;
        int i12 = i11 - (c7308b2.f29796c - c7308b2.f29795b);
        if (i12 > 0) {
            this.f26124a.mo13309d(i12);
        }
        this.f26126c = c7308b;
        this.f26125b = c7308b.f29796c - c7308b.f29795b;
    }

    /* JADX INFO: renamed from: b */
    public final C7308b m13354b(int i11) {
        ByteBuffer byteBufferMo13303a = this.f26124a.mo13303a(i11);
        if (byteBufferMo13303a == null) {
            return null;
        }
        ByteBuffer byteBuffer = AbstractC6191b.f27533a;
        ByteBuffer byteBufferOrder = byteBufferMo13303a.slice().order(ByteOrder.BIG_ENDIAN);
        AbstractC6405j.m14277e(byteBufferOrder, "buffer.slice().order(ByteOrder.BIG_ENDIAN)");
        C7308b c7308b = new C7308b(byteBufferOrder, null, null);
        c7308b.f29797d = 0;
        c7308b.f29795b = 0;
        c7308b.f29796c = c7308b.f29799f;
        m13353a(c7308b);
        return c7308b;
    }
}
