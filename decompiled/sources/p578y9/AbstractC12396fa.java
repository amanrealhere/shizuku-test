package p578y9;

import com.samsung.android.sesl.token.SeslTokenColorPrimitives;
import p522w9.AbstractC11304sd;

/* JADX INFO: renamed from: y9.fa */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC12396fa {
    /* JADX INFO: renamed from: a */
    public static final long m21909a(int i11, int i12) {
        return (((long) i12) & SeslTokenColorPrimitives.basic_token_gray_white) | (((long) i11) << 32);
    }

    /* JADX INFO: renamed from: b */
    public static final long m21910b(long j11) {
        return AbstractC11304sd.m20561a((int) (j11 >> 32), (int) (j11 & SeslTokenColorPrimitives.basic_token_gray_white));
    }
}
