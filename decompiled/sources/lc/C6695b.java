package lc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import p342oc.AbstractC7853a;
import p342oc.AbstractC7866n;
import p342oc.C7854b;
import p342oc.C7855c;
import p342oc.C7856d;
import p342oc.C7857e;
import p342oc.C7858f;
import p342oc.C7859g;
import p342oc.C7861i;
import p342oc.C7862j;
import p342oc.C7863k;
import p342oc.C7867o;
import p342oc.C7871s;
import p342oc.C7873u;
import p373pc.C8218c;
import p392qc.C8561b;

/* JADX INFO: renamed from: lc.b */
/* JADX INFO: loaded from: classes.dex */
public final class C6695b extends AbstractC6727z {

    /* JADX INFO: renamed from: H */
    public final ArrayList f29240H;

    /* JADX INFO: renamed from: L */
    public final ArrayList f29241L;

    /* JADX INFO: renamed from: M */
    public final ArrayList f29242M;

    /* JADX INFO: renamed from: Q */
    public C7855c f29243Q;

    /* JADX INFO: renamed from: X */
    public byte[] f29244X;

    /* JADX INFO: renamed from: e */
    public final C7873u f29245e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f29246f;

    /* JADX INFO: renamed from: s */
    public final HashMap f29247s;

    public C6695b(C7873u c7873u) {
        super(1, -1);
        if (c7873u == null) {
            throw new NullPointerException("thisClass == null");
        }
        this.f29245e = c7873u;
        this.f29246f = new ArrayList(20);
        this.f29247s = new HashMap(40);
        this.f29240H = new ArrayList(20);
        this.f29241L = new ArrayList(20);
        this.f29242M = new ArrayList(20);
        this.f29243Q = null;
    }

    /* JADX INFO: renamed from: l */
    public static void m14825l(C6703f c6703f, C8561b c8561b, String str, ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        if (c8561b.m17661d()) {
            c8561b.m17659b(0, "  " + str + ":");
        }
        int iMo14851c = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iMo14851c = ((AbstractC6709i) arrayList.get(i11)).mo14851c(c6703f, c8561b, iMo14851c, i11);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m14826n(C8561b c8561b, String str, int i11) {
        if (c8561b.m17661d()) {
            c8561b.m17660c(String.format("  %-21s %08x", str.concat("_size:"), Integer.valueOf(i11)));
        }
        c8561b.m17669m(i11);
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: a */
    public final void mo14818a(C6703f c6703f) {
        ArrayList<C6707h> arrayList = this.f29246f;
        if (!arrayList.isEmpty()) {
            m14828o();
            for (C6707h c6707h : arrayList) {
                c6707h.getClass();
                c6703f.f29280h.m14856m(c6707h.f29291b);
            }
        }
        ArrayList<C6707h> arrayList2 = this.f29240H;
        if (!arrayList2.isEmpty()) {
            Collections.sort(arrayList2);
            for (C6707h c6707h2 : arrayList2) {
                c6707h2.getClass();
                c6703f.f29280h.m14856m(c6707h2.f29291b);
            }
        }
        ArrayList<C6711j> arrayList3 = this.f29241L;
        if (!arrayList3.isEmpty()) {
            Collections.sort(arrayList3);
            for (C6711j c6711j : arrayList3) {
                c6711j.getClass();
                C6723v c6723v = c6703f.f29281i;
                C6726y c6726y = c6703f.f29273a;
                c6723v.m14864m(c6711j.f29295b);
                C6701e c6701e = c6711j.f29296c;
                if (c6701e != null) {
                    c6726y.m14865k(c6701e);
                }
            }
        }
        ArrayList<C6711j> arrayList4 = this.f29242M;
        if (arrayList4.isEmpty()) {
            return;
        }
        Collections.sort(arrayList4);
        for (C6711j c6711j2 : arrayList4) {
            c6711j2.getClass();
            C6723v c6723v2 = c6703f.f29281i;
            C6726y c6726y2 = c6703f.f29273a;
            c6723v2.m14864m(c6711j2.f29295b);
            C6701e c6701e2 = c6711j2.f29296c;
            if (c6701e2 != null) {
                c6726y2.m14865k(c6701e2);
            }
        }
    }

    @Override // lc.AbstractC6717p
    /* JADX INFO: renamed from: b */
    public final EnumC6718q mo14819b() {
        return EnumC6718q.TYPE_CLASS_DATA_ITEM;
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: i */
    public final void mo14821i(C6726y c6726y, int i11) {
        C8561b c8561b = new C8561b();
        m14827m(c6726y.f29259b, c8561b);
        int i12 = c8561b.f36180c;
        byte[] bArr = new byte[i12];
        System.arraycopy(c8561b.f36179b, 0, bArr, 0, i12);
        this.f29244X = bArr;
        m14871j(i12);
    }

    @Override // lc.AbstractC6727z
    /* JADX INFO: renamed from: k */
    public final void mo14822k(C6703f c6703f, C8561b c8561b) {
        if (c8561b.m17661d()) {
            m14827m(c6703f, c8561b);
        } else {
            c8561b.m17664h(this.f29244X);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m14827m(C6703f c6703f, C8561b c8561b) {
        boolean zM17661d = c8561b.m17661d();
        if (zM17661d) {
            c8561b.m17659b(0, m14869g() + " class data for " + this.f29245e.f32748a.mo13896a());
        }
        ArrayList arrayList = this.f29246f;
        m14826n(c8561b, "static_fields", arrayList.size());
        ArrayList arrayList2 = this.f29240H;
        m14826n(c8561b, "instance_fields", arrayList2.size());
        ArrayList arrayList3 = this.f29241L;
        m14826n(c8561b, "direct_methods", arrayList3.size());
        ArrayList arrayList4 = this.f29242M;
        m14826n(c8561b, "virtual_methods", arrayList4.size());
        m14825l(c6703f, c8561b, "static_fields", arrayList);
        m14825l(c6703f, c8561b, "instance_fields", arrayList2);
        m14825l(c6703f, c8561b, "direct_methods", arrayList3);
        m14825l(c6703f, c8561b, "virtual_methods", arrayList4);
        if (zM17661d) {
            c8561b.m17662e();
        }
    }

    /* JADX INFO: renamed from: o */
    public final C7855c m14828o() {
        HashMap map;
        C7855c c7855c;
        AbstractC7853a abstractC7853a;
        if (this.f29243Q == null) {
            ArrayList arrayList = this.f29246f;
            if (arrayList.size() != 0) {
                Collections.sort(arrayList);
                int size = arrayList.size();
                while (true) {
                    map = this.f29247s;
                    if (size <= 0) {
                        break;
                    }
                    AbstractC7853a abstractC7853a2 = (AbstractC7853a) map.get((C6707h) arrayList.get(size - 1));
                    if (abstractC7853a2 instanceof AbstractC7866n) {
                        if (((AbstractC7866n) abstractC7853a2).mo16611h() != 0) {
                            break;
                        }
                        size--;
                    } else {
                        if (abstractC7853a2 != null) {
                            break;
                        }
                        size--;
                    }
                }
                if (size == 0) {
                    c7855c = null;
                } else {
                    C7854b c7854b = new C7854b(size);
                    for (int i11 = 0; i11 < size; i11++) {
                        C6707h c6707h = (C6707h) arrayList.get(i11);
                        AbstractC7853a abstractC7853a3 = (AbstractC7853a) map.get(c6707h);
                        if (abstractC7853a3 == null) {
                            C8218c type = c6707h.f29291b.getType();
                            switch (type.f34721b) {
                                case 1:
                                    abstractC7853a = C7856d.f32725b;
                                    break;
                                case 2:
                                    abstractC7853a = C7857e.f32727b;
                                    break;
                                case 3:
                                    abstractC7853a = C7858f.f32728b;
                                    break;
                                case 4:
                                    abstractC7853a = C7859g.f32729b;
                                    break;
                                case 5:
                                    abstractC7853a = C7861i.f32730b;
                                    break;
                                case 6:
                                    abstractC7853a = C7862j.f32732c;
                                    break;
                                case 7:
                                    abstractC7853a = C7867o.f32736b;
                                    break;
                                case 8:
                                    abstractC7853a = C7871s.f32743b;
                                    break;
                                case 9:
                                    abstractC7853a = C7863k.f32733a;
                                    break;
                                default:
                                    throw new UnsupportedOperationException("no zero for type: " + type.mo13896a());
                            }
                            abstractC7853a3 = abstractC7853a;
                        }
                        c7854b.m17673e(i11, abstractC7853a3);
                    }
                    c7854b.f36196a = false;
                    c7855c = new C7855c(c7854b);
                }
                this.f29243Q = c7855c;
            }
        }
        return this.f29243Q;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m14829p() {
        return this.f29246f.isEmpty() && this.f29240H.isEmpty() && this.f29241L.isEmpty() && this.f29242M.isEmpty();
    }
}
