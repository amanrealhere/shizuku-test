package p203hy;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.AbstractRunnableC0920r0;
import p021ay.C0923s0;

/* JADX INFO: renamed from: hy.v */
/* JADX INFO: loaded from: classes2.dex */
public class C5537v {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25403b = AtomicIntegerFieldUpdater.newUpdater(C5537v.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    public AbstractRunnableC0920r0[] f25404a;

    /* JADX INFO: renamed from: a */
    public final void m13080a(AbstractRunnableC0920r0 abstractRunnableC0920r0) {
        abstractRunnableC0920r0.m2467b((C0923s0) this);
        AbstractRunnableC0920r0[] abstractRunnableC0920r0Arr = this.f25404a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f25403b;
        if (abstractRunnableC0920r0Arr == null) {
            abstractRunnableC0920r0Arr = new AbstractRunnableC0920r0[4];
            this.f25404a = abstractRunnableC0920r0Arr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC0920r0Arr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(abstractRunnableC0920r0Arr, atomicIntegerFieldUpdater.get(this) * 2);
            AbstractC6405j.m14277e(objArrCopyOf, "copyOf(...)");
            abstractRunnableC0920r0Arr = (AbstractRunnableC0920r0[]) objArrCopyOf;
            this.f25404a = abstractRunnableC0920r0Arr;
        }
        int i11 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i11 + 1);
        abstractRunnableC0920r0Arr[i11] = abstractRunnableC0920r0;
        abstractRunnableC0920r0.f3972b = i11;
        m13082c(i11);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final AbstractRunnableC0920r0 m13081b(int i11) {
        int i12;
        int i13;
        Object[] objArr;
        int i14;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f25404a;
        AbstractC6405j.m14275c(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f25403b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i11 < atomicIntegerFieldUpdater.get(this)) {
            m13083d(i11, atomicIntegerFieldUpdater.get(this));
            int i15 = (i11 - 1) / 2;
            if (i11 > 0) {
                AbstractRunnableC0920r0 abstractRunnableC0920r0 = objArr2[i11];
                AbstractC6405j.m14275c(abstractRunnableC0920r0);
                Object obj2 = objArr2[i15];
                AbstractC6405j.m14275c(obj2);
                if (abstractRunnableC0920r0.compareTo(obj2) < 0) {
                    m13083d(i11, i15);
                    m13082c(i15);
                } else {
                    while (true) {
                        i12 = i11 * 2;
                        i13 = i12 + 1;
                        if (i13 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f25404a;
                        AbstractC6405j.m14275c(objArr);
                        i14 = i12 + 2;
                        if (i14 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i14];
                            AbstractC6405j.m14275c(comparable3);
                            obj = objArr[i13];
                            AbstractC6405j.m14275c(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i14 = i13;
                            }
                        } else {
                            i14 = i13;
                        }
                        comparable = objArr[i11];
                        AbstractC6405j.m14275c(comparable);
                        comparable2 = objArr[i14];
                        AbstractC6405j.m14275c(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        m13083d(i11, i14);
                        i11 = i14;
                    }
                }
            } else {
                while (true) {
                    i12 = i11 * 2;
                    i13 = i12 + 1;
                    if (i13 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f25404a;
                    AbstractC6405j.m14275c(objArr);
                    i14 = i12 + 2;
                    if (i14 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i14];
                        AbstractC6405j.m14275c(comparable3);
                        obj = objArr[i13];
                        AbstractC6405j.m14275c(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i14 = i13;
                        }
                    } else {
                        i14 = i13;
                    }
                    comparable = objArr[i11];
                    AbstractC6405j.m14275c(comparable);
                    comparable2 = objArr[i14];
                    AbstractC6405j.m14275c(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    m13083d(i11, i14);
                    i11 = i14;
                }
            }
        }
        AbstractRunnableC0920r0 abstractRunnableC0920r1 = objArr2[atomicIntegerFieldUpdater.get(this)];
        AbstractC6405j.m14275c(abstractRunnableC0920r1);
        abstractRunnableC0920r1.m2467b(null);
        abstractRunnableC0920r1.f3972b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return abstractRunnableC0920r1;
    }

    /* JADX INFO: renamed from: c */
    public final void m13082c(int i11) {
        while (i11 > 0) {
            AbstractRunnableC0920r0[] abstractRunnableC0920r0Arr = this.f25404a;
            AbstractC6405j.m14275c(abstractRunnableC0920r0Arr);
            int i12 = (i11 - 1) / 2;
            AbstractRunnableC0920r0 abstractRunnableC0920r0 = abstractRunnableC0920r0Arr[i12];
            AbstractC6405j.m14275c(abstractRunnableC0920r0);
            AbstractRunnableC0920r0 abstractRunnableC0920r1 = abstractRunnableC0920r0Arr[i11];
            AbstractC6405j.m14275c(abstractRunnableC0920r1);
            if (abstractRunnableC0920r0.compareTo(abstractRunnableC0920r1) <= 0) {
                return;
            }
            m13083d(i11, i12);
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m13083d(int i11, int i12) {
        AbstractRunnableC0920r0[] abstractRunnableC0920r0Arr = this.f25404a;
        AbstractC6405j.m14275c(abstractRunnableC0920r0Arr);
        AbstractRunnableC0920r0 abstractRunnableC0920r0 = abstractRunnableC0920r0Arr[i12];
        AbstractC6405j.m14275c(abstractRunnableC0920r0);
        AbstractRunnableC0920r0 abstractRunnableC0920r1 = abstractRunnableC0920r0Arr[i11];
        AbstractC6405j.m14275c(abstractRunnableC0920r1);
        abstractRunnableC0920r0Arr[i11] = abstractRunnableC0920r0;
        abstractRunnableC0920r0Arr[i12] = abstractRunnableC0920r1;
        abstractRunnableC0920r0.f3972b = i11;
        abstractRunnableC0920r1.f3972b = i12;
    }
}
