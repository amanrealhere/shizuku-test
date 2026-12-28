package p032bc;

import java.security.MessageDigest;
import java.util.Arrays;
import p474u9.AbstractC10219p;
import p578y9.AbstractC12580pf;

/* JADX INFO: renamed from: bc.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1101f extends AbstractC10219p {

    /* JADX INFO: renamed from: a */
    public final MessageDigest f4917a;

    /* JADX INFO: renamed from: b */
    public final int f4918b;

    /* JADX INFO: renamed from: c */
    public boolean f4919c;

    public C1101f(MessageDigest messageDigest, int i11) {
        this.f4917a = messageDigest;
        this.f4918b = i11;
    }

    @Override // p474u9.AbstractC10219p
    /* JADX INFO: renamed from: a */
    public final C1097b mo2761a() {
        AbstractC12580pf.m22117n("Cannot re-use a Hasher after calling hash() on it", !this.f4919c);
        this.f4919c = true;
        MessageDigest messageDigest = this.f4917a;
        int digestLength = messageDigest.getDigestLength();
        int i11 = this.f4918b;
        if (i11 == digestLength) {
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr = AbstractC1098c.f4914a;
            return new C1097b(bArrDigest);
        }
        byte[] bArrCopyOf = Arrays.copyOf(messageDigest.digest(), i11);
        char[] cArr2 = AbstractC1098c.f4914a;
        return new C1097b(bArrCopyOf);
    }

    @Override // p474u9.AbstractC10219p
    /* JADX INFO: renamed from: b */
    public final AbstractC10219p mo2762b(int i11, byte[] bArr) {
        AbstractC12580pf.m22114k(0, i11, bArr.length);
        AbstractC12580pf.m22117n("Cannot re-use a Hasher after calling hash() on it", !this.f4919c);
        this.f4917a.update(bArr, 0, i11);
        return this;
    }

    @Override // p474u9.AbstractC10219p
    /* JADX INFO: renamed from: c */
    public final AbstractC10219p mo2763c(byte[] bArr) {
        bArr.getClass();
        int length = bArr.length;
        AbstractC12580pf.m22117n("Cannot re-use a Hasher after calling hash() on it", !this.f4919c);
        this.f4917a.update(bArr, 0, length);
        return this;
    }
}
