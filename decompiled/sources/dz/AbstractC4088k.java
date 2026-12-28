package dz;

import co.AbstractC1708a;
import com.google.protobuf.EnumC1814f0;

/* JADX INFO: renamed from: dz.k */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4088k {
    /* JADX INFO: renamed from: a */
    public static int m11529a(int i11) {
        if (i11 >= 3) {
            return i11 < 1073741824 ? (int) Math.ceil(((double) i11) / 0.75d) : EnumC1814f0.EDITION_MAX_VALUE;
        }
        AbstractC1708a.m3538b(i11, "expectedSize");
        return i11 + 1;
    }
}
