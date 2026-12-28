package v30;

import java.io.Serializable;
import java.util.TreeMap;
import p410qz.C8783q;

/* JADX INFO: renamed from: v30.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10661b implements Serializable {

    /* JADX INFO: renamed from: a */
    public final TreeMap f42572a;

    /* JADX INFO: renamed from: b */
    public final transient long f42573b;

    public C10661b(long j11) {
        this.f42572a = new TreeMap();
        this.f42573b = j11;
    }

    /* JADX INFO: renamed from: a */
    public final C10661b m20006a(int i11, C8783q c8783q) {
        C10661b c10661b = new C10661b(this.f42573b);
        TreeMap treeMap = this.f42572a;
        for (Integer num : treeMap.keySet()) {
            C10660a c10660a = (C10660a) treeMap.get(num);
            c10660a.getClass();
            c10661b.f42572a.put(num, new C10660a(c10660a, c8783q, i11));
        }
        return c10661b;
    }

    public C10661b(C10661b c10661b, long j11) {
        this.f42572a = new TreeMap();
        for (Integer num : c10661b.f42572a.keySet()) {
            this.f42572a.put(num, new C10660a((C10660a) c10661b.f42572a.get(num)));
        }
        this.f42573b = j11;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0111  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, v30.b] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    public C10661b(C10673n c10673n, long j11, byte[] bArr, byte[] bArr2) {
        long j12;
        C10661b c10661b;
        C10673n c10673n2 = c10673n;
        ?? obj = new Object();
        obj.f42572a = new TreeMap();
        long j13 = 1;
        obj.f42573b = (1 << c10673n2.f42610c) - 1;
        long j14 = 0;
        C10661b c10661b2 = obj;
        while (j14 < j11) {
            TreeMap treeMap = c10661b2.f42572a;
            C10678s c10678s = c10673n2.f42609b;
            int i11 = c10678s.f42637b;
            long j15 = j13;
            long j16 = j14 >> i11;
            long j17 = (j15 << i11) - j15;
            int i12 = (int) (j14 & j17);
            C10668i c10668i = new C10668i(1);
            c10668i.f42604b = j16;
            c10668i.f42592e = i12;
            C10670k c10670k = new C10670k(c10668i);
            int i13 = 1 << i11;
            int i14 = i13 - 1;
            if (i12 < i14) {
                if (((C10660a) treeMap.get(0)) == null || i12 == 0) {
                    treeMap.put(0, new C10660a(c10678s, bArr, bArr2, c10670k));
                }
                TreeMap treeMap2 = c10661b2.f42572a;
                C10660a c10660a = (C10660a) treeMap2.get(0);
                c10660a.getClass();
            }
            int i15 = 1;
            long j18 = j16;
            ?? r1 = c10661b2;
            while (i15 < c10673n2.f42611d) {
                long j19 = j18;
                int i16 = (int) (j19 & j17);
                long j21 = j14;
                long j22 = j19 >> i11;
                C10668i c10668i2 = new C10668i(1);
                c10668i2.f42605c = i15;
                c10668i2.f42604b = j22;
                c10668i2.f42592e = i16;
                C10670k c10670k2 = new C10670k(c10668i2);
                if (treeMap.get(Integer.valueOf(i15)) != null) {
                    j12 = j22;
                    if (j21 != 0 && j21 % ((long) Math.pow(i13, i15 + 1)) == 0) {
                    }
                    if (i16 < i14 || j21 == 0 || (j21 + j15) % ((long) Math.pow(i13, i15)) != 0) {
                        c10661b = this;
                    } else {
                        c10661b = this;
                        TreeMap treeMap3 = c10661b.f42572a;
                        Integer numValueOf = Integer.valueOf(i15);
                        C10660a c10660a2 = (C10660a) treeMap3.get(Integer.valueOf(i15));
                        c10660a2.getClass();
                    }
                    i15++;
                    c10673n2 = c10673n;
                    j18 = j12;
                    j14 = j21;
                    r1 = c10661b;
                } else {
                    j12 = j22;
                }
                treeMap.put(Integer.valueOf(i15), new C10660a(c10678s, bArr, bArr2, c10670k2));
                if (i16 < i14) {
                    c10661b = this;
                } else {
                    c10661b = this;
                }
                i15++;
                c10673n2 = c10673n;
                j18 = j12;
                j14 = j21;
                r1 = c10661b;
            }
            j14 += j15;
            c10673n2 = c10673n;
            j13 = j15;
            c10661b2 = r1;
        }
    }
}
