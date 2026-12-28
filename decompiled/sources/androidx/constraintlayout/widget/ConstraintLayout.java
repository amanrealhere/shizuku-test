package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.protobuf.EnumC1814f0;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sdk.routines.p070v3.data.result.CustomCodeBase;
import com.samsung.android.spen.pen.engine.writingview.SpenWritingView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import p004a3.C0076d;
import p004a3.C0077e;
import p004a3.C0080h;
import p043c3.AbstractC1526l;
import p043c3.C1515a;
import p043c3.C1522h;
import p043c3.C1523i;
import p043c3.C1525k;
import p043c3.EnumC1518d;
import p043c3.EnumC1521g;
import p082d3.AbstractC3845t;
import p082d3.C3828c;
import p082d3.C3830e;
import p082d3.C3835j;
import p082d3.C3838m;
import p082d3.C3841p;
import p137f3.AbstractC4539e;
import p137f3.AbstractC4541g;
import p137f3.AbstractC4553s;
import p137f3.AbstractC4555u;
import p137f3.C4535a;
import p137f3.C4542h;
import p137f3.C4543i;
import p137f3.C4544j;
import p137f3.C4545k;
import p137f3.C4552r;
import p137f3.C4556v;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: m2 */
    public static C4556v f1426m2;

    /* JADX INFO: renamed from: H */
    public boolean f1427H;

    /* JADX INFO: renamed from: L */
    public int f1428L;

    /* JADX INFO: renamed from: M */
    public C4552r f1429M;

    /* JADX INFO: renamed from: Q */
    public C0080h f1430Q;

    /* JADX INFO: renamed from: V1 */
    public int f1431V1;

    /* JADX INFO: renamed from: a */
    public final SparseArray f1432a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f1433b;

    /* JADX INFO: renamed from: c */
    public final C1523i f1434c;

    /* JADX INFO: renamed from: d */
    public int f1435d;

    /* JADX INFO: renamed from: e */
    public int f1436e;

    /* JADX INFO: renamed from: f */
    public int f1437f;

    /* JADX INFO: renamed from: h2 */
    public HashMap f1438h2;

    /* JADX INFO: renamed from: i2 */
    public final SparseArray f1439i2;

    /* JADX INFO: renamed from: j2 */
    public final C4543i f1440j2;

    /* JADX INFO: renamed from: k2 */
    public int f1441k2;

    /* JADX INFO: renamed from: l2 */
    public int f1442l2;

    /* JADX INFO: renamed from: s */
    public int f1443s;

    public ConstraintLayout(Context context) {
        super(context);
        this.f1432a = new SparseArray();
        this.f1433b = new ArrayList(4);
        this.f1434c = new C1523i();
        this.f1435d = 0;
        this.f1436e = 0;
        this.f1437f = EnumC1814f0.EDITION_MAX_VALUE;
        this.f1443s = EnumC1814f0.EDITION_MAX_VALUE;
        this.f1427H = true;
        this.f1428L = 257;
        this.f1429M = null;
        this.f1430Q = null;
        this.f1431V1 = -1;
        this.f1438h2 = new HashMap();
        this.f1439i2 = new SparseArray();
        this.f1440j2 = new C4543i(this, this);
        this.f1441k2 = 0;
        this.f1442l2 = 0;
        m788b(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static C4556v getSharedValues() {
        if (f1426m2 == null) {
            C4556v c4556v = new C4556v();
            new SparseIntArray();
            new HashMap();
            f1426m2 = c4556v;
        }
        return f1426m2;
    }

    /* JADX INFO: renamed from: a */
    public final C1522h m787a(View view) {
        if (view == this) {
            return this.f1434c;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C4542h) {
            return ((C4542h) view.getLayoutParams()).f22278p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C4542h) {
            return ((C4542h) view.getLayoutParams()).f22278p0;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m788b(AttributeSet attributeSet, int i11, int i12) {
        C1523i c1523i = this.f1434c;
        c1523i.f6163f0 = this;
        C4543i c4543i = this.f1440j2;
        c1523i.f6208t0 = c4543i;
        c1523i.f6206r0.f20334f = c4543i;
        this.f1432a.put(getId(), this);
        this.f1429M = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC4555u.f22426b, i11, i12);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i13 = 0; i13 < indexCount; i13++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i13);
                if (index == 16) {
                    this.f1435d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1435d);
                } else if (index == 17) {
                    this.f1436e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1436e);
                } else if (index == 14) {
                    this.f1437f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1437f);
                } else if (index == 15) {
                    this.f1443s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f1443s);
                } else if (index == 113) {
                    this.f1428L = typedArrayObtainStyledAttributes.getInt(index, this.f1428L);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m789c(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f1430Q = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C4552r c4552r = new C4552r();
                        this.f1429M = c4552r;
                        c4552r.m11994f(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f1429M = null;
                    }
                    this.f1431V1 = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        c1523i.f6195C0 = this.f1428L;
        C0077e.f181p = c1523i.m3405S(512);
    }

    /* JADX INFO: renamed from: c */
    public final void m789c(int i11) {
        String str;
        Context context = getContext();
        C0080h c0080h = new C0080h(25);
        c0080h.f202b = new SparseArray();
        c0080h.f203c = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            C4544j c4544j = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                c0080h.m261E(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                c4544j = new C4544j(context, xml);
                                ((SparseArray) c0080h.f202b).put(c4544j.f22297a, c4544j);
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                C4545k c4545k = new C4545k(context, xml);
                                if (c4544j != null) {
                                    c4544j.f22298b.add(c4545k);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
        this.f1430Q = c0080h;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C4542h;
    }

    /* JADX WARN: Code duplicated, block: B:235:0x047e  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5 A[PHI: r12
      0x00c5: PHI (r12v32 c3.g) = (r12v31 c3.g), (r12v1 c3.g) binds: [B:35:0x00d2, B:31:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    public final void m790d(C1523i c1523i, int i11, int i12, int i13) {
        EnumC1521g enumC1521g;
        EnumC1521g enumC1521g2;
        int i14;
        int iMin;
        int iMax;
        int iMax2;
        char c11;
        int i15;
        boolean z9;
        boolean z11;
        C4543i c4543i;
        boolean zM3403P;
        int i16;
        int i17;
        boolean z12;
        boolean z13;
        ArrayList arrayList;
        C4543i c4543i2;
        int i18;
        C3838m c3838m;
        C3841p c3841p;
        int i19;
        int i21;
        int i22;
        boolean z14;
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size2 = View.MeasureSpec.getSize(i13);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i23 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        C4543i c4543i3 = this.f1440j2;
        c4543i3.f22289a = iMax3;
        c4543i3.f22290b = iMax4;
        c4543i3.f22291c = paddingWidth;
        c4543i3.f22292d = i23;
        c4543i3.f22293e = i12;
        c4543i3.f22294f = i13;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i24 = size - paddingWidth;
        int i25 = size2 - i23;
        int i26 = c4543i3.f22292d;
        int i27 = c4543i3.f22291c;
        EnumC1521g enumC1521g3 = EnumC1521g.FIXED;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            enumC1521g = EnumC1521g.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f1435d);
                EnumC1521g enumC1521g4 = enumC1521g;
                iMin = iMax;
                enumC1521g2 = enumC1521g4;
                i14 = Integer.MIN_VALUE;
            } else {
                enumC1521g2 = enumC1521g;
                i14 = Integer.MIN_VALUE;
                iMin = i24;
            }
        } else if (mode != 0) {
            iMin = mode != 1073741824 ? 0 : Math.min(this.f1437f - i27, i24);
            i14 = Integer.MIN_VALUE;
            enumC1521g2 = enumC1521g3;
        } else {
            enumC1521g = EnumC1521g.WRAP_CONTENT;
            if (childCount == 0) {
                iMax = Math.max(0, this.f1435d);
                EnumC1521g enumC1521g5 = enumC1521g;
                iMin = iMax;
                enumC1521g2 = enumC1521g5;
                i14 = Integer.MIN_VALUE;
            } else {
                iMin = 0;
                i14 = Integer.MIN_VALUE;
                enumC1521g2 = enumC1521g;
            }
        }
        if (mode2 == i14) {
            enumC1521g3 = EnumC1521g.WRAP_CONTENT;
            iMax2 = childCount == 0 ? Math.max(0, this.f1436e) : i25;
        } else if (mode2 == 0) {
            enumC1521g3 = EnumC1521g.WRAP_CONTENT;
            if (childCount == 0) {
                iMax2 = Math.max(0, this.f1436e);
            } else {
                iMax2 = 0;
            }
        } else if (mode2 != 1073741824) {
            iMax2 = 0;
        } else {
            iMax2 = Math.min(this.f1443s - i26, i25);
        }
        int iM3390o = c1523i.m3390o();
        C3830e c3830e = c1523i.f6206r0;
        int[] iArr = c1523i.f6128C;
        if (iMin == iM3390o && iMax2 == c1523i.m3386i()) {
            c11 = 1;
        } else {
            c3830e.f20331c = true;
            c11 = 1;
        }
        c1523i.f6150Y = 0;
        c1523i.f6151Z = 0;
        iArr[0] = this.f1437f - i27;
        iArr[c11] = this.f1443s - i26;
        c1523i.f6155b0 = 0;
        c1523i.f6157c0 = 0;
        c1523i.m3375I(enumC1521g2);
        c1523i.m3377K(iMin);
        c1523i.m3376J(enumC1521g3);
        c1523i.m3374H(iMax2);
        int i28 = this.f1435d - i27;
        if (i28 < 0) {
            c1523i.f6155b0 = 0;
        } else {
            c1523i.f6155b0 = i28;
        }
        int i29 = this.f1436e - i26;
        if (i29 < 0) {
            c1523i.f6157c0 = 0;
        } else {
            c1523i.f6157c0 = i29;
        }
        c1523i.f6211w0 = iMax5;
        c1523i.f6212x0 = iMax3;
        C0076d c0076d = c1523i.f6205q0;
        C1523i c1523i2 = (C1523i) c0076d.f180d;
        ArrayList arrayList2 = (ArrayList) c0076d.f178b;
        C4543i c4543i4 = c1523i.f6208t0;
        int size3 = c1523i.f6204p0.size();
        int iM3390o2 = c1523i.m3390o();
        int iM3386i = c1523i.m3386i();
        boolean zM3410c = AbstractC1526l.m3410c(i11, 128);
        boolean z15 = zM3410c || AbstractC1526l.m3410c(i11, 64);
        if (z15) {
            int i31 = 0;
            while (true) {
                if (i31 < size3) {
                    boolean z16 = z15;
                    C1522h c1522h = (C1522h) c1523i.f6204p0.get(i31);
                    int i32 = i31;
                    EnumC1521g[] enumC1521gArr = c1522h.f6144S;
                    EnumC1521g enumC1521g6 = enumC1521gArr[0];
                    i15 = size3;
                    EnumC1521g enumC1521g7 = EnumC1521g.MATCH_CONSTRAINT;
                    boolean z17 = (enumC1521g6 == enumC1521g7) && (enumC1521gArr[1] == enumC1521g7) && c1522h.f6148W > 0.0f;
                    if ((c1522h.m3397v() && z17) || ((c1522h.m3398w() && z17) || c1522h.m3397v() || c1522h.m3398w())) {
                        z9 = false;
                    } else {
                        i31 = i32 + 1;
                        z15 = z16;
                        size3 = i15;
                    }
                } else {
                    i15 = size3;
                    z9 = z15;
                }
            }
        } else {
            i15 = size3;
            z9 = z15;
        }
        boolean z18 = z9 & ((mode == 1073741824 && mode2 == 1073741824) || zM3410c);
        if (z18) {
            int iMin2 = Math.min(iArr[0], i24);
            int iMin3 = Math.min(iArr[1], i25);
            int i33 = 1073741824;
            if (mode == 1073741824) {
                if (c1523i.m3390o() != iMin2) {
                    c1523i.m3377K(iMin2);
                    c3830e.f20330b = true;
                }
                i33 = 1073741824;
            }
            if (mode2 == i33 && c1523i.m3386i() != iMin3) {
                c1523i.m3374H(iMin3);
                c3830e.f20330b = true;
            }
            if (mode == i33 && mode2 == i33) {
                ArrayList<AbstractC3845t> arrayList3 = c3830e.f20333e;
                C1523i c1523i3 = c3830e.f20329a;
                if (c3830e.f20330b || c3830e.f20331c) {
                    for (C1522h c1522h2 : c1523i3.f6204p0) {
                        c1522h2.m3383f();
                        c1522h2.f6152a = false;
                        c1522h2.f6158d.m11211n();
                        c1522h2.f6160e.m11214m();
                        z18 = z18;
                    }
                    z11 = z18;
                    c1523i3.m3383f();
                    i22 = 0;
                    c1523i3.f6152a = false;
                    c1523i3.f6158d.m11211n();
                    c1523i3.f6160e.m11214m();
                    c3830e.f20331c = false;
                } else {
                    z11 = z18;
                    i22 = 0;
                }
                c3830e.m11190b(c3830e.f20332d);
                c1523i3.f6150Y = i22;
                EnumC1521g[] enumC1521gArr2 = c1523i3.f6144S;
                c1523i3.f6151Z = i22;
                EnumC1521g enumC1521gM3385h = c1523i3.m3385h(i22);
                EnumC1521g enumC1521gM3385h2 = c1523i3.m3385h(1);
                if (c3830e.f20330b) {
                    c3830e.m11191c();
                }
                int iM3391p = c1523i3.m3391p();
                int iM3392q = c1523i3.m3392q();
                c4543i = c4543i4;
                c1523i3.f6158d.f20372h.mo11198d(iM3391p);
                c1523i3.f6160e.f20372h.mo11198d(iM3392q);
                c3830e.m11195g();
                EnumC1521g enumC1521g8 = EnumC1521g.WRAP_CONTENT;
                if (enumC1521gM3385h == enumC1521g8 || enumC1521gM3385h2 == enumC1521g8) {
                    if (zM3410c) {
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            if (!((AbstractC3845t) it.next()).mo11186k()) {
                                zM3410c = false;
                                break;
                            }
                        }
                    }
                    if (zM3410c && enumC1521gM3385h == EnumC1521g.WRAP_CONTENT) {
                        c1523i3.m3375I(EnumC1521g.FIXED);
                        c1523i3.m3377K(c3830e.m11192d(c1523i3, 0));
                        c1523i3.f6158d.f20369e.mo11198d(c1523i3.m3390o());
                    }
                    if (zM3410c && enumC1521gM3385h2 == EnumC1521g.WRAP_CONTENT) {
                        c1523i3.m3376J(EnumC1521g.FIXED);
                        c1523i3.m3374H(c3830e.m11192d(c1523i3, 1));
                        c1523i3.f6160e.f20369e.mo11198d(c1523i3.m3386i());
                    }
                } else {
                    iM3391p = iM3391p;
                }
                EnumC1521g enumC1521g9 = enumC1521gArr2[0];
                EnumC1521g enumC1521g10 = EnumC1521g.FIXED;
                if (enumC1521g9 == enumC1521g10 || enumC1521g9 == EnumC1521g.MATCH_PARENT) {
                    int iM3390o3 = c1523i3.m3390o() + iM3391p;
                    c1523i3.f6158d.f20373i.mo11198d(iM3390o3);
                    c1523i3.f6158d.f20369e.mo11198d(iM3390o3 - iM3391p);
                    c3830e.m11195g();
                    EnumC1521g enumC1521g11 = enumC1521gArr2[1];
                    if (enumC1521g11 == enumC1521g10 || enumC1521g11 == EnumC1521g.MATCH_PARENT) {
                        int iM3386i2 = c1523i3.m3386i() + iM3392q;
                        c1523i3.f6160e.f20373i.mo11198d(iM3386i2);
                        c1523i3.f6160e.f20369e.mo11198d(iM3386i2 - iM3392q);
                    }
                    c3830e.m11195g();
                    z14 = true;
                } else {
                    z14 = false;
                }
                for (AbstractC3845t abstractC3845t : arrayList3) {
                    if (abstractC3845t.f20366b != c1523i3 || abstractC3845t.f20371g) {
                        abstractC3845t.mo11183e();
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        zM3403P = true;
                        break;
                    }
                    AbstractC3845t abstractC3845t2 = (AbstractC3845t) it2.next();
                    if (z14 || abstractC3845t2.f20366b != c1523i3) {
                        if (!abstractC3845t2.f20372h.f20346j || ((!abstractC3845t2.f20373i.f20346j && !(abstractC3845t2 instanceof C3835j)) || (!abstractC3845t2.f20369e.f20346j && !(abstractC3845t2 instanceof C3828c) && !(abstractC3845t2 instanceof C3835j)))) {
                            zM3403P = false;
                            break;
                        }
                    }
                }
                c1523i3.m3375I(enumC1521gM3385h);
                c1523i3.m3376J(enumC1521gM3385h2);
                i16 = 2;
                i21 = 1073741824;
            } else {
                z11 = z18;
                c4543i = c4543i4;
                C1523i c1523i4 = c3830e.f20329a;
                if (c3830e.f20330b) {
                    for (C1522h c1522h3 : c1523i4.f6204p0) {
                        c1522h3.m3383f();
                        c1522h3.f6152a = false;
                        C3838m c3838m2 = c1522h3.f6158d;
                        c3838m2.f20369e.f20346j = false;
                        c3838m2.f20371g = false;
                        c3838m2.m11211n();
                        C3841p c3841p2 = c1522h3.f6160e;
                        c3841p2.f20369e.f20346j = false;
                        c3841p2.f20371g = false;
                        c3841p2.m11214m();
                    }
                    i19 = 0;
                    c1523i4.m3383f();
                    c1523i4.f6152a = false;
                    C3838m c3838m3 = c1523i4.f6158d;
                    c3838m3.f20369e.f20346j = false;
                    c3838m3.f20371g = false;
                    c3838m3.m11211n();
                    C3841p c3841p3 = c1523i4.f6160e;
                    c3841p3.f20369e.f20346j = false;
                    c3841p3.f20371g = false;
                    c3841p3.m11214m();
                    c3830e.m11191c();
                } else {
                    i19 = 0;
                }
                c3830e.m11190b(c3830e.f20332d);
                c1523i4.f6150Y = i19;
                c1523i4.f6151Z = i19;
                c1523i4.f6158d.f20372h.mo11198d(i19);
                c1523i4.f6160e.f20372h.mo11198d(i19);
                i21 = 1073741824;
                if (mode == 1073741824) {
                    zM3403P = c1523i.m3403P(i19, zM3410c);
                    i16 = 1;
                } else {
                    zM3403P = true;
                    i16 = 0;
                }
                if (mode2 == 1073741824) {
                    zM3403P &= c1523i.m3403P(1, zM3410c);
                    i16++;
                }
            }
            if (zM3403P) {
                c1523i.mo3378L(mode == i21, mode2 == i21);
            }
        } else {
            z11 = z18;
            c4543i = c4543i4;
            zM3403P = false;
            i16 = 0;
        }
        if (zM3403P && i16 == 2) {
            return;
        }
        int i34 = c1523i.f6195C0;
        if (i15 > 0) {
            int size4 = c1523i.f6204p0.size();
            boolean zM3405S = c1523i.m3405S(64);
            C4543i c4543i5 = c1523i.f6208t0;
            int i35 = 0;
            while (i35 < size4) {
                C1522h c1522h4 = (C1522h) c1523i.f6204p0.get(i35);
                if ((c1522h4 instanceof C1525k) || (c1522h4 instanceof C1515a)) {
                    i18 = size4;
                } else {
                    c1522h4.getClass();
                    if (zM3405S && (c3838m = c1522h4.f6158d) != null && (c3841p = c1522h4.f6160e) != null && c3838m.f20369e.f20346j && c3841p.f20369e.f20346j) {
                        i18 = size4;
                    } else {
                        EnumC1521g enumC1521gM3385h3 = c1522h4.m3385h(0);
                        EnumC1521g enumC1521gM3385h4 = c1522h4.m3385h(1);
                        EnumC1521g enumC1521g12 = EnumC1521g.MATCH_CONSTRAINT;
                        i18 = size4;
                        boolean z19 = enumC1521gM3385h3 == enumC1521g12 && c1522h4.f6184r != 1 && enumC1521gM3385h4 == enumC1521g12 && c1522h4.f6185s != 1;
                        if (!z19 && c1523i.m3405S(1)) {
                            if (enumC1521gM3385h3 == enumC1521g12 && c1522h4.f6184r == 0 && enumC1521gM3385h4 != enumC1521g12 && !c1522h4.m3397v()) {
                                z19 = true;
                            }
                            if (enumC1521gM3385h4 == enumC1521g12 && c1522h4.f6185s == 0 && enumC1521gM3385h3 != enumC1521g12 && !c1522h4.m3397v()) {
                                z19 = true;
                            }
                            if ((enumC1521gM3385h3 == enumC1521g12 || enumC1521gM3385h4 == enumC1521g12) && c1522h4.f6148W > 0.0f) {
                                z19 = true;
                            }
                        }
                        if (!z19) {
                            c0076d.m227v(0, c1522h4, c4543i5);
                        }
                    }
                }
                i35++;
                size4 = i18;
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) c4543i5.f22295g;
            int childCount2 = constraintLayout.getChildCount();
            ArrayList arrayList4 = constraintLayout.f1433b;
            for (int i36 = 0; i36 < childCount2; i36++) {
                constraintLayout.getChildAt(i36);
            }
            int size5 = arrayList4.size();
            if (size5 > 0) {
                for (int i37 = 0; i37 < size5; i37++) {
                    ((AbstractC4539e) arrayList4.get(i37)).getClass();
                }
            }
        }
        c0076d.m207N(c1523i);
        int size6 = arrayList2.size();
        int i38 = 0;
        if (i15 > 0) {
            c0076d.m201H(c1523i, 0, iM3390o2, iM3386i);
        }
        if (size6 > 0) {
            EnumC1521g[] enumC1521gArr3 = c1523i.f6144S;
            EnumC1521g enumC1521g13 = enumC1521gArr3[0];
            EnumC1521g enumC1521g14 = EnumC1521g.WRAP_CONTENT;
            boolean z21 = enumC1521g13 == enumC1521g14;
            boolean z22 = enumC1521gArr3[1] == enumC1521g14;
            int iMax7 = Math.max(c1523i.m3390o(), c1523i2.f6155b0);
            int iMax8 = Math.max(c1523i.m3386i(), c1523i2.f6157c0);
            for (int i39 = 0; i39 < size6; i39++) {
            }
            int i41 = 0;
            while (i41 < 2) {
                int i42 = i38;
                int i43 = i42;
                while (i42 < size6) {
                    C1522h c1522h5 = (C1522h) arrayList2.get(i42);
                    if ((c1522h5 instanceof C1515a) || (c1522h5 instanceof C1525k)) {
                        i17 = size6;
                    } else {
                        i17 = size6;
                        if (c1522h5.f6165g0 != 8 && (!z11 || !c1522h5.f6158d.f20369e.f20346j || !c1522h5.f6160e.f20369e.f20346j)) {
                            int iM3390o4 = c1522h5.m3390o();
                            int iM3386i3 = c1522h5.m3386i();
                            z12 = z22;
                            int i44 = c1522h5.f6153a0;
                            z13 = z21;
                            arrayList = arrayList2;
                            c4543i2 = c4543i;
                            int i45 = (c0076d.m227v(i41 == 1 ? 2 : 1, c1522h5, c4543i2) ? 1 : 0) | i43;
                            int iM3390o5 = c1522h5.m3390o();
                            int i46 = i45;
                            int iM3386i4 = c1522h5.m3386i();
                            if (iM3390o5 != iM3390o4) {
                                c1522h5.m3377K(iM3390o5);
                                if (z13 && c1522h5.m3391p() + c1522h5.f6146U > iMax7) {
                                    iMax7 = Math.max(iMax7, c1522h5.mo3384g(EnumC1518d.RIGHT).m3359d() + c1522h5.m3391p() + c1522h5.f6146U);
                                }
                                i46 = 1;
                            }
                            if (iM3386i4 != iM3386i3) {
                                c1522h5.m3374H(iM3386i4);
                                if (z12 && c1522h5.m3392q() + c1522h5.f6147V > iMax8) {
                                    iMax8 = Math.max(iMax8, c1522h5.mo3384g(EnumC1518d.BOTTOM).m3359d() + c1522h5.m3392q() + c1522h5.f6147V);
                                }
                                i46 = 1;
                            }
                            i43 = (!c1522h5.f6130E || i44 == c1522h5.f6153a0) ? i46 : 1;
                        }
                        i42++;
                        size6 = i17;
                        z22 = z12;
                        c4543i = c4543i2;
                        z21 = z13;
                        arrayList2 = arrayList;
                    }
                    z12 = z22;
                    z13 = z21;
                    arrayList = arrayList2;
                    c4543i2 = c4543i;
                    i42++;
                    size6 = i17;
                    z22 = z12;
                    c4543i = c4543i2;
                    z21 = z13;
                    arrayList2 = arrayList;
                }
                int i47 = size6;
                boolean z23 = z22;
                boolean z24 = z21;
                ArrayList arrayList5 = arrayList2;
                C4543i c4543i6 = c4543i;
                if (i43 == 0) {
                    break;
                }
                i41++;
                c0076d.m201H(c1523i, i41, iM3390o2, iM3386i);
                size6 = i47;
                z22 = z23;
                c4543i = c4543i6;
                z21 = z24;
                arrayList2 = arrayList5;
                i38 = 0;
            }
        }
        c1523i.f6195C0 = i34;
        C0077e.f181p = c1523i.m3405S(512);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f1433b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC4539e) arrayList.get(i11)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i13 = Integer.parseInt(strArrSplit[0]);
                        int i14 = Integer.parseInt(strArrSplit[1]);
                        int i15 = Integer.parseInt(strArrSplit[2]);
                        int i16 = (int) ((i13 / 1080.0f) * width);
                        int i17 = (int) ((i14 / 1920.0f) * height);
                        int i18 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f11 = i16;
                        float f12 = i17;
                        float f13 = i16 + ((int) ((i15 / 1080.0f) * width));
                        canvas.drawLine(f11, f12, f13, f12, paint);
                        float f14 = i17 + i18;
                        canvas.drawLine(f13, f12, f13, f14, paint);
                        canvas.drawLine(f13, f14, f11, f14, paint);
                        canvas.drawLine(f11, f14, f11, f12, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f11, f12, f13, f14, paint);
                        canvas.drawLine(f11, f14, f13, f12, paint);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m791e(C1522h c1522h, C4542h c4542h, SparseArray sparseArray, int i11, EnumC1518d enumC1518d) {
        View view = (View) this.f1432a.get(i11);
        C1522h c1522h2 = (C1522h) sparseArray.get(i11);
        if (c1522h2 == null || view == null || !(view.getLayoutParams() instanceof C4542h)) {
            return;
        }
        c4542h.f22252c0 = true;
        EnumC1518d enumC1518d2 = EnumC1518d.BASELINE;
        if (enumC1518d == enumC1518d2) {
            C4542h c4542h2 = (C4542h) view.getLayoutParams();
            c4542h2.f22252c0 = true;
            c4542h2.f22278p0.f6130E = true;
        }
        c1522h.mo3384g(enumC1518d2).m3356a(c1522h2.mo3384g(enumC1518d), c4542h.f22224D, c4542h.f22223C);
        c1522h.f6130E = true;
        c1522h.mo3384g(EnumC1518d.TOP).m3362g();
        c1522h.mo3384g(EnumC1518d.BOTTOM).m3362g();
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.f1427H = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C4542h(-2, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C4542h c4542h = new C4542h(context, attributeSet);
        c4542h.f22247a = -1;
        c4542h.f22249b = -1;
        c4542h.f22251c = -1.0f;
        c4542h.f22253d = true;
        c4542h.f22255e = -1;
        c4542h.f22257f = -1;
        c4542h.f22259g = -1;
        c4542h.f22261h = -1;
        c4542h.f22263i = -1;
        c4542h.f22265j = -1;
        c4542h.f22267k = -1;
        c4542h.f22269l = -1;
        c4542h.f22271m = -1;
        c4542h.f22273n = -1;
        c4542h.f22275o = -1;
        c4542h.f22277p = -1;
        c4542h.f22279q = 0;
        c4542h.f22280r = 0.0f;
        c4542h.f22281s = -1;
        c4542h.f22282t = -1;
        c4542h.f22283u = -1;
        c4542h.f22284v = -1;
        c4542h.f22285w = Integer.MIN_VALUE;
        c4542h.f22286x = Integer.MIN_VALUE;
        c4542h.f22287y = Integer.MIN_VALUE;
        c4542h.f22288z = Integer.MIN_VALUE;
        c4542h.f22221A = Integer.MIN_VALUE;
        c4542h.f22222B = Integer.MIN_VALUE;
        c4542h.f22223C = Integer.MIN_VALUE;
        c4542h.f22224D = 0;
        c4542h.f22225E = 0.5f;
        c4542h.f22226F = 0.5f;
        c4542h.f22227G = null;
        c4542h.f22228H = -1.0f;
        c4542h.f22229I = -1.0f;
        c4542h.f22230J = 0;
        c4542h.f22231K = 0;
        c4542h.f22232L = 0;
        c4542h.f22233M = 0;
        c4542h.f22234N = 0;
        c4542h.f22235O = 0;
        c4542h.f22236P = 0;
        c4542h.f22237Q = 0;
        c4542h.f22238R = 1.0f;
        c4542h.f22239S = 1.0f;
        c4542h.f22240T = -1;
        c4542h.f22241U = -1;
        c4542h.f22242V = -1;
        c4542h.f22243W = false;
        c4542h.f22244X = false;
        c4542h.f22245Y = null;
        c4542h.f22246Z = 0;
        c4542h.f22248a0 = true;
        c4542h.f22250b0 = true;
        c4542h.f22252c0 = false;
        c4542h.f22254d0 = false;
        c4542h.f22256e0 = false;
        c4542h.f22258f0 = -1;
        c4542h.f22260g0 = -1;
        c4542h.f22262h0 = -1;
        c4542h.f22264i0 = -1;
        c4542h.f22266j0 = Integer.MIN_VALUE;
        c4542h.f22268k0 = Integer.MIN_VALUE;
        c4542h.f22270l0 = 0.5f;
        c4542h.f22278p0 = new C1522h();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC4555u.f22426b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            int i12 = AbstractC4541g.f22220a.get(index);
            switch (i12) {
                case 1:
                    c4542h.f22242V = typedArrayObtainStyledAttributes.getInt(index, c4542h.f22242V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22277p);
                    c4542h.f22277p = resourceId;
                    if (resourceId == -1) {
                        c4542h.f22277p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    c4542h.f22279q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22279q);
                    break;
                case 4:
                    float f11 = typedArrayObtainStyledAttributes.getFloat(index, c4542h.f22280r) % 360.0f;
                    c4542h.f22280r = f11;
                    if (f11 < 0.0f) {
                        c4542h.f22280r = (360.0f - f11) % 360.0f;
                    }
                    break;
                case 5:
                    c4542h.f22247a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c4542h.f22247a);
                    break;
                case 6:
                    c4542h.f22249b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c4542h.f22249b);
                    break;
                case 7:
                    c4542h.f22251c = typedArrayObtainStyledAttributes.getFloat(index, c4542h.f22251c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22255e);
                    c4542h.f22255e = resourceId2;
                    if (resourceId2 == -1) {
                        c4542h.f22255e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22257f);
                    c4542h.f22257f = resourceId3;
                    if (resourceId3 == -1) {
                        c4542h.f22257f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22259g);
                    c4542h.f22259g = resourceId4;
                    if (resourceId4 == -1) {
                        c4542h.f22259g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22261h);
                    c4542h.f22261h = resourceId5;
                    if (resourceId5 == -1) {
                        c4542h.f22261h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22263i);
                    c4542h.f22263i = resourceId6;
                    if (resourceId6 == -1) {
                        c4542h.f22263i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22265j);
                    c4542h.f22265j = resourceId7;
                    if (resourceId7 == -1) {
                        c4542h.f22265j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22267k);
                    c4542h.f22267k = resourceId8;
                    if (resourceId8 == -1) {
                        c4542h.f22267k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22269l);
                    c4542h.f22269l = resourceId9;
                    if (resourceId9 == -1) {
                        c4542h.f22269l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22271m);
                    c4542h.f22271m = resourceId10;
                    if (resourceId10 == -1) {
                        c4542h.f22271m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22281s);
                    c4542h.f22281s = resourceId11;
                    if (resourceId11 == -1) {
                        c4542h.f22281s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22282t);
                    c4542h.f22282t = resourceId12;
                    if (resourceId12 == -1) {
                        c4542h.f22282t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 19:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22283u);
                    c4542h.f22283u = resourceId13;
                    if (resourceId13 == -1) {
                        c4542h.f22283u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22284v);
                    c4542h.f22284v = resourceId14;
                    if (resourceId14 == -1) {
                        c4542h.f22284v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    c4542h.f22285w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22285w);
                    break;
                case 22:
                    c4542h.f22286x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22286x);
                    break;
                case 23:
                    c4542h.f22287y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22287y);
                    break;
                case 24:
                    c4542h.f22288z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22288z);
                    break;
                case 25:
                    c4542h.f22221A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22221A);
                    break;
                case 26:
                    c4542h.f22222B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22222B);
                    break;
                case 27:
                    c4542h.f22243W = typedArrayObtainStyledAttributes.getBoolean(index, c4542h.f22243W);
                    break;
                case 28:
                    c4542h.f22244X = typedArrayObtainStyledAttributes.getBoolean(index, c4542h.f22244X);
                    break;
                case 29:
                    c4542h.f22225E = typedArrayObtainStyledAttributes.getFloat(index, c4542h.f22225E);
                    break;
                case 30:
                    c4542h.f22226F = typedArrayObtainStyledAttributes.getFloat(index, c4542h.f22226F);
                    break;
                case 31:
                    int i13 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c4542h.f22232L = i13;
                    if (i13 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i14 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    c4542h.f22233M = i14;
                    if (i14 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        c4542h.f22234N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22234N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c4542h.f22234N) == -2) {
                            c4542h.f22234N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        c4542h.f22236P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22236P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c4542h.f22236P) == -2) {
                            c4542h.f22236P = -2;
                        }
                    }
                    break;
                case 35:
                    c4542h.f22238R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c4542h.f22238R));
                    c4542h.f22232L = 2;
                    break;
                case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    try {
                        c4542h.f22235O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22235O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c4542h.f22235O) == -2) {
                            c4542h.f22235O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        c4542h.f22237Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22237Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, c4542h.f22237Q) == -2) {
                            c4542h.f22237Q = -2;
                        }
                    }
                    break;
                case 38:
                    c4542h.f22239S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, c4542h.f22239S));
                    c4542h.f22233M = 2;
                    break;
                default:
                    switch (i12) {
                        case 44:
                            C4552r.m11989i(c4542h, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            c4542h.f22228H = typedArrayObtainStyledAttributes.getFloat(index, c4542h.f22228H);
                            break;
                        case 46:
                            c4542h.f22229I = typedArrayObtainStyledAttributes.getFloat(index, c4542h.f22229I);
                            break;
                        case 47:
                            c4542h.f22230J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            c4542h.f22231K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            c4542h.f22240T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c4542h.f22240T);
                            break;
                        case MOCRLang.CYRILLIC /* 50 */:
                            c4542h.f22241U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c4542h.f22241U);
                            break;
                        case 51:
                            c4542h.f22245Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22273n);
                            c4542h.f22273n = resourceId15;
                            if (resourceId15 == -1) {
                                c4542h.f22273n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case MOCRLang.RUSSIAN /* 53 */:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, c4542h.f22275o);
                            c4542h.f22275o = resourceId16;
                            if (resourceId16 == -1) {
                                c4542h.f22275o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case MOCRLang.SERBIAN /* 54 */:
                            c4542h.f22224D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22224D);
                            break;
                        case MOCRLang.UKRAINIAN /* 55 */:
                            c4542h.f22223C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4542h.f22223C);
                            break;
                        default:
                            switch (i12) {
                                case 64:
                                    C4552r.m11988h(c4542h, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    C4552r.m11988h(c4542h, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                                    c4542h.f22246Z = typedArrayObtainStyledAttributes.getInt(index, c4542h.f22246Z);
                                    break;
                                case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                                    c4542h.f22253d = typedArrayObtainStyledAttributes.getBoolean(index, c4542h.f22253d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        c4542h.m11970a();
        return c4542h;
    }

    public int getMaxHeight() {
        return this.f1443s;
    }

    public int getMaxWidth() {
        return this.f1437f;
    }

    public int getMinHeight() {
        return this.f1436e;
    }

    public int getMinWidth() {
        return this.f1435d;
    }

    public int getOptimizationLevel() {
        return this.f1434c.f6195C0;
    }

    public String getSceneString() {
        int id2;
        StringBuilder sb2 = new StringBuilder();
        C1523i c1523i = this.f1434c;
        if (c1523i.f6170j == null) {
            int id3 = getId();
            if (id3 != -1) {
                c1523i.f6170j = getContext().getResources().getResourceEntryName(id3);
            } else {
                c1523i.f6170j = "parent";
            }
        }
        if (c1523i.f6167h0 == null) {
            c1523i.f6167h0 = c1523i.f6170j;
            Log.v("ConstraintLayout", " setDebugName " + c1523i.f6167h0);
        }
        for (C1522h c1522h : c1523i.f6204p0) {
            View view = c1522h.f6163f0;
            if (view != null) {
                if (c1522h.f6170j == null && (id2 = view.getId()) != -1) {
                    c1522h.f6170j = getContext().getResources().getResourceEntryName(id2);
                }
                if (c1522h.f6167h0 == null) {
                    c1522h.f6167h0 = c1522h.f6170j;
                    Log.v("ConstraintLayout", " setDebugName " + c1522h.f6167h0);
                }
            }
        }
        c1523i.mo3389l(sb2);
        return sb2.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            C4542h c4542h = (C4542h) childAt.getLayoutParams();
            C1522h c1522h = c4542h.f22278p0;
            if (childAt.getVisibility() != 8 || c4542h.f22254d0 || c4542h.f22256e0 || zIsInEditMode) {
                int iM3391p = c1522h.m3391p();
                int iM3392q = c1522h.m3392q();
                childAt.layout(iM3391p, iM3392q, c1522h.m3390o() + iM3391p, c1522h.m3386i() + iM3392q);
            }
        }
        ArrayList arrayList = this.f1433b;
        int size = arrayList.size();
        if (size > 0) {
            for (int i16 = 0; i16 < size; i16++) {
                ((AbstractC4539e) arrayList.get(i16)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:297:0x0577  */
    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        boolean z9;
        int i13;
        boolean z11;
        C1522h c1522h;
        C1522h c1522h2;
        C1522h c1522h3;
        C1522h c1522h4;
        C1522h c1522h5;
        C4542h c4542h;
        C1522h c1522h6;
        int i14;
        int i15;
        int i16;
        int i17;
        float fAbs;
        int i18;
        byte b9;
        SparseArray sparseArray;
        ArrayList arrayList;
        String str;
        int iM11968d;
        int i19;
        C1522h c1522h7;
        ConstraintLayout constraintLayout = this;
        if (constraintLayout.f1441k2 == i11) {
            int i21 = constraintLayout.f1442l2;
        }
        int i22 = 1;
        int i23 = 0;
        if (!constraintLayout.f1427H) {
            int childCount = constraintLayout.getChildCount();
            for (int i24 = 0; i24 < childCount; i24++) {
                if (constraintLayout.getChildAt(i24).isLayoutRequested()) {
                    constraintLayout.f1427H = true;
                    break;
                }
            }
        }
        constraintLayout.f1441k2 = i11;
        constraintLayout.f1442l2 = i12;
        boolean z12 = (constraintLayout.getContext().getApplicationInfo().flags & OCDHelperConstant.TEMP_TO_CHECK_OBJECT_CAPTURE) != 0 && 1 == constraintLayout.getLayoutDirection();
        C1523i c1523i = constraintLayout.f1434c;
        c1523i.f6209u0 = z12;
        if (constraintLayout.f1427H) {
            constraintLayout.f1427H = false;
            int childCount2 = constraintLayout.getChildCount();
            int i25 = 0;
            while (true) {
                if (i25 >= childCount2) {
                    z9 = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i25).isLayoutRequested()) {
                        z9 = true;
                        break;
                    }
                    i25++;
                }
            }
            if (z9) {
                boolean zIsInEditMode = constraintLayout.isInEditMode();
                int childCount3 = constraintLayout.getChildCount();
                for (int i26 = 0; i26 < childCount3; i26++) {
                    C1522h c1522hM787a = constraintLayout.m787a(constraintLayout.getChildAt(i26));
                    if (c1522hM787a != null) {
                        c1522hM787a.mo3369A();
                    }
                }
                SparseArray sparseArray2 = constraintLayout.f1432a;
                if (zIsInEditMode) {
                    int i27 = 0;
                    while (i27 < childCount3) {
                        View childAt = constraintLayout.getChildAt(i27);
                        try {
                            String resourceName = constraintLayout.getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                i19 = i22;
                                try {
                                    if (constraintLayout.f1438h2 == null) {
                                        constraintLayout.f1438h2 = new HashMap();
                                    }
                                    int iIndexOf = resourceName.indexOf("/");
                                    constraintLayout.f1438h2.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                                } catch (Resources.NotFoundException unused) {
                                }
                            } else {
                                i19 = i22;
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id2 = childAt.getId();
                            if (id2 != 0) {
                                View viewFindViewById = (View) sparseArray2.get(id2);
                                if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id2)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                    constraintLayout.onViewAdded(viewFindViewById);
                                }
                                c1522h7 = viewFindViewById == constraintLayout ? c1523i : viewFindViewById == null ? null : ((C4542h) viewFindViewById.getLayoutParams()).f22278p0;
                            }
                            c1522h7.f6167h0 = resourceName;
                        } catch (Resources.NotFoundException unused2) {
                            i19 = i22;
                        }
                        i27++;
                        i22 = i19;
                    }
                }
                int i28 = i22;
                if (constraintLayout.f1431V1 != -1) {
                    for (int i29 = 0; i29 < childCount3; i29++) {
                        constraintLayout.getChildAt(i29).getId();
                    }
                }
                C4552r c4552r = constraintLayout.f1429M;
                if (c4552r != null) {
                    c4552r.m11991a(constraintLayout);
                }
                c1523i.f6204p0.clear();
                ArrayList arrayList2 = constraintLayout.f1433b;
                int size = arrayList2.size();
                if (size > 0) {
                    int i31 = 0;
                    while (i31 < size) {
                        AbstractC4539e abstractC4539e = (AbstractC4539e) arrayList2.get(i31);
                        HashMap map = abstractC4539e.f22218s;
                        if (abstractC4539e.isInEditMode()) {
                            abstractC4539e.setIds(abstractC4539e.f22216e);
                        }
                        C1515a c1515a = abstractC4539e.f22215d;
                        if (c1515a == null) {
                            sparseArray = sparseArray2;
                            arrayList = arrayList2;
                        } else {
                            c1515a.f6092q0 = i23;
                            Arrays.fill(c1515a.f6091p0, (Object) null);
                            int i32 = i23;
                            while (i32 < abstractC4539e.f22213b) {
                                int i33 = abstractC4539e.f22212a[i32];
                                View view = (View) sparseArray2.get(i33);
                                if (view == null && (iM11968d = abstractC4539e.m11968d(constraintLayout, (str = (String) map.get(Integer.valueOf(i33))))) != 0) {
                                    abstractC4539e.f22212a[i32] = iM11968d;
                                    map.put(Integer.valueOf(iM11968d), str);
                                    view = (View) sparseArray2.get(iM11968d);
                                }
                                View view2 = view;
                                if (view2 != null) {
                                    C1515a c1515a2 = abstractC4539e.f22215d;
                                    C1522h c1522hM787a2 = constraintLayout.m787a(view2);
                                    c1515a2.getClass();
                                    if (c1522hM787a2 != c1515a2 && c1522hM787a2 != null) {
                                        int i34 = c1515a2.f6092q0 + 1;
                                        C1522h[] c1522hArr = c1515a2.f6091p0;
                                        if (i34 > c1522hArr.length) {
                                            c1515a2.f6091p0 = (C1522h[]) Arrays.copyOf(c1522hArr, c1522hArr.length * 2);
                                        }
                                        C1522h[] c1522hArr2 = c1515a2.f6091p0;
                                        int i35 = c1515a2.f6092q0;
                                        c1522hArr2[i35] = c1522hM787a2;
                                        c1515a2.f6092q0 = i35 + 1;
                                    }
                                }
                                i32++;
                                sparseArray2 = sparseArray2;
                                arrayList2 = arrayList2;
                            }
                            sparseArray = sparseArray2;
                            arrayList = arrayList2;
                            abstractC4539e.f22215d.getClass();
                        }
                        i31++;
                        sparseArray2 = sparseArray;
                        arrayList2 = arrayList;
                        i23 = 0;
                    }
                }
                int i36 = 2;
                for (int i37 = 0; i37 < childCount3; i37++) {
                    constraintLayout.getChildAt(i37);
                }
                SparseArray sparseArray3 = constraintLayout.f1439i2;
                sparseArray3.clear();
                sparseArray3.put(0, c1523i);
                sparseArray3.put(constraintLayout.getId(), c1523i);
                for (int i38 = 0; i38 < childCount3; i38++) {
                    View childAt2 = constraintLayout.getChildAt(i38);
                    sparseArray3.put(childAt2.getId(), constraintLayout.m787a(childAt2));
                }
                int i39 = 0;
                while (i39 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i39);
                    C1522h c1522hM787a3 = constraintLayout.m787a(childAt3);
                    if (c1522hM787a3 == null) {
                        i13 = i39;
                        z11 = z9;
                        i15 = i36;
                    } else {
                        C4542h c4542h2 = (C4542h) childAt3.getLayoutParams();
                        c1523i.f6204p0.add(c1522hM787a3);
                        C1522h c1522h8 = c1522hM787a3.f6145T;
                        if (c1522h8 != null) {
                            ((C1523i) c1522h8).f6204p0.remove(c1522hM787a3);
                            c1522hM787a3.mo3369A();
                        }
                        c1522hM787a3.f6145T = c1523i;
                        c4542h2.m11970a();
                        c1522hM787a3.f6165g0 = childAt3.getVisibility();
                        c1522hM787a3.f6163f0 = childAt3;
                        if (childAt3 instanceof AbstractC4539e) {
                            boolean z13 = c1523i.f6209u0;
                            C4535a c4535a = (C4535a) ((AbstractC4539e) childAt3);
                            int i41 = c4535a.f22201H;
                            c4535a.f22202L = i41;
                            if (z13) {
                                if (i41 == 5) {
                                    c4535a.f22202L = i28;
                                } else if (i41 == 6) {
                                    c4535a.f22202L = 0;
                                }
                            } else if (i41 == 5) {
                                c4535a.f22202L = 0;
                            } else if (i41 == 6) {
                                c4535a.f22202L = 1;
                            }
                            if (c1522hM787a3 instanceof C1515a) {
                                ((C1515a) c1522hM787a3).f6093r0 = c4535a.f22202L;
                            }
                        }
                        if (c4542h2.f22254d0) {
                            C1525k c1525k = (C1525k) c1522hM787a3;
                            int i42 = c4542h2.f22272m0;
                            int i43 = c4542h2.f22274n0;
                            float f11 = c4542h2.f22276o0;
                            if (f11 == -1.0f) {
                                b9 = -1;
                                if (i42 != -1) {
                                    if (i42 > -1) {
                                        c1525k.f6216p0 = -1.0f;
                                        c1525k.f6217q0 = i42;
                                        c1525k.f6218r0 = -1;
                                    }
                                } else if (i43 != -1 && i43 > -1) {
                                    c1525k.f6216p0 = -1.0f;
                                    c1525k.f6217q0 = -1;
                                    c1525k.f6218r0 = i43;
                                    i13 = i39;
                                    z11 = z9;
                                    i15 = i36;
                                    i28 = 1;
                                }
                                i13 = i39;
                                z11 = z9;
                                i28 = 1;
                                i15 = i36;
                            } else if (f11 > -1.0f) {
                                c1525k.f6216p0 = f11;
                                b9 = -1;
                                c1525k.f6217q0 = -1;
                                c1525k.f6218r0 = -1;
                                i13 = i39;
                                z11 = z9;
                                i28 = 1;
                                i15 = i36;
                            } else {
                                i13 = i39;
                                z11 = z9;
                                i15 = i36;
                                i28 = 1;
                            }
                        } else {
                            int i44 = c4542h2.f22258f0;
                            int i45 = c4542h2.f22260g0;
                            int i46 = c4542h2.f22262h0;
                            int i47 = c4542h2.f22264i0;
                            int i48 = c4542h2.f22266j0;
                            int i49 = c4542h2.f22268k0;
                            i13 = i39;
                            float f12 = c4542h2.f22270l0;
                            int i51 = c4542h2.f22277p;
                            z11 = z9;
                            if (i51 != -1) {
                                C1522h c1522h9 = (C1522h) sparseArray3.get(i51);
                                if (c1522h9 != null) {
                                    float f13 = c4542h2.f22280r;
                                    int i52 = c4542h2.f22279q;
                                    EnumC1518d enumC1518d = EnumC1518d.CENTER;
                                    c1522hM787a3.m3395t(enumC1518d, c1522h9, enumC1518d, i52, 0);
                                    c1522hM787a3.f6129D = f13;
                                }
                                constraintLayout = this;
                                c1522h6 = c1522hM787a3;
                                c4542h = c4542h2;
                            } else {
                                if (i44 != -1) {
                                    C1522h c1522h10 = (C1522h) sparseArray3.get(i44);
                                    if (c1522h10 != null) {
                                        EnumC1518d enumC1518d2 = EnumC1518d.LEFT;
                                        c1522h = c1522hM787a3;
                                        c1522h.m3395t(enumC1518d2, c1522h10, enumC1518d2, ((ViewGroup.MarginLayoutParams) c4542h2).leftMargin, i48);
                                    } else {
                                        c1522h = c1522hM787a3;
                                    }
                                } else {
                                    c1522h = c1522hM787a3;
                                    if (i45 != -1 && (c1522h2 = (C1522h) sparseArray3.get(i45)) != null) {
                                        c1522h.m3395t(EnumC1518d.LEFT, c1522h2, EnumC1518d.RIGHT, ((ViewGroup.MarginLayoutParams) c4542h2).leftMargin, i48);
                                    }
                                }
                                if (i46 != -1) {
                                    C1522h c1522h11 = (C1522h) sparseArray3.get(i46);
                                    if (c1522h11 != null) {
                                        c1522h.m3395t(EnumC1518d.RIGHT, c1522h11, EnumC1518d.LEFT, ((ViewGroup.MarginLayoutParams) c4542h2).rightMargin, i49);
                                    }
                                } else if (i47 != -1 && (c1522h3 = (C1522h) sparseArray3.get(i47)) != null) {
                                    EnumC1518d enumC1518d3 = EnumC1518d.RIGHT;
                                    c1522h.m3395t(enumC1518d3, c1522h3, enumC1518d3, ((ViewGroup.MarginLayoutParams) c4542h2).rightMargin, i49);
                                }
                                int i53 = c4542h2.f22263i;
                                if (i53 != -1) {
                                    C1522h c1522h12 = (C1522h) sparseArray3.get(i53);
                                    if (c1522h12 != null) {
                                        EnumC1518d enumC1518d4 = EnumC1518d.TOP;
                                        c1522h.m3395t(enumC1518d4, c1522h12, enumC1518d4, ((ViewGroup.MarginLayoutParams) c4542h2).topMargin, c4542h2.f22286x);
                                    }
                                } else {
                                    int i54 = c4542h2.f22265j;
                                    if (i54 != -1 && (c1522h4 = (C1522h) sparseArray3.get(i54)) != null) {
                                        c1522h.m3395t(EnumC1518d.TOP, c1522h4, EnumC1518d.BOTTOM, ((ViewGroup.MarginLayoutParams) c4542h2).topMargin, c4542h2.f22286x);
                                    }
                                }
                                int i55 = c4542h2.f22267k;
                                if (i55 != -1) {
                                    C1522h c1522h13 = (C1522h) sparseArray3.get(i55);
                                    if (c1522h13 != null) {
                                        c1522h.m3395t(EnumC1518d.BOTTOM, c1522h13, EnumC1518d.TOP, ((ViewGroup.MarginLayoutParams) c4542h2).bottomMargin, c4542h2.f22288z);
                                    }
                                } else {
                                    int i56 = c4542h2.f22269l;
                                    if (i56 != -1 && (c1522h5 = (C1522h) sparseArray3.get(i56)) != null) {
                                        EnumC1518d enumC1518d5 = EnumC1518d.BOTTOM;
                                        c1522h.m3395t(enumC1518d5, c1522h5, enumC1518d5, ((ViewGroup.MarginLayoutParams) c4542h2).bottomMargin, c4542h2.f22288z);
                                    }
                                }
                                c4542h = c4542h2;
                                int i57 = c4542h.f22271m;
                                if (i57 != -1) {
                                    constraintLayout = this;
                                    c1522h6 = c1522h;
                                    constraintLayout.m791e(c1522h6, c4542h, sparseArray3, i57, EnumC1518d.BASELINE);
                                } else {
                                    int i58 = c4542h.f22273n;
                                    if (i58 != -1) {
                                        constraintLayout = this;
                                        c1522h6 = c1522h;
                                        constraintLayout.m791e(c1522h6, c4542h, sparseArray3, i58, EnumC1518d.TOP);
                                    } else {
                                        int i59 = c4542h.f22275o;
                                        if (i59 != -1) {
                                            constraintLayout = this;
                                            c1522h6 = c1522h;
                                            constraintLayout.m791e(c1522h6, c4542h, sparseArray3, i59, EnumC1518d.BOTTOM);
                                        } else {
                                            constraintLayout = this;
                                            c1522h6 = c1522h;
                                        }
                                    }
                                }
                                if (f12 >= 0.0f) {
                                    c1522h6.f6159d0 = f12;
                                }
                                float f14 = c4542h.f22226F;
                                if (f14 >= 0.0f) {
                                    c1522h6.f6161e0 = f14;
                                }
                            }
                            if (zIsInEditMode && ((i18 = c4542h.f22240T) != -1 || c4542h.f22241U != -1)) {
                                int i60 = c4542h.f22241U;
                                c1522h6.f6150Y = i18;
                                c1522h6.f6151Z = i60;
                            }
                            if (c4542h.f22248a0) {
                                c1522h6.m3375I(EnumC1521g.FIXED);
                                c1522h6.m3377K(((ViewGroup.MarginLayoutParams) c4542h).width);
                                if (((ViewGroup.MarginLayoutParams) c4542h).width == -2) {
                                    c1522h6.m3375I(EnumC1521g.WRAP_CONTENT);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) c4542h).width == -1) {
                                if (c4542h.f22243W) {
                                    c1522h6.m3375I(EnumC1521g.MATCH_CONSTRAINT);
                                } else {
                                    c1522h6.m3375I(EnumC1521g.MATCH_PARENT);
                                }
                                c1522h6.mo3384g(EnumC1518d.LEFT).f6121g = ((ViewGroup.MarginLayoutParams) c4542h).leftMargin;
                                c1522h6.mo3384g(EnumC1518d.RIGHT).f6121g = ((ViewGroup.MarginLayoutParams) c4542h).rightMargin;
                            } else {
                                c1522h6.m3375I(EnumC1521g.MATCH_CONSTRAINT);
                                c1522h6.m3377K(0);
                            }
                            if (c4542h.f22250b0) {
                                i14 = -1;
                                c1522h6.m3376J(EnumC1521g.FIXED);
                                c1522h6.m3374H(((ViewGroup.MarginLayoutParams) c4542h).height);
                                if (((ViewGroup.MarginLayoutParams) c4542h).height == -2) {
                                    c1522h6.m3376J(EnumC1521g.WRAP_CONTENT);
                                }
                            } else {
                                i14 = -1;
                                if (((ViewGroup.MarginLayoutParams) c4542h).height == -1) {
                                    if (c4542h.f22244X) {
                                        c1522h6.m3376J(EnumC1521g.MATCH_CONSTRAINT);
                                    } else {
                                        c1522h6.m3376J(EnumC1521g.MATCH_PARENT);
                                    }
                                    c1522h6.mo3384g(EnumC1518d.TOP).f6121g = ((ViewGroup.MarginLayoutParams) c4542h).topMargin;
                                    c1522h6.mo3384g(EnumC1518d.BOTTOM).f6121g = ((ViewGroup.MarginLayoutParams) c4542h).bottomMargin;
                                } else {
                                    c1522h6.m3376J(EnumC1521g.MATCH_CONSTRAINT);
                                    c1522h6.m3374H(0);
                                }
                            }
                            String str2 = c4542h.f22227G;
                            if (str2 == null || str2.length() == 0) {
                                c1522h6.f6148W = 0.0f;
                            } else {
                                int length = str2.length();
                                int iIndexOf3 = str2.indexOf(44);
                                if (iIndexOf3 <= 0 || iIndexOf3 >= length - 1) {
                                    i16 = i14;
                                    i17 = 0;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf3);
                                    i16 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i14;
                                    i17 = iIndexOf3 + 1;
                                }
                                int iIndexOf4 = str2.indexOf(58);
                                if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                    String strSubstring2 = str2.substring(i17);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str2.substring(i17, iIndexOf4);
                                    String strSubstring4 = str2.substring(iIndexOf4 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f15 = Float.parseFloat(strSubstring3);
                                            float f16 = Float.parseFloat(strSubstring4);
                                            if (f15 <= 0.0f || f16 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i16 == 1 ? Math.abs(f16 / f15) : Math.abs(f15 / f16);
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                }
                                if (fAbs > 0.0f) {
                                    c1522h6.f6148W = fAbs;
                                    c1522h6.f6149X = i16;
                                }
                            }
                            float f17 = c4542h.f22228H;
                            float[] fArr = c1522h6.f6173k0;
                            fArr[0] = f17;
                            i28 = 1;
                            fArr[1] = c4542h.f22229I;
                            c1522h6.f6169i0 = c4542h.f22230J;
                            c1522h6.f6171j0 = c4542h.f22231K;
                            int i61 = c4542h.f22246Z;
                            if (i61 >= 0 && i61 <= 3) {
                                c1522h6.f6183q = i61;
                            }
                            int i62 = c4542h.f22232L;
                            int i63 = c4542h.f22234N;
                            int i64 = c4542h.f22236P;
                            float f18 = c4542h.f22238R;
                            c1522h6.f6184r = i62;
                            c1522h6.f6187u = i63;
                            if (i64 == Integer.MAX_VALUE) {
                                i64 = 0;
                            }
                            c1522h6.f6188v = i64;
                            c1522h6.f6189w = f18;
                            if (f18 > 0.0f && f18 < 1.0f && i62 == 0) {
                                c1522h6.f6184r = i36;
                            }
                            int i65 = c4542h.f22233M;
                            int i66 = c4542h.f22235O;
                            int i67 = c4542h.f22237Q;
                            float f19 = c4542h.f22239S;
                            c1522h6.f6185s = i65;
                            c1522h6.f6190x = i66;
                            if (i67 == Integer.MAX_VALUE) {
                                i67 = 0;
                            }
                            c1522h6.f6191y = i67;
                            c1522h6.f6192z = f19;
                            if (f19 <= 0.0f || f19 >= 1.0f || i65 != 0) {
                                i15 = 2;
                            } else {
                                i15 = 2;
                                c1522h6.f6185s = 2;
                            }
                        }
                    }
                    i39 = i13 + 1;
                    i36 = i15;
                    z9 = z11;
                }
            }
            if (z9) {
                c1523i.f6205q0.m207N(c1523i);
            }
        }
        constraintLayout.m790d(c1523i, constraintLayout.f1428L, i11, i12);
        int iM3390o = c1523i.m3390o();
        int iM3386i = c1523i.m3386i();
        boolean z14 = c1523i.f6196D0;
        boolean z15 = c1523i.f6197E0;
        C4543i c4543i = constraintLayout.f1440j2;
        int i68 = c4543i.f22292d;
        int iResolveSizeAndState = View.resolveSizeAndState(iM3390o + c4543i.f22291c, i11, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iM3386i + i68, i12, 0);
        int i69 = iResolveSizeAndState & CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
        int i70 = iResolveSizeAndState2 & CustomCodeBase.CUSTOM_CODE_VALUE_MASK;
        int iMin = Math.min(constraintLayout.f1437f, i69);
        int iMin2 = Math.min(constraintLayout.f1443s, i70);
        if (z14) {
            iMin |= SpenWritingView.CAPTURE_BACKGROUND;
        }
        if (z15) {
            iMin2 |= SpenWritingView.CAPTURE_BACKGROUND;
        }
        constraintLayout.setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        C1522h c1522hM787a = m787a(view);
        if ((view instanceof Guideline) && !(c1522hM787a instanceof C1525k)) {
            C4542h c4542h = (C4542h) view.getLayoutParams();
            C1525k c1525k = new C1525k();
            c4542h.f22278p0 = c1525k;
            c4542h.f22254d0 = true;
            c1525k.m3407O(c4542h.f22242V);
        }
        if (view instanceof AbstractC4539e) {
            AbstractC4539e abstractC4539e = (AbstractC4539e) view;
            abstractC4539e.m11969e();
            ((C4542h) view.getLayoutParams()).f22256e0 = true;
            ArrayList arrayList = this.f1433b;
            if (!arrayList.contains(abstractC4539e)) {
                arrayList.add(abstractC4539e);
            }
        }
        this.f1432a.put(view.getId(), view);
        this.f1427H = true;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f1432a.remove(view.getId());
        C1522h c1522hM787a = m787a(view);
        this.f1434c.f6204p0.remove(c1522hM787a);
        c1522hM787a.mo3369A();
        this.f1433b.remove(view);
        this.f1427H = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f1427H = true;
        super.requestLayout();
    }

    public void setConstraintSet(C4552r set) {
        this.f1429M = set;
    }

    @Override // android.view.View
    public void setId(int id2) {
        int id3 = getId();
        SparseArray sparseArray = this.f1432a;
        sparseArray.remove(id3);
        super.setId(id2);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int value) {
        if (value == this.f1443s) {
            return;
        }
        this.f1443s = value;
        requestLayout();
    }

    public void setMaxWidth(int value) {
        if (value == this.f1437f) {
            return;
        }
        this.f1437f = value;
        requestLayout();
    }

    public void setMinHeight(int value) {
        if (value == this.f1436e) {
            return;
        }
        this.f1436e = value;
        requestLayout();
    }

    public void setMinWidth(int value) {
        if (value == this.f1435d) {
            return;
        }
        this.f1435d = value;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC4553s constraintsChangedListener) {
        C0080h c0080h = this.f1430Q;
        if (c0080h != null) {
            c0080h.getClass();
        }
    }

    public void setOptimizationLevel(int level) {
        this.f1428L = level;
        C1523i c1523i = this.f1434c;
        c1523i.f6195C0 = level;
        C0077e.f181p = c1523i.m3405S(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1432a = new SparseArray();
        this.f1433b = new ArrayList(4);
        this.f1434c = new C1523i();
        this.f1435d = 0;
        this.f1436e = 0;
        this.f1437f = EnumC1814f0.EDITION_MAX_VALUE;
        this.f1443s = EnumC1814f0.EDITION_MAX_VALUE;
        this.f1427H = true;
        this.f1428L = 257;
        this.f1429M = null;
        this.f1430Q = null;
        this.f1431V1 = -1;
        this.f1438h2 = new HashMap();
        this.f1439i2 = new SparseArray();
        this.f1440j2 = new C4543i(this, this);
        this.f1441k2 = 0;
        this.f1442l2 = 0;
        m788b(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f1432a = new SparseArray();
        this.f1433b = new ArrayList(4);
        this.f1434c = new C1523i();
        this.f1435d = 0;
        this.f1436e = 0;
        this.f1437f = EnumC1814f0.EDITION_MAX_VALUE;
        this.f1443s = EnumC1814f0.EDITION_MAX_VALUE;
        this.f1427H = true;
        this.f1428L = 257;
        this.f1429M = null;
        this.f1430Q = null;
        this.f1431V1 = -1;
        this.f1438h2 = new HashMap();
        this.f1439i2 = new SparseArray();
        this.f1440j2 = new C4543i(this, this);
        this.f1441k2 = 0;
        this.f1442l2 = 0;
        m788b(attributeSet, i11, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f1432a = new SparseArray();
        this.f1433b = new ArrayList(4);
        this.f1434c = new C1523i();
        this.f1435d = 0;
        this.f1436e = 0;
        this.f1437f = EnumC1814f0.EDITION_MAX_VALUE;
        this.f1443s = EnumC1814f0.EDITION_MAX_VALUE;
        this.f1427H = true;
        this.f1428L = 257;
        this.f1429M = null;
        this.f1430Q = null;
        this.f1431V1 = -1;
        this.f1438h2 = new HashMap();
        this.f1439i2 = new SparseArray();
        this.f1440j2 = new C4543i(this, this);
        this.f1441k2 = 0;
        this.f1442l2 = 0;
        m788b(attributeSet, i11, i12);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        C4542h c4542h = new C4542h(layoutParams);
        c4542h.f22247a = -1;
        c4542h.f22249b = -1;
        c4542h.f22251c = -1.0f;
        c4542h.f22253d = true;
        c4542h.f22255e = -1;
        c4542h.f22257f = -1;
        c4542h.f22259g = -1;
        c4542h.f22261h = -1;
        c4542h.f22263i = -1;
        c4542h.f22265j = -1;
        c4542h.f22267k = -1;
        c4542h.f22269l = -1;
        c4542h.f22271m = -1;
        c4542h.f22273n = -1;
        c4542h.f22275o = -1;
        c4542h.f22277p = -1;
        c4542h.f22279q = 0;
        c4542h.f22280r = 0.0f;
        c4542h.f22281s = -1;
        c4542h.f22282t = -1;
        c4542h.f22283u = -1;
        c4542h.f22284v = -1;
        c4542h.f22285w = Integer.MIN_VALUE;
        c4542h.f22286x = Integer.MIN_VALUE;
        c4542h.f22287y = Integer.MIN_VALUE;
        c4542h.f22288z = Integer.MIN_VALUE;
        c4542h.f22221A = Integer.MIN_VALUE;
        c4542h.f22222B = Integer.MIN_VALUE;
        c4542h.f22223C = Integer.MIN_VALUE;
        c4542h.f22224D = 0;
        c4542h.f22225E = 0.5f;
        c4542h.f22226F = 0.5f;
        c4542h.f22227G = null;
        c4542h.f22228H = -1.0f;
        c4542h.f22229I = -1.0f;
        c4542h.f22230J = 0;
        c4542h.f22231K = 0;
        c4542h.f22232L = 0;
        c4542h.f22233M = 0;
        c4542h.f22234N = 0;
        c4542h.f22235O = 0;
        c4542h.f22236P = 0;
        c4542h.f22237Q = 0;
        c4542h.f22238R = 1.0f;
        c4542h.f22239S = 1.0f;
        c4542h.f22240T = -1;
        c4542h.f22241U = -1;
        c4542h.f22242V = -1;
        c4542h.f22243W = false;
        c4542h.f22244X = false;
        c4542h.f22245Y = null;
        c4542h.f22246Z = 0;
        c4542h.f22248a0 = true;
        c4542h.f22250b0 = true;
        c4542h.f22252c0 = false;
        c4542h.f22254d0 = false;
        c4542h.f22256e0 = false;
        c4542h.f22258f0 = -1;
        c4542h.f22260g0 = -1;
        c4542h.f22262h0 = -1;
        c4542h.f22264i0 = -1;
        c4542h.f22266j0 = Integer.MIN_VALUE;
        c4542h.f22268k0 = Integer.MIN_VALUE;
        c4542h.f22270l0 = 0.5f;
        c4542h.f22278p0 = new C1522h();
        return c4542h;
    }
}
