package cz;

import java.io.IOException;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: cz.u */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3612u {
    /* JADX INFO: renamed from: a */
    public static int m10851a(int i11, int i12, int i13) throws IOException {
        if ((i12 & 8) != 0) {
            i11--;
        }
        if (i13 <= i11) {
            return i11 - i13;
        }
        throw new IOException(AbstractC6317a.m14163g(i13, i11, "PROTOCOL_ERROR padding ", " > remaining length "));
    }
}
