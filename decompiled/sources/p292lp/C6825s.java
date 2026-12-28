package p292lp;

import com.sec.spac.core.domain.model.PublicMetadata;
import java.util.Arrays;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;

/* JADX INFO: renamed from: lp.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C6825s {

    /* JADX INFO: renamed from: a */
    public final byte[] f29721a;

    /* JADX INFO: renamed from: b */
    public final PublicMetadata f29722b;

    /* JADX INFO: renamed from: c */
    public final byte[] f29723c;

    /* JADX INFO: renamed from: d */
    public final byte[] f29724d;

    public C6825s(byte[] fpt, PublicMetadata publicMetadataFpt, byte[] challengeKeyId, byte[] fraudNonce) {
        AbstractC6405j.m14278f(fpt, "fpt");
        AbstractC6405j.m14278f(publicMetadataFpt, "publicMetadataFpt");
        AbstractC6405j.m14278f(challengeKeyId, "challengeKeyId");
        AbstractC6405j.m14278f(fraudNonce, "fraudNonce");
        this.f29721a = fpt;
        this.f29722b = publicMetadataFpt;
        this.f29723c = challengeKeyId;
        this.f29724d = fraudNonce;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6825s)) {
            return false;
        }
        C6825s c6825s = (C6825s) obj;
        return AbstractC6405j.m14274b(this.f29721a, c6825s.f29721a) && AbstractC6405j.m14274b(this.f29722b, c6825s.f29722b) && AbstractC6405j.m14274b(this.f29723c, c6825s.f29723c) && AbstractC6405j.m14274b(this.f29724d, c6825s.f29724d);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f29724d) + AbstractC0073a.m152d((this.f29722b.hashCode() + (Arrays.hashCode(this.f29721a) * 31)) * 31, 31, this.f29723c);
    }

    public final String toString() {
        String string = Arrays.toString(this.f29721a);
        String string2 = Arrays.toString(this.f29723c);
        String string3 = Arrays.toString(this.f29724d);
        StringBuilder sb2 = new StringBuilder("FptData(fpt=");
        sb2.append(string);
        sb2.append(", publicMetadataFpt=");
        sb2.append(this.f29722b);
        sb2.append(", challengeKeyId=");
        return AbstractC0073a.m168t(sb2, string2, ", fraudNonce=", string3, ")");
    }
}
