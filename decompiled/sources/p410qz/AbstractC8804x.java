package p410qz;

import b50.AbstractC1064d;
import b50.C1061a;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: qz.x */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8804x extends AbstractC8792t implements Iterable {

    /* JADX INFO: renamed from: c */
    public static final C8735a f36744c = new C8735a(18, AbstractC8804x.class);

    /* JADX INFO: renamed from: a */
    public final InterfaceC8753g[] f36745a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8753g[] f36746b;

    public AbstractC8804x() {
        InterfaceC8753g[] interfaceC8753gArr = C8756h.f36647d;
        this.f36745a = interfaceC8753gArr;
        this.f36746b = interfaceC8753gArr;
    }

    /* JADX INFO: renamed from: B */
    public static byte[] m18050B(InterfaceC8753g interfaceC8753g) {
        try {
            return interfaceC8753g.mo2505f().m18007m("DER");
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    /* JADX INFO: renamed from: C */
    public static AbstractC8804x m18051C(Object obj) {
        if (obj == null || (obj instanceof AbstractC8804x)) {
            return (AbstractC8804x) obj;
        }
        if (obj instanceof InterfaceC8753g) {
            AbstractC8792t abstractC8792tMo2505f = ((InterfaceC8753g) obj).mo2505f();
            if (abstractC8792tMo2505f instanceof AbstractC8804x) {
                return (AbstractC8804x) abstractC8792tMo2505f;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC8804x) f36744c.m2702L0((byte[]) obj);
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "failed to construct set from byte[]");
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    /* JADX INFO: renamed from: D */
    public static boolean m18052D(byte[] bArr, byte[] bArr2) {
        int i11 = bArr[0] & 223;
        int i12 = bArr2[0] & 223;
        if (i11 != i12) {
            return i11 < i12;
        }
        int iMin = Math.min(bArr.length, bArr2.length) - 1;
        for (int i13 = 1; i13 < iMin; i13++) {
            byte b9 = bArr[i13];
            byte b11 = bArr2[i13];
            if (b9 != b11) {
                return (b9 & 255) < (b11 & 255);
            }
        }
        return (bArr[iMin] & 255) <= (bArr2[iMin] & 255);
    }

    /* JADX INFO: renamed from: E */
    public static void m18053E(InterfaceC8753g[] interfaceC8753gArr) {
        int i11;
        int length = interfaceC8753gArr.length;
        if (length < 2) {
            return;
        }
        InterfaceC8753g interfaceC8753g = interfaceC8753gArr[0];
        InterfaceC8753g interfaceC8753g2 = interfaceC8753gArr[1];
        byte[] bArrM18050B = m18050B(interfaceC8753g);
        byte[] bArrM18050B2 = m18050B(interfaceC8753g2);
        if (m18052D(bArrM18050B2, bArrM18050B)) {
            interfaceC8753g2 = interfaceC8753g;
            interfaceC8753g = interfaceC8753g2;
            bArrM18050B2 = bArrM18050B;
            bArrM18050B = bArrM18050B2;
        }
        for (int i12 = 2; i12 < length; i12++) {
            InterfaceC8753g interfaceC8753g3 = interfaceC8753gArr[i12];
            byte[] bArrM18050B3 = m18050B(interfaceC8753g3);
            if (m18052D(bArrM18050B2, bArrM18050B3)) {
                interfaceC8753gArr[i12 - 2] = interfaceC8753g;
                interfaceC8753g = interfaceC8753g2;
                bArrM18050B = bArrM18050B2;
                interfaceC8753g2 = interfaceC8753g3;
                bArrM18050B2 = bArrM18050B3;
            } else if (m18052D(bArrM18050B, bArrM18050B3)) {
                interfaceC8753gArr[i12 - 2] = interfaceC8753g;
                interfaceC8753g = interfaceC8753g3;
                bArrM18050B = bArrM18050B3;
            } else {
                int i13 = i12 - 1;
                while (true) {
                    i11 = i13 - 1;
                    if (i11 <= 0) {
                        break;
                    }
                    InterfaceC8753g interfaceC8753g4 = interfaceC8753gArr[i13 - 2];
                    if (m18052D(m18050B(interfaceC8753g4), bArrM18050B3)) {
                        break;
                    }
                    interfaceC8753gArr[i11] = interfaceC8753g4;
                    i13 = i11;
                }
                interfaceC8753gArr[i11] = interfaceC8753g3;
            }
        }
        interfaceC8753gArr[length - 2] = interfaceC8753g;
        interfaceC8753gArr[length - 1] = interfaceC8753g2;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public AbstractC8792t mo17944A() {
        C8776n1 c8776n1 = new C8776n1(this.f36745a, this.f36746b);
        c8776n1.f36691d = -1;
        return c8776n1;
    }

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public final int hashCode() {
        InterfaceC8753g[] interfaceC8753gArr = this.f36745a;
        int length = interfaceC8753gArr.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode += interfaceC8753gArr[length].mo2505f().hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1061a(C8756h.m17968b(this.f36745a));
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (!(abstractC8792t instanceof AbstractC8804x)) {
            return false;
        }
        AbstractC8804x abstractC8804x = (AbstractC8804x) abstractC8792t;
        int length = this.f36745a.length;
        if (abstractC8804x.f36745a.length != length) {
            return false;
        }
        C8740b1 c8740b1 = (C8740b1) mo17943z();
        C8740b1 c8740b2 = (C8740b1) abstractC8804x.mo17943z();
        for (int i11 = 0; i11 < length; i11++) {
            AbstractC8792t abstractC8792tMo2505f = c8740b1.f36745a[i11].mo2505f();
            AbstractC8792t abstractC8792tMo2505f2 = c8740b2.f36745a[i11].mo2505f();
            if (abstractC8792tMo2505f != abstractC8792tMo2505f2 && !abstractC8792tMo2505f.mo17939q(abstractC8792tMo2505f2)) {
                return false;
            }
        }
        return true;
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: s */
    public final boolean mo17941s() {
        return true;
    }

    public final String toString() {
        InterfaceC8753g[] interfaceC8753gArr = this.f36745a;
        int length = interfaceC8753gArr.length;
        if (length == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder("[");
        int i11 = 0;
        while (true) {
            sb2.append(interfaceC8753gArr[i11]);
            i11++;
            if (i11 >= length) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(ArcCommonLog.TAG_COMMA);
        }
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public AbstractC8792t mo17943z() {
        if (this.f36746b == null) {
            InterfaceC8753g[] interfaceC8753gArr = (InterfaceC8753g[]) this.f36745a.clone();
            this.f36746b = interfaceC8753gArr;
            m18053E(interfaceC8753gArr);
        }
        C8740b1 c8740b1 = new C8740b1(true, this.f36746b);
        c8740b1.f36622d = -1;
        return c8740b1;
    }

    public AbstractC8804x(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        InterfaceC8753g[] interfaceC8753gArr = {interfaceC8753g};
        this.f36745a = interfaceC8753gArr;
        this.f36746b = interfaceC8753gArr;
    }

    public AbstractC8804x(C8756h c8756h, boolean z9) {
        InterfaceC8753g[] interfaceC8753gArrM17971d;
        int i11;
        if (c8756h == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        if (!z9 || (i11 = c8756h.f36649b) < 2) {
            interfaceC8753gArrM17971d = c8756h.m17971d();
        } else {
            if (i11 == 0) {
                interfaceC8753gArrM17971d = C8756h.f36647d;
            } else {
                InterfaceC8753g[] interfaceC8753gArr = new InterfaceC8753g[i11];
                System.arraycopy(c8756h.f36648a, 0, interfaceC8753gArr, 0, i11);
                interfaceC8753gArrM17971d = interfaceC8753gArr;
            }
            m18053E(interfaceC8753gArrM17971d);
        }
        this.f36745a = interfaceC8753gArrM17971d;
        if (!z9 && interfaceC8753gArrM17971d.length >= 2) {
            interfaceC8753gArrM17971d = null;
        }
        this.f36746b = interfaceC8753gArrM17971d;
    }

    public AbstractC8804x(boolean z9, InterfaceC8753g[] interfaceC8753gArr) {
        this.f36745a = interfaceC8753gArr;
        if (!z9 && interfaceC8753gArr.length >= 2) {
            interfaceC8753gArr = null;
        }
        this.f36746b = interfaceC8753gArr;
    }

    public AbstractC8804x(InterfaceC8753g[] interfaceC8753gArr) {
        for (InterfaceC8753g interfaceC8753g : interfaceC8753gArr) {
            if (interfaceC8753g == null) {
                throw new NullPointerException("'elements' cannot be null, or contain null");
            }
        }
        InterfaceC8753g[] interfaceC8753gArrM17968b = C8756h.m17968b(interfaceC8753gArr);
        if (interfaceC8753gArrM17968b.length >= 2) {
            m18053E(interfaceC8753gArrM17968b);
        }
        this.f36745a = interfaceC8753gArrM17968b;
        this.f36746b = interfaceC8753gArr;
    }

    public AbstractC8804x(InterfaceC8753g[] interfaceC8753gArr, InterfaceC8753g[] interfaceC8753gArr2) {
        this.f36745a = interfaceC8753gArr;
        this.f36746b = interfaceC8753gArr2;
    }
}
