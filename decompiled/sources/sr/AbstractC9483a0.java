package sr;

import cc.C1623e;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import p430rr.AbstractC9090q5;
import tr.C9877b;

/* JADX INFO: renamed from: sr.a0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9483a0 {
    static {
        Logger.getLogger(AbstractC9483a0.class.getName());
    }

    /* JADX INFO: renamed from: a */
    public static byte[][] m18621a(ArrayList arrayList) {
        int size = arrayList.size() * 2;
        byte[][] bArr = new byte[size][];
        Iterator it = arrayList.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            C9877b c9877b = (C9877b) it.next();
            int i12 = i11 + 1;
            bArr[i11] = c9877b.f40507a.mo13553k();
            i11 += 2;
            bArr[i12] = c9877b.f40508b.mo13553k();
        }
        byte[] bArr2 = AbstractC9090q5.f37692b;
        int i13 = 0;
        while (i13 < size) {
            byte[] bArr3 = bArr[i13];
            int i14 = i13 + 1;
            byte[] bArr4 = bArr[i14];
            if (AbstractC9090q5.m18400a(bArr3, bArr2)) {
                for (byte b9 : bArr4) {
                    if (b9 == 44) {
                        ArrayList arrayList2 = new ArrayList(size + 10);
                        for (int i15 = 0; i15 < i13; i15++) {
                            arrayList2.add(bArr[i15]);
                        }
                        while (i13 < size) {
                            byte[] bArr5 = bArr[i13];
                            byte[] bArr6 = bArr[i13 + 1];
                            if (AbstractC9090q5.m18400a(bArr5, bArr2)) {
                                int i16 = 0;
                                for (int i17 = 0; i17 <= bArr6.length; i17++) {
                                    if (i17 == bArr6.length || bArr6[i17] == 44) {
                                        byte[] bArrM3472a = C1623e.f6569d.m3472a(new String(bArr6, i16, i17 - i16, StandardCharsets.US_ASCII));
                                        arrayList2.add(bArr5);
                                        arrayList2.add(bArrM3472a);
                                        i16 = i17 + 1;
                                    }
                                }
                            } else {
                                arrayList2.add(bArr5);
                                arrayList2.add(bArr6);
                            }
                            i13 += 2;
                        }
                        return (byte[][]) arrayList2.toArray(new byte[0][]);
                    }
                }
                bArr[i14] = C1623e.f6569d.m3472a(new String(bArr4, StandardCharsets.US_ASCII));
            }
            i13 += 2;
        }
        return bArr;
    }
}
