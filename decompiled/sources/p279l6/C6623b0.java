package p279l6;

import android.animation.TimeInterpolator;
import android.view.View;
import android.view.ViewGroup;
import aq.C0726b0;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Iterator;
import p509vt.C10806c;

/* JADX INFO: renamed from: l6.b0 */
/* JADX INFO: loaded from: classes.dex */
public class C6623b0 extends AbstractC6651u {

    /* JADX INFO: renamed from: y2 */
    public int f28930y2;

    /* JADX INFO: renamed from: w2 */
    public ArrayList f28928w2 = new ArrayList();

    /* JADX INFO: renamed from: x2 */
    public boolean f28929x2 = true;

    /* JADX INFO: renamed from: z2 */
    public boolean f28931z2 = false;

    /* JADX INFO: renamed from: A2 */
    public int f28927A2 = 0;

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: A */
    public final boolean mo14683A() {
        for (int i11 = 0; i11 < this.f28928w2.size(); i11++) {
            if (((AbstractC6651u) this.f28928w2.get(i11)).mo14683A()) {
                return true;
            }
        }
        return false;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: B */
    public final boolean mo14684B() {
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!((AbstractC6651u) this.f28928w2.get(i11)).mo14684B()) {
                return false;
            }
        }
        return true;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: H */
    public final void mo14685H(View view) {
        super.mo14685H(view);
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).mo14685H(view);
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: I */
    public final void mo14686I() {
        this.f29026p2 = 0L;
        int i11 = 0;
        C6621a0 c6621a0 = new C6621a0(this, i11);
        while (i11 < this.f28928w2.size()) {
            AbstractC6651u abstractC6651u = (AbstractC6651u) this.f28928w2.get(i11);
            abstractC6651u.m14732a(c6621a0);
            abstractC6651u.mo14686I();
            long j11 = abstractC6651u.f29026p2;
            if (this.f28929x2) {
                this.f29026p2 = Math.max(this.f29026p2, j11);
            } else {
                long j12 = this.f29026p2;
                abstractC6651u.f29028r2 = j12;
                this.f29026p2 = j12 + j11;
            }
            i11++;
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: J */
    public final AbstractC6651u mo14687J(InterfaceC6649s interfaceC6649s) {
        super.mo14687J(interfaceC6649s);
        return this;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: K */
    public final void mo14688K(View view) {
        for (int i11 = 0; i11 < this.f28928w2.size(); i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).mo14688K(view);
        }
        this.f29017f.remove(view);
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: L */
    public final void mo14689L(View view) {
        super.mo14689L(view);
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).mo14689L(view);
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: M */
    public final void mo14690M() {
        if (this.f28928w2.isEmpty()) {
            m14731U();
            m14736p();
            return;
        }
        C6621a0 c6621a0 = new C6621a0();
        c6621a0.f28925b = this;
        Iterator it = this.f28928w2.iterator();
        while (it.hasNext()) {
            ((AbstractC6651u) it.next()).m14732a(c6621a0);
        }
        this.f28930y2 = this.f28928w2.size();
        if (this.f28929x2) {
            Iterator it2 = this.f28928w2.iterator();
            while (it2.hasNext()) {
                ((AbstractC6651u) it2.next()).mo14690M();
            }
            return;
        }
        for (int i11 = 1; i11 < this.f28928w2.size(); i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11 - 1)).m14732a(new C6621a0((AbstractC6651u) this.f28928w2.get(i11), 2));
        }
        AbstractC6651u abstractC6651u = (AbstractC6651u) this.f28928w2.get(0);
        if (abstractC6651u != null) {
            abstractC6651u.mo14690M();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: N */
    public final void mo14691N(long j11, long j12) {
        long j13;
        long j14 = this.f29026p2;
        long j15 = 0;
        if (this.f29005L != null) {
            if (j11 < 0 && j12 < 0) {
                return;
            }
            if (j11 > j14 && j12 > j14) {
                return;
            }
        }
        boolean z9 = j11 < j12;
        if ((j11 >= 0 && j12 < 0) || (j11 <= j14 && j12 > j14)) {
            this.f29020j2 = false;
            m14730G(this, InterfaceC6650t.f28995E0, z9);
        }
        if (!this.f28929x2) {
            int size = 1;
            while (true) {
                if (size >= this.f28928w2.size()) {
                    size = this.f28928w2.size();
                    break;
                } else if (((AbstractC6651u) this.f28928w2.get(size)).f29028r2 > j12) {
                    break;
                } else {
                    size++;
                }
            }
            int i11 = size - 1;
            if (j11 >= j12) {
                while (true) {
                    if (i11 < this.f28928w2.size()) {
                        AbstractC6651u abstractC6651u = (AbstractC6651u) this.f28928w2.get(i11);
                        long j16 = abstractC6651u.f29028r2;
                        j13 = j15;
                        long j17 = j11 - j16;
                        if (j17 < j13) {
                            break;
                        }
                        abstractC6651u.mo14691N(j17, j12 - j16);
                        i11++;
                        j15 = j13;
                    }
                }
            } else {
                j13 = 0;
                while (i11 >= 0) {
                    AbstractC6651u abstractC6651u2 = (AbstractC6651u) this.f28928w2.get(i11);
                    long j18 = abstractC6651u2.f29028r2;
                    long j19 = j11 - j18;
                    abstractC6651u2.mo14691N(j19, j12 - j18);
                    if (j19 >= 0) {
                        break;
                    } else {
                        i11--;
                    }
                }
            }
            if (this.f29005L != null) {
                if ((j11 > j14 || j12 > j14) && (j11 >= 0 || j12 < j13)) {
                    return;
                }
                if (j11 > j14) {
                    this.f29020j2 = true;
                }
                m14730G(this, InterfaceC6650t.f28996F0, z9);
            }
        }
        for (int i12 = 0; i12 < this.f28928w2.size(); i12++) {
            ((AbstractC6651u) this.f28928w2.get(i12)).mo14691N(j11, j12);
        }
        j13 = j15;
        if (this.f29005L != null) {
            if (j11 > j14) {
                return;
            } else {
                return;
            }
            if (j11 > j14) {
                this.f29020j2 = true;
            }
            m14730G(this, InterfaceC6650t.f28996F0, z9);
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: O */
    public final void mo14692O(long j11) {
        ArrayList arrayList;
        this.f29014c = j11;
        if (j11 < 0 || (arrayList = this.f28928w2) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).mo14692O(j11);
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: P */
    public final void mo14693P(C6636i c6636i) {
        this.f29024n2 = c6636i;
        this.f28927A2 |= 8;
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).mo14693P(c6636i);
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: Q */
    public final void mo14694Q(TimeInterpolator timeInterpolator) {
        this.f28927A2 |= 1;
        ArrayList arrayList = this.f28928w2;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC6651u) this.f28928w2.get(i11)).mo14694Q(timeInterpolator);
            }
        }
        this.f29015d = timeInterpolator;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: R */
    public final void mo14695R(C10806c c10806c) {
        super.mo14695R(c10806c);
        this.f28927A2 |= 4;
        if (this.f28928w2 != null) {
            for (int i11 = 0; i11 < this.f28928w2.size(); i11++) {
                ((AbstractC6651u) this.f28928w2.get(i11)).mo14695R(c10806c);
            }
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: S */
    public final void mo14696S() {
        this.f28927A2 |= 2;
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).mo14696S();
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: T */
    public final void mo14697T(long j11) {
        this.f29013b = j11;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: V */
    public final String mo14698V(String str) {
        String strMo14698V = super.mo14698V(str);
        for (int i11 = 0; i11 < this.f28928w2.size(); i11++) {
            StringBuilder sbM8500q = AbstractC2834b.m8500q(strMo14698V, "\n");
            sbM8500q.append(((AbstractC6651u) this.f28928w2.get(i11)).mo14698V(str + "  "));
            strMo14698V = sbM8500q.toString();
        }
        return strMo14698V;
    }

    /* JADX INFO: renamed from: W */
    public final void m14699W(AbstractC6651u abstractC6651u) {
        this.f28928w2.add(abstractC6651u);
        abstractC6651u.f29005L = this;
        long j11 = this.f29014c;
        if (j11 >= 0) {
            abstractC6651u.mo14692O(j11);
        }
        if ((this.f28927A2 & 1) != 0) {
            abstractC6651u.mo14694Q(this.f29015d);
        }
        if ((this.f28927A2 & 2) != 0) {
            abstractC6651u.mo14696S();
        }
        if ((this.f28927A2 & 4) != 0) {
            abstractC6651u.mo14695R(this.f29025o2);
        }
        if ((this.f28927A2 & 8) != 0) {
            abstractC6651u.mo14693P(this.f29024n2);
        }
    }

    /* JADX INFO: renamed from: X */
    public final AbstractC6651u m14700X(int i11) {
        if (i11 < 0 || i11 >= this.f28928w2.size()) {
            return null;
        }
        return (AbstractC6651u) this.f28928w2.get(i11);
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: b */
    public final void mo14701b(View view) {
        for (int i11 = 0; i11 < this.f28928w2.size(); i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).mo14701b(view);
        }
        this.f29017f.add(view);
    }

    @Override // p279l6.AbstractC6651u
    public final void cancel() {
        super.cancel();
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).cancel();
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: d */
    public final void mo14702d(C6627d0 c6627d0) {
        View view = c6627d0.f28935b;
        if (m14729E(view)) {
            for (AbstractC6651u abstractC6651u : this.f28928w2) {
                if (abstractC6651u.m14729E(view)) {
                    abstractC6651u.mo14702d(c6627d0);
                    c6627d0.f28936c.add(abstractC6651u);
                }
            }
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: f */
    public final void mo14703f(C6627d0 c6627d0) {
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((AbstractC6651u) this.f28928w2.get(i11)).mo14703f(c6627d0);
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: g */
    public final void mo14704g(C6627d0 c6627d0) {
        View view = c6627d0.f28935b;
        if (m14729E(view)) {
            for (AbstractC6651u abstractC6651u : this.f28928w2) {
                if (abstractC6651u.m14729E(view)) {
                    abstractC6651u.mo14704g(c6627d0);
                    c6627d0.f28936c.add(abstractC6651u);
                }
            }
        }
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: m */
    public final AbstractC6651u clone() {
        C6623b0 c6623b0 = (C6623b0) super.clone();
        c6623b0.f28928w2 = new ArrayList();
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC6651u abstractC6651uClone = ((AbstractC6651u) this.f28928w2.get(i11)).clone();
            c6623b0.f28928w2.add(abstractC6651uClone);
            abstractC6651uClone.f29005L = c6623b0;
        }
        return c6623b0;
    }

    @Override // p279l6.AbstractC6651u
    /* JADX INFO: renamed from: o */
    public final void mo14706o(ViewGroup viewGroup, C0726b0 c0726b0, C0726b0 c0726b1, ArrayList arrayList, ArrayList arrayList2) {
        long j11 = this.f29013b;
        int size = this.f28928w2.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC6651u abstractC6651u = (AbstractC6651u) this.f28928w2.get(i11);
            if (j11 > 0 && (this.f28929x2 || i11 == 0)) {
                long j12 = abstractC6651u.f29013b;
                if (j12 > 0) {
                    abstractC6651u.mo14697T(j12 + j11);
                } else {
                    abstractC6651u.mo14697T(j11);
                }
            }
            abstractC6651u.mo14706o(viewGroup, c0726b0, c0726b1, arrayList, arrayList2);
        }
    }
}
