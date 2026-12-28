package gt;

import com.google.common.util.concurrent.C1728c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6419x;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p077ct.C3548i;
import su.AbstractC9529c;

/* JADX INFO: renamed from: gt.d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5162d {
    private volatile /* synthetic */ Object _interceptors;

    /* JADX INFO: renamed from: a */
    public final ArrayList f24154a;

    /* JADX INFO: renamed from: b */
    public int f24155b;

    /* JADX INFO: renamed from: c */
    public boolean f24156c;

    /* JADX INFO: renamed from: d */
    public C5165g f24157d;

    public AbstractC5162d(C5165g... c5165gArr) {
        new C3548i();
        this.f24154a = AbstractC7333p.m15782l(Arrays.copyOf(c5165gArr, c5165gArr.length));
        this._interceptors = null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x007f A[LOOP:2: B:33:0x007d->B:34:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x008b A[LOOP:1: B:26:0x005b->B:36:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[EDGE_INSN: B:48:0x008e->B:37:0x008e BREAK  A[LOOP:1: B:26:0x005b->B:36:0x008b], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final Object m12624a(Object context, Object subject, AbstractC9529c abstractC9529c) {
        ArrayList arrayList;
        int iM15778h;
        int i11;
        Object obj;
        C5161c c5161c;
        List list;
        int size;
        int i12;
        int iM15778h2;
        CoroutineContext coroutineContext = abstractC9529c.getContext();
        if (((List) this._interceptors) == null) {
            int i13 = this.f24155b;
            if (i13 == 0) {
                this._interceptors = C7339v.f30921a;
                this.f24156c = false;
                this.f24157d = null;
            } else {
                ArrayList arrayList2 = this.f24154a;
                if (i13 != 1 || (iM15778h2 = AbstractC7333p.m15778h(arrayList2)) < 0) {
                    arrayList = new ArrayList();
                    iM15778h = AbstractC7333p.m15778h(arrayList2);
                    if (iM15778h >= 0) {
                        i11 = 0;
                        while (true) {
                            obj = arrayList2.get(i11);
                            if (obj instanceof C5161c) {
                                c5161c = (C5161c) obj;
                            } else {
                                c5161c = null;
                            }
                            if (c5161c != null) {
                                list = c5161c.f24152c;
                                arrayList.ensureCapacity(list.size() + arrayList.size());
                                size = list.size();
                                for (i12 = 0; i12 < size; i12++) {
                                    arrayList.add(list.get(i12));
                                }
                            }
                            if (i11 != iM15778h) {
                                break;
                            }
                            i11++;
                        }
                    }
                    this._interceptors = arrayList;
                    this.f24156c = false;
                    this.f24157d = null;
                } else {
                    int i14 = 0;
                    while (true) {
                        Object obj2 = arrayList2.get(i14);
                        C5161c c5161c2 = obj2 instanceof C5161c ? (C5161c) obj2 : null;
                        if (c5161c2 != null && !c5161c2.f24152c.isEmpty()) {
                            List list2 = c5161c2.f24152c;
                            c5161c2.f24153d = true;
                            this._interceptors = list2;
                            this.f24156c = false;
                            this.f24157d = c5161c2.f24150a;
                        } else if (i14 != iM15778h2) {
                            i14++;
                        } else {
                            arrayList = new ArrayList();
                            iM15778h = AbstractC7333p.m15778h(arrayList2);
                            if (iM15778h >= 0) {
                                i11 = 0;
                                while (true) {
                                    obj = arrayList2.get(i11);
                                    if (obj instanceof C5161c) {
                                        c5161c = (C5161c) obj;
                                    } else {
                                        c5161c = null;
                                    }
                                    if (c5161c != null) {
                                        list = c5161c.f24152c;
                                        arrayList.ensureCapacity(list.size() + arrayList.size());
                                        size = list.size();
                                        while (i12 < size) {
                                            arrayList.add(list.get(i12));
                                        }
                                    }
                                    if (i11 != iM15778h) {
                                        break;
                                        break;
                                    }
                                    i11++;
                                }
                            }
                            this._interceptors = arrayList;
                            this.f24156c = false;
                            this.f24157d = null;
                        }
                    }
                }
            }
        }
        this.f24156c = true;
        List list3 = (List) this._interceptors;
        AbstractC6405j.m14275c(list3);
        boolean zMo12627d = mo12627d();
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(subject, "subject");
        AbstractC6405j.m14278f(coroutineContext, "coroutineContext");
        return ((AbstractC5164f.f24159a || zMo12627d) ? new C5160b(context, list3, subject, coroutineContext) : new C5170l(subject, context, list3)).mo12618a(subject, abstractC9529c);
    }

    /* JADX INFO: renamed from: b */
    public final C5161c m12625b(C5165g c5165g) {
        ArrayList arrayList = this.f24154a;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayList.get(i11);
            if (obj == c5165g) {
                C5161c c5161c = new C5161c(c5165g, C5167i.f24163a);
                arrayList.set(i11, c5161c);
                return c5161c;
            }
            if (obj instanceof C5161c) {
                C5161c c5161c2 = (C5161c) obj;
                if (c5161c2.f24150a == c5165g) {
                    return c5161c2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m12626c(C5165g c5165g) {
        ArrayList arrayList = this.f24154a;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayList.get(i11);
            if (obj == c5165g || ((obj instanceof C5161c) && ((C5161c) obj).f24150a == c5165g)) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean mo12627d();

    /* JADX INFO: renamed from: e */
    public final boolean m12628e(C5165g c5165g) {
        ArrayList arrayList = this.f24154a;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = arrayList.get(i11);
            if (obj == c5165g) {
                return true;
            }
            if ((obj instanceof C5161c) && ((C5161c) obj).f24150a == c5165g) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m12629f(C5165g phase, Function3 function3) {
        AbstractC6405j.m14278f(phase, "phase");
        C5161c c5161cM12625b = m12625b(phase);
        if (c5161cM12625b == null) {
            throw new C1728c("Phase " + phase + " was not registered for this pipeline");
        }
        AbstractC6419x.m14300e(3, function3);
        List list = (List) this._interceptors;
        if (!this.f24154a.isEmpty() && list != null && !this.f24156c && AbstractC6419x.m14303h(list)) {
            if (AbstractC6405j.m14274b(this.f24157d, phase)) {
                list.add(function3);
            } else if (phase.equals(AbstractC7332o.m15729Q(this.f24154a)) || m12626c(phase) == AbstractC7333p.m15778h(this.f24154a)) {
                C5161c c5161cM12625b2 = m12625b(phase);
                AbstractC6405j.m14275c(c5161cM12625b2);
                c5161cM12625b2.m12623a(function3);
                list.add(function3);
            }
            this.f24155b++;
            return;
        }
        c5161cM12625b.m12623a(function3);
        this.f24155b++;
        this._interceptors = null;
        this.f24156c = false;
        this.f24157d = null;
    }
}
