package p522w9;

import io.ktor.utils.p222io.C5743c0;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: w9.qa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11263qa {
    /* JADX INFO: renamed from: a */
    public static final C5743c0 m20539a(byte[] content) {
        AbstractC6405j.m14278f(content, "content");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(content, 0, content.length);
        AbstractC6405j.m14277e(byteBufferWrap, "wrap(content, offset, length)");
        return new C5743c0(byteBufferWrap);
    }
}
