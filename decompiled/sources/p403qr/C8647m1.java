package p403qr;

import java.util.Arrays;

/* JADX INFO: renamed from: qr.m1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8647m1 implements InterfaceC8653o1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36410a;

    /* JADX INFO: renamed from: b */
    public final Object f36411b;

    /* JADX INFO: renamed from: c */
    public final Object f36412c;

    public /* synthetic */ C8647m1(int i11, Object obj, Object obj2) {
        this.f36410a = i11;
        this.f36411b = obj;
        this.f36412c = obj2;
    }

    @Override // p403qr.InterfaceC8653o1
    /* JADX INFO: renamed from: a */
    public final Object mo17814a(int i11, int i12, Object obj) {
        switch (this.f36410a) {
            case 0:
                int i13 = 0;
                while (true) {
                    Object[] objArr = (Object[]) this.f36411b;
                    if (i13 >= objArr.length) {
                        return null;
                    }
                    if (objArr[i13] == obj) {
                        return ((Object[]) this.f36412c)[i13];
                    }
                    i13++;
                }
                break;
            default:
                if (this.f36411b == obj) {
                    return this.f36412c;
                }
                return null;
        }
    }

    @Override // p403qr.InterfaceC8653o1
    /* JADX INFO: renamed from: b */
    public final InterfaceC8653o1 mo17815b(Object obj, int i11, Object obj2, int i12) {
        C8647m1 c8647m1;
        switch (this.f36410a) {
            case 0:
                Object[] objArr = (Object[]) this.f36412c;
                Object[] objArr2 = (Object[]) this.f36411b;
                int i13 = 0;
                int iHashCode = objArr2[0].hashCode();
                if (iHashCode != i11) {
                    return C8650n1.m17818c(new C8647m1(1, obj, obj2), i11, this, iHashCode, i12);
                }
                while (true) {
                    if (i13 >= objArr2.length) {
                        i13 = -1;
                    } else if (objArr2[i13] != obj) {
                        i13++;
                    }
                }
                if (i13 != -1) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr2.length);
                    objArrCopyOf[i13] = obj;
                    objArrCopyOf2[i13] = obj2;
                    c8647m1 = new C8647m1(0, objArrCopyOf, objArrCopyOf2);
                } else {
                    Object[] objArrCopyOf3 = Arrays.copyOf(objArr2, objArr2.length + 1);
                    Object[] objArrCopyOf4 = Arrays.copyOf(objArr, objArr2.length + 1);
                    objArrCopyOf3[objArr2.length] = obj;
                    objArrCopyOf4[objArr2.length] = obj2;
                    c8647m1 = new C8647m1(0, objArrCopyOf3, objArrCopyOf4);
                }
                return c8647m1;
            default:
                Object obj3 = this.f36411b;
                int iHashCode2 = obj3.hashCode();
                if (iHashCode2 != i11) {
                    return C8650n1.m17818c(new C8647m1(1, obj, obj2), i11, this, iHashCode2, i12);
                }
                if (obj3 == obj) {
                    return new C8647m1(1, obj, obj2);
                }
                return new C8647m1(0, new Object[]{obj3, obj}, new Object[]{this.f36412c, obj2});
        }
    }

    @Override // p403qr.InterfaceC8653o1
    public final int size() {
        switch (this.f36410a) {
            case 0:
                return ((Object[]) this.f36412c).length;
            default:
                return 1;
        }
    }

    public final String toString() {
        switch (this.f36410a) {
            case 0:
                Object[] objArr = (Object[]) this.f36412c;
                StringBuilder sb2 = new StringBuilder("CollisionLeaf(");
                for (int i11 = 0; i11 < objArr.length; i11++) {
                    sb2.append("(key=");
                    sb2.append(((Object[]) this.f36411b)[i11]);
                    sb2.append(" value=");
                    sb2.append(objArr[i11]);
                    sb2.append(") ");
                }
                sb2.append(")");
                return sb2.toString();
            default:
                return String.format("Leaf(key=%s value=%s)", this.f36411b, this.f36412c);
        }
    }
}
