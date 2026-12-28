package p388q7;

import java.util.Arrays;

/* JADX INFO: renamed from: q7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C8525c extends AbstractC8526d {

    /* JADX INFO: renamed from: d */
    public final byte[] f36103d;

    public C8525c(byte[] bArr) {
        super(EnumC8531i.BYTE_STRING);
        if (bArr == null) {
            this.f36103d = null;
        } else {
            this.f36103d = bArr;
        }
    }

    @Override // p388q7.AbstractC8526d, p388q7.AbstractC8527e
    public final boolean equals(Object obj) {
        if (obj instanceof C8525c) {
            C8525c c8525c = (C8525c) obj;
            if (super.equals(obj) && Arrays.equals(this.f36103d, c8525c.f36103d)) {
                return true;
            }
        }
        return false;
    }

    @Override // p388q7.AbstractC8526d, p388q7.AbstractC8527e
    public final int hashCode() {
        return Arrays.hashCode(this.f36103d) ^ super.hashCode();
    }
}
