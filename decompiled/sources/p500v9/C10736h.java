package p500v9;

import android.util.Log;
import b10.InterfaceC0978a;
import ca.InterfaceC1606d;
import com.sec.spac.shaded.google.protobuf.InterfaceC3467k0;
import java.lang.ref.ReferenceQueue;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Set;
import md.C7246a;
import md.C7257l;
import p005a4.RunnableC0089a;
import p037bu.RunnableC1203a;
import p299m1.AbstractC7038a0;
import p299m1.C7073y;
import p299m1.InterfaceC7052h0;
import p341ob.C7845i;
import p341ob.InterfaceC7841e;
import p405qu.InterfaceC8702f;
import p494v2.EnumC10649j;
import p494v2.InterfaceC10641b;
import p511vw.InterfaceC10841r;
import p522w9.AbstractC11266qd;
import sc.C9450q;
import sc.InterfaceC9435b;

/* JADX INFO: renamed from: v9.h */
/* JADX INFO: loaded from: classes.dex */
public final class C10736h implements InterfaceC0978a, InterfaceC8702f, InterfaceC9435b, InterfaceC7052h0, InterfaceC1606d, InterfaceC7841e, InterfaceC10841r, InterfaceC3467k0 {

    /* JADX INFO: renamed from: b */
    public static C10736h f42863b;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42864a;

    public /* synthetic */ C10736h(int i11) {
        this.f42864a = i11;
    }

    /* JADX INFO: renamed from: b */
    public static final int m20068b(int i11) {
        return (i11 & 2) != 0 ? i11 | 64 : i11;
    }

    /* JADX INFO: renamed from: c */
    public static final float m20069c(float f11, float[] fArr, float[] fArr2) {
        float f12;
        float f13;
        float f14;
        float f15;
        float fAbs = Math.abs(f11);
        float fSignum = Math.signum(f11);
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        if (iBinarySearch >= 0) {
            return fSignum * fArr2[iBinarySearch];
        }
        int i11 = -(iBinarySearch + 1);
        int i12 = i11 - 1;
        if (i12 >= fArr.length - 1) {
            float f16 = fArr[fArr.length - 1];
            float f17 = fArr2[fArr.length - 1];
            if (f16 == 0.0f) {
                return 0.0f;
            }
            return (f17 / f16) * f11;
        }
        if (i12 == -1) {
            float f18 = fArr[0];
            f14 = fArr2[0];
            f15 = f18;
            f13 = 0.0f;
            f12 = 0.0f;
        } else {
            float f19 = fArr[i12];
            float f21 = fArr[i11];
            f12 = fArr2[i12];
            f13 = f19;
            f14 = fArr2[i11];
            f15 = f21;
        }
        return (((f14 - f12) * Math.max(0.0f, Math.min(1.0f, f13 == f15 ? 0.0f : (fAbs - f13) / (f15 - f13)))) + f12) * fSignum;
    }

    @Override // p299m1.InterfaceC7052h0
    /* JADX INFO: renamed from: a */
    public AbstractC7038a0 mo10897a(long j11, EnumC10649j enumC10649j, InterfaceC10641b interfaceC10641b) {
        return new C7073y(AbstractC11266qd.m20540a(0L, j11));
    }

    @Override // p341ob.InterfaceC7841e
    /* JADX INFO: renamed from: f */
    public boolean mo15975f(C7845i c7845i) {
        return c7845i.f32702e / 100 == 5;
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: l */
    public int mo2522l(int i11, byte[] bArr) {
        int length = bArr.length - i11;
        while (i11 < bArr.length) {
            bArr[i11] = 0;
            i11++;
        }
        return length;
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: n */
    public int mo2523n(byte[] bArr) {
        int length = bArr.length;
        int i11 = 0;
        int i12 = -1;
        while (true) {
            length--;
            if (length < 0) {
                return i11;
            }
            i12 &= ((bArr[length] & 255) - 1) >> 31;
            i11 -= i12;
        }
    }

    @Override // ca.InterfaceC1606d
    /* JADX INFO: renamed from: p */
    public void mo2961p(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
    }

    @Override // b10.InterfaceC0978a
    /* JADX INFO: renamed from: s */
    public void mo2524s(SecureRandom secureRandom) {
    }

    public String toString() {
        switch (this.f42864a) {
            case 10:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }

    @Override // sc.InterfaceC9435b
    /* JADX INFO: renamed from: w */
    public Object mo11427w(C9450q c9450q) {
        C7246a c7246a = new C7246a();
        RunnableC1203a runnableC1203a = new RunnableC1203a(3);
        ReferenceQueue referenceQueue = c7246a.f30707a;
        Set set = c7246a.f30708b;
        set.add(new C7257l(c7246a, referenceQueue, set, runnableC1203a));
        Thread thread = new Thread(new RunnableC0089a(20, referenceQueue, set), "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return c7246a;
    }
}
