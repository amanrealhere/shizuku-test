package p522w9;

import at.C0776a;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import lt.AbstractC6843a;

/* JADX INFO: renamed from: w9.ce */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11002ce {
    /* JADX INFO: renamed from: a */
    public static final void m20353a(AbstractC6843a abstractC6843a, ByteBuffer source) throws C0776a {
        AbstractC6405j.m14278f(abstractC6843a, "<this>");
        AbstractC6405j.m14278f(source, "source");
        int iRemaining = source.remaining();
        ByteBuffer byteBuffer = abstractC6843a.f29794a;
        int i11 = abstractC6843a.f29796c;
        int i12 = abstractC6843a.f29798e - i11;
        if (i12 < iRemaining) {
            throw new C0776a("buffer content", iRemaining, i12);
        }
        AbstractC11151kc.m20442b(source, byteBuffer, i11);
        abstractC6843a.m15020a(iRemaining);
    }
}
