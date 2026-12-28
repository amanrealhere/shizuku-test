package org.bouncycastle.jcajce.provider.symmetric.util;

import b50.AbstractC1064d;
import b50.AbstractC1071k;
import c10.C1344e1;
import c10.C1388t0;
import h00.AbstractC5233d0;
import h00.InterfaceC5238g;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import javax.security.auth.Destroyable;
import p410qz.C8783q;

/* JADX INFO: loaded from: classes2.dex */
public class BCPBEKey implements PBEKey, Destroyable {

    /* JADX INFO: renamed from: H */
    public final char[] f33630H;

    /* JADX INFO: renamed from: L */
    public final byte[] f33631L;

    /* JADX INFO: renamed from: M */
    public final int f33632M;

    /* JADX INFO: renamed from: Q */
    public final InterfaceC5238g f33633Q;

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f33634a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b */
    public final String f33635b;

    /* JADX INFO: renamed from: c */
    public final C8783q f33636c;

    /* JADX INFO: renamed from: d */
    public final int f33637d;

    /* JADX INFO: renamed from: e */
    public final int f33638e;

    /* JADX INFO: renamed from: f */
    public final int f33639f;

    /* JADX INFO: renamed from: s */
    public final int f33640s;

    public BCPBEKey(String str, C8783q c8783q, int i11, int i12, int i13, int i14, PBEKeySpec pBEKeySpec, InterfaceC5238g interfaceC5238g) {
        this.f33635b = str;
        this.f33636c = c8783q;
        this.f33637d = i11;
        this.f33638e = i12;
        this.f33639f = i13;
        this.f33640s = i14;
        this.f33630H = pBEKeySpec.getPassword();
        this.f33632M = pBEKeySpec.getIterationCount();
        this.f33631L = pBEKeySpec.getSalt();
        this.f33633Q = interfaceC5238g;
    }

    /* JADX INFO: renamed from: a */
    public static void m16885a(Destroyable destroyable) {
        if (destroyable.isDestroyed()) {
            throw new IllegalStateException("key has been destroyed");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m16886b(InterfaceC5238g interfaceC5238g) {
        if (interfaceC5238g instanceof C1344e1) {
            m16886b(((C1344e1) interfaceC5238g).f5516b);
        } else if (interfaceC5238g instanceof C1388t0) {
            Arrays.fill(((C1388t0) interfaceC5238g).f5653a, (byte) 0);
        }
    }

    @Override // javax.security.auth.Destroyable
    public final void destroy() {
        if (this.f33634a.getAndSet(true)) {
            return;
        }
        char[] cArr = this.f33630H;
        if (cArr != null) {
            Arrays.fill(cArr, (char) 0);
        }
        byte[] bArr = this.f33631L;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
        m16886b(this.f33633Q);
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        m16885a(this);
        return this.f33635b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        byte[] bArrM12685b;
        InterfaceC5238g interfaceC5238g = this.f33633Q;
        if (interfaceC5238g != null) {
            if (interfaceC5238g instanceof C1344e1) {
                interfaceC5238g = ((C1344e1) interfaceC5238g).f5516b;
            }
            bArrM12685b = ((C1388t0) interfaceC5238g).f5653a;
        } else {
            char[] cArr = this.f33630H;
            int i11 = this.f33637d;
            if (i11 == 2) {
                bArrM12685b = AbstractC5233d0.m12684a(cArr);
            } else if (i11 == 5) {
                bArrM12685b = cArr != null ? AbstractC1071k.m2679g(cArr) : new byte[0];
            } else {
                bArrM12685b = AbstractC5233d0.m12685b(cArr);
            }
        }
        m16885a(this);
        return bArrM12685b;
    }

    @Override // java.security.Key
    public final String getFormat() {
        m16885a(this);
        return "RAW";
    }

    @Override // javax.crypto.interfaces.PBEKey
    public final int getIterationCount() {
        m16885a(this);
        return this.f33632M;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public final char[] getPassword() {
        char[] cArr = this.f33630H;
        char[] cArr2 = cArr == null ? null : (char[]) cArr.clone();
        m16885a(this);
        if (cArr2 != null) {
            return cArr2;
        }
        throw new IllegalStateException("no password available");
    }

    @Override // javax.crypto.interfaces.PBEKey
    public final byte[] getSalt() {
        byte[] bArrM2647h = AbstractC1064d.m2647h(this.f33631L);
        m16885a(this);
        return bArrM2647h;
    }

    @Override // javax.security.auth.Destroyable
    public final boolean isDestroyed() {
        return this.f33634a.get();
    }
}
