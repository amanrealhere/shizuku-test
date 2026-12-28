package p592yp;

import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import p028b5.C1004a0;
import p539x1.EnumC11600b;
import p554xk.C12033a;
import p566xx.AbstractC12166p;

/* JADX INFO: renamed from: yp.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C12820a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47407a;

    /* JADX INFO: renamed from: b */
    public long f47408b;

    /* JADX INFO: renamed from: c */
    public Object f47409c;

    /* JADX INFO: renamed from: d */
    public Object f47410d;

    public C12820a(byte[] bArr, byte[] bArr2) {
        this.f47407a = 0;
        this.f47409c = bArr;
        this.f47410d = new SecretKeySpec(bArr2, "AES");
    }

    public String toString() {
        switch (this.f47407a) {
            case 1:
                SecretKeySpec secretKeySpec = (SecretKeySpec) this.f47410d;
                byte[] bytes = (byte[]) this.f47409c;
                AbstractC6405j.m14278f(bytes, "bytes");
                return AbstractC12166p.m21682c("\n            [Aead Key]: " + secretKeySpec + "\n            [Nonce]: " + AbstractC7329l.m15670D(bytes, "", new C12033a(2), 30) + "\n            [Counter]: " + this.f47408b + "\n        ");
            default:
                return super.toString();
        }
    }

    public C12820a(int i11) {
        this.f47407a = i11;
        switch (i11) {
            case 2:
                EnumC11600b enumC11600b = EnumC11600b.Lsq2;
                this.f47409c = new C1004a0(enumC11600b);
                this.f47410d = new C1004a0(enumC11600b);
                break;
        }
    }
}
