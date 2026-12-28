package p403qr;

import java.util.Arrays;

/* JADX INFO: renamed from: qr.n1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8650n1 implements InterfaceC8653o1 {

    /* JADX INFO: renamed from: a */
    public final int f36418a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8653o1[] f36419b;

    /* JADX INFO: renamed from: c */
    public final int f36420c;

    public C8650n1(int i11, InterfaceC8653o1[] interfaceC8653o1Arr, int i12) {
        this.f36418a = i11;
        this.f36419b = interfaceC8653o1Arr;
        this.f36420c = i12;
    }

    /* JADX INFO: renamed from: c */
    public static C8650n1 m17818c(C8647m1 c8647m1, int i11, InterfaceC8653o1 interfaceC8653o1, int i12, int i13) {
        int i14 = (i11 >>> i13) & 31;
        int i15 = 1 << i14;
        int i16 = (i12 >>> i13) & 31;
        int i17 = 1 << i16;
        InterfaceC8653o1 interfaceC8653o2 = c8647m1;
        InterfaceC8653o1 interfaceC8653o3 = interfaceC8653o1;
        if (i15 == i17) {
            C8650n1 c8650n1M17818c = m17818c(c8647m1, i11, interfaceC8653o1, i12, i13 + 5);
            return new C8650n1(i15, new InterfaceC8653o1[]{c8650n1M17818c}, c8650n1M17818c.f36420c);
        }
        if (i14 > i16) {
            interfaceC8653o3 = c8647m1;
            interfaceC8653o2 = interfaceC8653o1;
        }
        return new C8650n1(i15 | i17, new InterfaceC8653o1[]{interfaceC8653o2, interfaceC8653o3}, interfaceC8653o3.size() + interfaceC8653o2.size());
    }

    @Override // p403qr.InterfaceC8653o1
    /* JADX INFO: renamed from: a */
    public final Object mo17814a(int i11, int i12, Object obj) {
        int i13 = 1 << ((i11 >>> i12) & 31);
        int i14 = this.f36418a;
        if ((i14 & i13) == 0) {
            return null;
        }
        return this.f36419b[Integer.bitCount((i13 - 1) & i14)].mo17814a(i11, i12 + 5, obj);
    }

    @Override // p403qr.InterfaceC8653o1
    /* JADX INFO: renamed from: b */
    public final InterfaceC8653o1 mo17815b(Object obj, int i11, Object obj2, int i12) {
        int i13 = 1 << ((i11 >>> i12) & 31);
        int i14 = this.f36418a;
        int iBitCount = Integer.bitCount((i13 - 1) & i14);
        int i15 = i14 & i13;
        int i16 = this.f36420c;
        InterfaceC8653o1[] interfaceC8653o1Arr = this.f36419b;
        if (i15 != 0) {
            InterfaceC8653o1[] interfaceC8653o1Arr2 = (InterfaceC8653o1[]) Arrays.copyOf(interfaceC8653o1Arr, interfaceC8653o1Arr.length);
            InterfaceC8653o1 interfaceC8653o1Mo17815b = interfaceC8653o1Arr[iBitCount].mo17815b(obj, i11, obj2, i12 + 5);
            interfaceC8653o1Arr2[iBitCount] = interfaceC8653o1Mo17815b;
            return new C8650n1(i14, interfaceC8653o1Arr2, (interfaceC8653o1Mo17815b.size() + i16) - interfaceC8653o1Arr[iBitCount].size());
        }
        int i17 = i14 | i13;
        InterfaceC8653o1[] interfaceC8653o1Arr3 = new InterfaceC8653o1[interfaceC8653o1Arr.length + 1];
        System.arraycopy(interfaceC8653o1Arr, 0, interfaceC8653o1Arr3, 0, iBitCount);
        interfaceC8653o1Arr3[iBitCount] = new C8647m1(1, obj, obj2);
        System.arraycopy(interfaceC8653o1Arr, iBitCount, interfaceC8653o1Arr3, iBitCount + 1, interfaceC8653o1Arr.length - iBitCount);
        return new C8650n1(i17, interfaceC8653o1Arr3, i16 + 1);
    }

    @Override // p403qr.InterfaceC8653o1
    public final int size() {
        return this.f36420c;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CompressedIndex(");
        sb2.append("bitmap=" + Integer.toBinaryString(this.f36418a) + " ");
        for (InterfaceC8653o1 interfaceC8653o1 : this.f36419b) {
            sb2.append(interfaceC8653o1);
            sb2.append(" ");
        }
        sb2.append(")");
        return sb2.toString();
    }
}
