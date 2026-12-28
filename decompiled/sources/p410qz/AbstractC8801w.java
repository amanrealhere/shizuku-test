package p410qz;

import b50.AbstractC1064d;
import b50.C1061a;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: renamed from: qz.w */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8801w extends AbstractC8792t implements Iterable {

    /* JADX INFO: renamed from: b */
    public static final C8735a f36739b = new C8735a(17, AbstractC8801w.class);

    /* JADX INFO: renamed from: a */
    public InterfaceC8753g[] f36740a;

    public AbstractC8801w() {
        this.f36740a = C8756h.f36647d;
    }

    /* JADX INFO: renamed from: D */
    public static AbstractC8801w m18046D(Object obj) {
        if (obj == null || (obj instanceof AbstractC8801w)) {
            return (AbstractC8801w) obj;
        }
        if (obj instanceof InterfaceC8753g) {
            AbstractC8792t abstractC8792tMo2505f = ((InterfaceC8753g) obj).mo2505f();
            if (abstractC8792tMo2505f instanceof AbstractC8801w) {
                return (AbstractC8801w) abstractC8792tMo2505f;
            }
        } else if (obj instanceof byte[]) {
            try {
                return (AbstractC8801w) f36739b.m2702L0((byte[]) obj);
            } catch (IOException e2) {
                throw AbstractC1064d.m2613A(e2, "failed to construct sequence from byte[]");
            }
        }
        throw new IllegalArgumentException("unknown object in getInstance: ".concat(obj.getClass().getName()));
    }

    /* JADX INFO: renamed from: E */
    public static AbstractC8801w m18047E(AbstractC8808z abstractC8808z, boolean z9) {
        return (AbstractC8801w) f36739b.m2707Q0(abstractC8808z, z9);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: A */
    public AbstractC8792t mo17944A() {
        C8773m1 c8773m1 = new C8773m1(this.f36740a, 0);
        c8773m1.f36688c = -1;
        return c8773m1;
    }

    /* JADX INFO: renamed from: B */
    public final AbstractC8741c[] m18048B() {
        int size = size();
        AbstractC8741c[] abstractC8741cArr = new AbstractC8741c[size];
        for (int i11 = 0; i11 < size; i11++) {
            abstractC8741cArr[i11] = AbstractC8741c.m17953D(this.f36740a[i11]);
        }
        return abstractC8741cArr;
    }

    /* JADX INFO: renamed from: C */
    public final AbstractC8786r[] m18049C() {
        int size = size();
        AbstractC8786r[] abstractC8786rArr = new AbstractC8786r[size];
        for (int i11 = 0; i11 < size; i11++) {
            abstractC8786rArr[i11] = AbstractC8786r.m18027B(this.f36740a[i11]);
        }
        return abstractC8786rArr;
    }

    /* JADX INFO: renamed from: F */
    public InterfaceC8753g mo18042F(int i11) {
        return this.f36740a[i11];
    }

    /* JADX INFO: renamed from: G */
    public Enumeration mo18043G() {
        return new C8798v(this);
    }

    /* JADX INFO: renamed from: H */
    public abstract AbstractC8741c mo17945H();

    /* JADX INFO: renamed from: I */
    public abstract C8784q0 mo17946I();

    /* JADX INFO: renamed from: J */
    public abstract AbstractC8786r mo17947J();

    /* JADX INFO: renamed from: K */
    public abstract AbstractC8804x mo17948K();

    @Override // p410qz.AbstractC8792t, p410qz.AbstractC8774n
    public int hashCode() {
        int length = this.f36740a.length;
        int iHashCode = length + 1;
        while (true) {
            length--;
            if (length < 0) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 257) ^ this.f36740a[length].mo2505f().hashCode();
        }
    }

    public Iterator iterator() {
        return new C1061a(this.f36740a);
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: q */
    public final boolean mo17939q(AbstractC8792t abstractC8792t) {
        if (!(abstractC8792t instanceof AbstractC8801w)) {
            return false;
        }
        AbstractC8801w abstractC8801w = (AbstractC8801w) abstractC8792t;
        int size = size();
        if (abstractC8801w.size() != size) {
            return false;
        }
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC8792t abstractC8792tMo2505f = this.f36740a[i11].mo2505f();
            AbstractC8792t abstractC8792tMo2505f2 = abstractC8801w.f36740a[i11].mo2505f();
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

    public int size() {
        return this.f36740a.length;
    }

    public final String toString() {
        int size = size();
        if (size == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder("[");
        int i11 = 0;
        while (true) {
            sb2.append(this.f36740a[i11]);
            i11++;
            if (i11 >= size) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(ArcCommonLog.TAG_COMMA);
        }
    }

    @Override // p410qz.AbstractC8792t
    /* JADX INFO: renamed from: z */
    public AbstractC8792t mo17943z() {
        C8737a1 c8737a1 = new C8737a1(this.f36740a, 0);
        c8737a1.f36616c = -1;
        return c8737a1;
    }

    public AbstractC8801w(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        this.f36740a = new InterfaceC8753g[]{interfaceC8753g};
    }

    public AbstractC8801w(InterfaceC8753g interfaceC8753g, InterfaceC8753g interfaceC8753g2) {
        if (interfaceC8753g == null) {
            throw new NullPointerException("'element1' cannot be null");
        }
        if (interfaceC8753g2 == null) {
            throw new NullPointerException("'element2' cannot be null");
        }
        this.f36740a = new InterfaceC8753g[]{interfaceC8753g, interfaceC8753g2};
    }

    public AbstractC8801w(C8756h c8756h) {
        if (c8756h == null) {
            throw new NullPointerException("'elementVector' cannot be null");
        }
        this.f36740a = c8756h.m17971d();
    }

    public AbstractC8801w(InterfaceC8753g[] interfaceC8753gArr) {
        if (interfaceC8753gArr != null) {
            for (InterfaceC8753g interfaceC8753g : interfaceC8753gArr) {
                if (interfaceC8753g != null) {
                }
            }
            this.f36740a = C8756h.m17968b(interfaceC8753gArr);
            return;
        }
        throw new NullPointerException("'elements' cannot be null, or contain null");
    }

    public AbstractC8801w(InterfaceC8753g[] interfaceC8753gArr, int i11) {
        this.f36740a = interfaceC8753gArr;
    }
}
