package p522w9;

import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.AbstractC6405j;
import lt.C6846d;
import mt.AbstractC7309c;
import mt.C7308b;

/* JADX INFO: renamed from: w9.ie */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11116ie {
    /* JADX INFO: renamed from: a */
    public static final short m20413a(C6846d c6846d) throws EOFException {
        AbstractC6405j.m14278f(c6846d, "<this>");
        int i11 = c6846d.f29818e;
        int i12 = c6846d.f29817d;
        if (i11 - i12 > 2) {
            c6846d.f29817d = i12 + 2;
            return c6846d.f29816c.getShort(i12);
        }
        C7308b c7308bM15633d = AbstractC7309c.m15633d(c6846d, 2);
        if (c7308bM15633d == null) {
            AbstractC11210ne.m20505a(2);
            throw null;
        }
        ByteBuffer byteBuffer = c7308bM15633d.f29794a;
        int i13 = c7308bM15633d.f29795b;
        if (c7308bM15633d.f29796c - i13 < 2) {
            throw new EOFException("Not enough bytes to read a short integer of size 2.");
        }
        short s5 = byteBuffer.getShort(i13);
        c7308bM15633d.m15022c(2);
        AbstractC7309c.m15630a(c6846d, c7308bM15633d);
        return s5;
    }
}
