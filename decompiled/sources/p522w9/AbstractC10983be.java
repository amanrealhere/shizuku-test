package p522w9;

import java.io.EOFException;
import p257k3.AbstractC6317a;

/* JADX INFO: renamed from: w9.be */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC10983be {
    /* JADX INFO: renamed from: a */
    public static final void m20343a(int i11, int i12) {
        throw new EOFException(AbstractC6317a.m14167k("Unable to discard ", " bytes: only ", " available for writing", i11, i12));
    }

    /* JADX INFO: renamed from: b */
    public static final void m20344b(int i11, int i12) {
        throw new EOFException(AbstractC6317a.m14167k("Unable to discard ", " bytes: only ", " available for reading", i11, i12));
    }
}
