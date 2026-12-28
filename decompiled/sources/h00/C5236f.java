package h00;

import java.security.SecureRandom;

/* JADX INFO: renamed from: h00.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5236f {

    /* JADX INFO: renamed from: a */
    public SecureRandom f24422a;

    /* JADX INFO: renamed from: b */
    public int f24423b;

    public C5236f(int i11, SecureRandom secureRandom) {
        if (secureRandom == null) {
            secureRandom = AbstractC5254o.m12722b();
        } else {
            ThreadLocal threadLocal = AbstractC5254o.f24432a;
        }
        this.f24422a = secureRandom;
        this.f24423b = i11;
    }

    /* JADX INFO: renamed from: a */
    public byte[] mo12712a() {
        byte[] bArr = new byte[this.f24423b];
        this.f24422a.nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public void mo12713b(C5236f c5236f) {
        this.f24422a = c5236f.f24422a;
        this.f24423b = (c5236f.f24423b + 7) / 8;
        ((C5248l) AbstractC5254o.f24436e.get()).getClass();
    }
}
