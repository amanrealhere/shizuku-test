package io.ktor.client.engine.cio;

import at.C0776a;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import lt.C6845c;
import mt.C7308b;
import p508vs.C10803r;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.h */
/* JADX INFO: loaded from: classes2.dex */
public final class C5720h extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f25932b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f25933c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5720h(int i11, long j11) {
        super(1);
        this.f25932b = i11;
        this.f25933c = j11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws C0776a {
        switch (this.f25932b) {
            case 0:
                C10803r connect = (C10803r) obj;
                AbstractC6405j.m14278f(connect, "$this$connect");
                connect.f43106d = this.f25933c;
                return Unit.f28134a;
            default:
                C6845c cipherLoop = (C6845c) obj;
                AbstractC6405j.m14278f(cipherLoop, "$this$cipherLoop");
                int i11 = cipherLoop.f29806e;
                int i12 = cipherLoop.f29807f - i11;
                long j11 = this.f25933c;
                if (i12 > 8) {
                    cipherLoop.f29806e = i11 + 8;
                    cipherLoop.f29805d.putLong(i11, j11);
                } else {
                    C7308b c7308bM15033s = cipherLoop.m15033s(8);
                    ByteBuffer byteBuffer = c7308bM15033s.f29794a;
                    int i13 = c7308bM15033s.f29796c;
                    int i14 = c7308bM15033s.f29798e - i13;
                    if (i14 < 8) {
                        throw new C0776a("long integer", 8, i14);
                    }
                    byteBuffer.putLong(i13, j11);
                    c7308bM15033s.m15020a(8);
                    cipherLoop.m15026a();
                }
                return Unit.f28134a;
        }
    }
}
