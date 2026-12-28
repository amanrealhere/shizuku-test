package p087d8;

import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.collection.LongSparseArray;
import aq.C0726b0;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p009a8.C0168c;
import p009a8.C0169d;
import p009a8.C0170e;
import p009a8.C0175j;
import p010a9.C0179d;
import p031b8.C1078a;
import p031b8.C1079b;
import p048c8.C1595s;
import p143f9.C4679l;
import p188h8.AbstractC5364g;
import p191hb.C5390v;
import p474u9.AbstractC10177l0;
import p498v7.C10703i;
import p498v7.C10718w;
import p498v7.InterfaceC10721z;
import p543x7.C11631d;
import p576y7.AbstractC12280e;
import p576y7.C12281f;
import p576y7.C12284i;
import p576y7.C12291p;
import p576y7.C12293r;

/* JADX INFO: renamed from: d8.p */
/* JADX INFO: loaded from: classes.dex */
public final class C3970p extends AbstractC3957c {

    /* JADX INFO: renamed from: C */
    public final StringBuilder f20658C;

    /* JADX INFO: renamed from: D */
    public final RectF f20659D;

    /* JADX INFO: renamed from: E */
    public final Matrix f20660E;

    /* JADX INFO: renamed from: F */
    public final C3967m f20661F;

    /* JADX INFO: renamed from: G */
    public final C3967m f20662G;

    /* JADX INFO: renamed from: H */
    public final HashMap f20663H;

    /* JADX INFO: renamed from: I */
    public final LongSparseArray f20664I;

    /* JADX INFO: renamed from: J */
    public final ArrayList f20665J;

    /* JADX INFO: renamed from: K */
    public final C12281f f20666K;

    /* JADX INFO: renamed from: L */
    public final C10718w f20667L;

    /* JADX INFO: renamed from: M */
    public final C10703i f20668M;

    /* JADX INFO: renamed from: N */
    public final C12281f f20669N;

    /* JADX INFO: renamed from: O */
    public C12293r f20670O;

    /* JADX INFO: renamed from: P */
    public final C12281f f20671P;

    /* JADX INFO: renamed from: Q */
    public C12293r f20672Q;

    /* JADX INFO: renamed from: R */
    public final C12284i f20673R;

    /* JADX INFO: renamed from: S */
    public C12293r f20674S;

    /* JADX INFO: renamed from: T */
    public final C12284i f20675T;

    /* JADX INFO: renamed from: U */
    public C12293r f20676U;

    /* JADX INFO: renamed from: V */
    public C12293r f20677V;

    /* JADX INFO: renamed from: W */
    public C12293r f20678W;

    public C3970p(C10718w c10718w, C3963i c3963i) {
        C1079b c1079b;
        C1079b c1079b2;
        C1078a c1078a;
        C1078a c1078a2;
        super(c10718w, c3963i);
        this.f20658C = new StringBuilder(2);
        this.f20659D = new RectF();
        this.f20660E = new Matrix();
        C3967m c3967m = new C3967m(1, 0);
        c3967m.setStyle(Paint.Style.FILL);
        this.f20661F = c3967m;
        C3967m c3967m2 = new C3967m(1, 1);
        c3967m2.setStyle(Paint.Style.STROKE);
        this.f20662G = c3967m2;
        this.f20663H = new HashMap();
        this.f20664I = new LongSparseArray();
        this.f20665J = new ArrayList();
        this.f20667L = c10718w;
        this.f20668M = c3963i.f20621b;
        C12281f c12281f = new C12281f(2, (List) c3963i.f20636q.f4851b);
        this.f20666K = c12281f;
        c12281f.m21809a(this);
        m11385d(c12281f);
        C0726b0 c0726b0 = c3963i.f20637r;
        if (c0726b0 != null && (c1078a2 = (C1078a) c0726b0.f3519b) != null) {
            AbstractC12280e abstractC12280eMo2684u0 = c1078a2.mo2684u0();
            this.f20669N = (C12281f) abstractC12280eMo2684u0;
            abstractC12280eMo2684u0.m21809a(this);
            m11385d(abstractC12280eMo2684u0);
        }
        if (c0726b0 != null && (c1078a = (C1078a) c0726b0.f3520c) != null) {
            AbstractC12280e abstractC12280eMo2684u1 = c1078a.mo2684u0();
            this.f20671P = (C12281f) abstractC12280eMo2684u1;
            abstractC12280eMo2684u1.m21809a(this);
            m11385d(abstractC12280eMo2684u1);
        }
        if (c0726b0 != null && (c1079b2 = (C1079b) c0726b0.f3521d) != null) {
            AbstractC12280e abstractC12280eMo2684u2 = c1079b2.mo2684u0();
            this.f20673R = (C12284i) abstractC12280eMo2684u2;
            abstractC12280eMo2684u2.m21809a(this);
            m11385d(abstractC12280eMo2684u2);
        }
        if (c0726b0 == null || (c1079b = (C1079b) c0726b0.f3522e) == null) {
            return;
        }
        AbstractC12280e abstractC12280eMo2684u3 = c1079b.mo2684u0();
        this.f20675T = (C12284i) abstractC12280eMo2684u3;
        abstractC12280eMo2684u3.m21809a(this);
        m11385d(abstractC12280eMo2684u3);
    }

    /* JADX INFO: renamed from: s */
    public static void m11399s(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    /* JADX INFO: renamed from: t */
    public static void m11400t(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    @Override // p087d8.AbstractC3957c, p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public final void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        super.mo11384c(rectF, matrix, z9);
        C10703i c10703i = this.f20668M;
        rectF.set(0.0f, 0.0f, c10703i.f42707k.width(), c10703i.f42707k.height());
    }

    @Override // p087d8.AbstractC3957c, p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public final void mo406h(C4679l c4679l, Object obj) {
        super.mo406h(c4679l, obj);
        PointF pointF = InterfaceC10721z.f42806a;
        if (obj == 1) {
            C12293r c12293r = this.f20670O;
            if (c12293r != null) {
                m11393o(c12293r);
            }
            C12293r c12293r2 = new C12293r(c4679l, null);
            this.f20670O = c12293r2;
            c12293r2.m21809a(this);
            m11385d(this.f20670O);
            return;
        }
        if (obj == 2) {
            C12293r c12293r3 = this.f20672Q;
            if (c12293r3 != null) {
                m11393o(c12293r3);
            }
            C12293r c12293r4 = new C12293r(c4679l, null);
            this.f20672Q = c12293r4;
            c12293r4.m21809a(this);
            m11385d(this.f20672Q);
            return;
        }
        if (obj == InterfaceC10721z.f42819n) {
            C12293r c12293r5 = this.f20674S;
            if (c12293r5 != null) {
                m11393o(c12293r5);
            }
            C12293r c12293r6 = new C12293r(c4679l, null);
            this.f20674S = c12293r6;
            c12293r6.m21809a(this);
            m11385d(this.f20674S);
            return;
        }
        if (obj == InterfaceC10721z.f42820o) {
            C12293r c12293r7 = this.f20676U;
            if (c12293r7 != null) {
                m11393o(c12293r7);
            }
            C12293r c12293r8 = new C12293r(c4679l, null);
            this.f20676U = c12293r8;
            c12293r8.m21809a(this);
            m11385d(this.f20676U);
            return;
        }
        if (obj == InterfaceC10721z.f42795A) {
            C12293r c12293r9 = this.f20677V;
            if (c12293r9 != null) {
                m11393o(c12293r9);
            }
            C12293r c12293r10 = new C12293r(c4679l, null);
            this.f20677V = c12293r10;
            c12293r10.m21809a(this);
            m11385d(this.f20677V);
            return;
        }
        if (obj != InterfaceC10721z.f42802H) {
            if (obj == InterfaceC10721z.f42804J) {
                C12281f c12281f = this.f20666K;
                c12281f.getClass();
                c12281f.m21819k(new C12291p(new C5390v(), c4679l, new C0168c()));
                return;
            }
            return;
        }
        C12293r c12293r11 = this.f20678W;
        if (c12293r11 != null) {
            m11393o(c12293r11);
        }
        C12293r c12293r12 = new C12293r(c4679l, null);
        this.f20678W = c12293r12;
        c12293r12.m21809a(this);
        m11385d(this.f20678W);
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0357  */
    /* JADX WARN: Code duplicated, block: B:147:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:149:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:150:0x03df  */
    /* JADX WARN: Code duplicated, block: B:154:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:156:0x0404  */
    /* JADX WARN: Code duplicated, block: B:159:0x040d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0423  */
    /* JADX WARN: Code duplicated, block: B:178:0x0471  */
    /* JADX WARN: Code duplicated, block: B:179:0x047a  */
    /* JADX WARN: Code duplicated, block: B:181:0x0485 A[LOOP:9: B:180:0x0483->B:181:0x0485, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:186:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:203:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0466 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0142  */
    /* JADX WARN: Code duplicated, block: B:49:0x014c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0152  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:57:0x017f  */
    /* JADX WARN: Code duplicated, block: B:60:0x018a  */
    /* JADX WARN: Code duplicated, block: B:62:0x019e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d5 A[LOOP:4: B:67:0x01d3->B:68:0x01d5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x0229  */
    /* JADX WARN: Code duplicated, block: B:76:0x0230  */
    /* JADX WARN: Code duplicated, block: B:81:0x025d  */
    @Override // p087d8.AbstractC3957c
    /* JADX INFO: renamed from: j */
    public final void mo11388j(Canvas canvas, Matrix matrix, int i11) {
        String str;
        Typeface typefaceCreateFromAsset;
        int i12;
        float fFloatValue;
        float fM12856c;
        List listAsList;
        int size;
        int i13;
        int i14;
        PointF pointF;
        float f11;
        float f12;
        List listM11403w;
        int i15;
        C3969o c3969o;
        String str2;
        int length;
        int iCodePointAt;
        int iCharCount;
        C0169d c0169d;
        long j11;
        LongSparseArray longSparseArray;
        StringBuilder sb2;
        int iCharCount2;
        String string;
        int iCodePointAt2;
        Canvas canvas2;
        float fFloatValue2;
        float f13;
        int i16;
        int i17;
        PointF pointF2;
        float f14;
        float f15;
        List listM11403w2;
        int i18;
        C3969o c3969o2;
        String str3;
        int i19;
        C0170e c0170e;
        HashMap map;
        ArrayList arrayList;
        int size2;
        ArrayList arrayList2;
        int i21;
        List list;
        int i22;
        Path pathMo20933g;
        C3970p c3970p = this;
        C0168c c0168c = (C0168c) c3970p.f20666K.mo21814f();
        C10703i c10703i = c3970p.f20668M;
        C0169d c0169d2 = (C0169d) c10703i.f42702f.get(c0168c.f475b);
        if (c0169d2 == null) {
            return;
        }
        String str4 = c0169d2.f489c;
        String str5 = c0169d2.f487a;
        canvas.save();
        canvas.concat(matrix);
        C12293r c12293r = c3970p.f20670O;
        C3967m c3967m = c3970p.f20661F;
        if (c12293r != null) {
            c3967m.setColor(((Integer) c12293r.mo21814f()).intValue());
        } else {
            C12281f c12281f = c3970p.f20669N;
            if (c12281f != null) {
                c3967m.setColor(((Integer) c12281f.mo21814f()).intValue());
            } else {
                c3967m.setColor(c0168c.f481h);
            }
        }
        C12293r c12293r2 = c3970p.f20672Q;
        C3967m c3967m2 = c3970p.f20662G;
        if (c12293r2 != null) {
            c3967m2.setColor(((Integer) c12293r2.mo21814f()).intValue());
        } else {
            C12281f c12281f2 = c3970p.f20671P;
            if (c12281f2 != null) {
                c3967m2.setColor(((Integer) c12281f2.mo21814f()).intValue());
            } else {
                c3967m2.setColor(c0168c.f482i);
            }
        }
        AbstractC12280e abstractC12280e = c3970p.f20602w.f46590j;
        int iIntValue = ((((abstractC12280e == null ? 100 : ((Integer) abstractC12280e.mo21814f()).intValue()) * ScoverState.TYPE_NFC_SMART_COVER) / 100) * i11) / ScoverState.TYPE_NFC_SMART_COVER;
        c3967m.setAlpha(iIntValue);
        c3967m2.setAlpha(iIntValue);
        C12293r c12293r3 = c3970p.f20674S;
        if (c12293r3 != null) {
            c3967m2.setStrokeWidth(((Float) c12293r3.mo21814f()).floatValue());
        } else {
            C12284i c12284i = c3970p.f20673R;
            if (c12284i != null) {
                c3967m2.setStrokeWidth(((Float) c12284i.mo21814f()).floatValue());
            } else {
                c3967m2.setStrokeWidth(AbstractC5364g.m12856c() * c0168c.f483j);
            }
        }
        C10718w c10718w = c3970p.f20667L;
        Map map2 = c10718w.f42758Q;
        String str6 = "\n";
        C12284i c12284i2 = c3970p.f20675T;
        if (map2 != null || c10718w.f42763a.f42704h.f47862c <= 0) {
            C12293r c12293r4 = c3970p.f20678W;
            if (c12293r4 == null || (typefaceCreateFromAsset = (Typeface) c12293r4.mo21814f()) == null) {
                Map map3 = c10718w.f42758Q;
                if (map3 != null) {
                    if (map3.containsKey(str5)) {
                        typefaceCreateFromAsset = (Typeface) map3.get(str5);
                    } else {
                        String str7 = c0169d2.f488b;
                        if (map3.containsKey(str7)) {
                            typefaceCreateFromAsset = (Typeface) map3.get(str7);
                        } else {
                            str = str4;
                            String strM19442h = AbstractC10177l0.m19442h(str5, "-", str);
                            if (map3.containsKey(strM19442h)) {
                                typefaceCreateFromAsset = (Typeface) map3.get(strM19442h);
                            }
                            if (typefaceCreateFromAsset == null) {
                                typefaceCreateFromAsset = c0169d2.f490d;
                            }
                        }
                    }
                    str6 = "\n";
                    if (typefaceCreateFromAsset == null) {
                        typefaceCreateFromAsset = c0169d2.f490d;
                    }
                } else {
                    str = str4;
                }
                C0179d c0179dM20047h = c10718w.m20047h();
                if (c0179dM20047h != null) {
                    C0175j c0175j = (C0175j) c0179dM20047h.f523b;
                    c0175j.f505b = str5;
                    c0175j.f506c = str;
                    HashMap map4 = (HashMap) c0179dM20047h.f524c;
                    Typeface typeface = (Typeface) map4.get(c0175j);
                    if (typeface != null) {
                        str6 = "\n";
                        typefaceCreateFromAsset = typeface;
                    } else {
                        HashMap map5 = (HashMap) c0179dM20047h.f525d;
                        Typeface typeface2 = (Typeface) map5.get(str5);
                        if (typeface2 != null) {
                            typefaceCreateFromAsset = typeface2;
                        } else {
                            Typeface typeface3 = c0169d2.f490d;
                            if (typeface3 != null) {
                                typefaceCreateFromAsset = typeface3;
                            } else {
                                typefaceCreateFromAsset = Typeface.createFromAsset((AssetManager) c0179dM20047h.f526e, "fonts/" + str5 + ((String) c0179dM20047h.f527f));
                                map5.put(str5, typefaceCreateFromAsset);
                            }
                        }
                        boolean zContains = str.contains("Italic");
                        boolean zContains2 = str.contains("Bold");
                        if (zContains && zContains2) {
                            i12 = 3;
                        } else if (zContains) {
                            i12 = 2;
                        } else {
                            i12 = zContains2 ? 1 : 0;
                        }
                        if (typefaceCreateFromAsset.getStyle() != i12) {
                            typefaceCreateFromAsset = Typeface.create(typefaceCreateFromAsset, i12);
                        }
                        map4.put(c0175j, typefaceCreateFromAsset);
                    }
                } else {
                    str6 = "\n";
                    typefaceCreateFromAsset = null;
                }
                if (typefaceCreateFromAsset == null) {
                    typefaceCreateFromAsset = c0169d2.f490d;
                }
            } else {
                str6 = "\n";
            }
            if (typefaceCreateFromAsset != null) {
                String str8 = c0168c.f474a;
                c3967m.setTypeface(typefaceCreateFromAsset);
                C12293r c12293r5 = c3970p.f20677V;
                float fFloatValue3 = c12293r5 != null ? ((Float) c12293r5.mo21814f()).floatValue() : c0168c.f476c;
                c3967m.setTextSize(AbstractC5364g.m12856c() * fFloatValue3);
                c3967m2.setTypeface(c3967m.getTypeface());
                c3967m2.setTextSize(c3967m.getTextSize());
                float f16 = c0168c.f478e / 10.0f;
                C12293r c12293r6 = c3970p.f20676U;
                if (c12293r6 != null) {
                    fFloatValue = ((Float) c12293r6.mo21814f()).floatValue();
                } else {
                    if (c12284i2 != null) {
                        fFloatValue = ((Float) c12284i2.mo21814f()).floatValue();
                    }
                    fM12856c = ((AbstractC5364g.m12856c() * f16) * fFloatValue3) / 100.0f;
                    listAsList = Arrays.asList(str8.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll(str6, "\r").split("\r"));
                    size = listAsList.size();
                    i13 = -1;
                    i14 = 0;
                    while (i14 < size) {
                        String str9 = (String) listAsList.get(i14);
                        pointF = c0168c.f486m;
                        if (pointF == null) {
                            f11 = 0.0f;
                        } else {
                            f11 = pointF.x;
                        }
                        f12 = fM12856c;
                        listM11403w = c3970p.m11403w(str9, f11, c0169d2, 0.0f, f12, false);
                        i15 = 0;
                        while (i15 < listM11403w.size()) {
                            c3969o = (C3969o) listM11403w.get(i15);
                            i13++;
                            canvas.save();
                            if (c3970p.m11402v(canvas, c0168c, i13, c3969o.f20657b)) {
                                str2 = c3969o.f20656a;
                                length = 0;
                                while (length < str2.length()) {
                                    iCodePointAt = str2.codePointAt(length);
                                    List list2 = listM11403w;
                                    iCharCount = Character.charCount(iCodePointAt) + length;
                                    int i23 = i15;
                                    while (true) {
                                        if (iCharCount < str2.length()) {
                                            c0169d = c0169d2;
                                            break;
                                        }
                                        iCodePointAt2 = str2.codePointAt(iCharCount);
                                        c0169d = c0169d2;
                                        if (Character.getType(iCodePointAt2) == 16 && Character.getType(iCodePointAt2) != 27 && Character.getType(iCodePointAt2) != 6 && Character.getType(iCodePointAt2) != 28 && Character.getType(iCodePointAt2) != 8 && Character.getType(iCodePointAt2) != 19) {
                                            break;
                                        }
                                        iCharCount += Character.charCount(iCodePointAt2);
                                        iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                        c0169d2 = c0169d;
                                    }
                                    j11 = iCodePointAt;
                                    longSparseArray = c3970p.f20664I;
                                    if (longSparseArray.containsKey(j11)) {
                                        string = (String) longSparseArray.get(j11);
                                    } else {
                                        sb2 = c3970p.f20658C;
                                        sb2.setLength(0);
                                        iCharCount2 = length;
                                        while (iCharCount2 < iCharCount) {
                                            int i24 = iCharCount;
                                            int iCodePointAt3 = str2.codePointAt(iCharCount2);
                                            sb2.appendCodePoint(iCodePointAt3);
                                            iCharCount2 += Character.charCount(iCodePointAt3);
                                            iCharCount = i24;
                                        }
                                        string = sb2.toString();
                                        longSparseArray.put(j11, string);
                                    }
                                    length += string.length();
                                    if (c0168c.f484k) {
                                        m11399s(string, c3967m, canvas);
                                        m11399s(string, c3967m2, canvas);
                                    } else {
                                        m11399s(string, c3967m2, canvas);
                                        m11399s(string, c3967m, canvas);
                                    }
                                    canvas.translate(c3967m.measureText(string) + f12, 0.0f);
                                    c3970p = this;
                                    listM11403w = list2;
                                    f12 = f12;
                                    i15 = i23;
                                    c0169d2 = c0169d;
                                }
                            }
                            canvas.restore();
                            i15++;
                            c3970p = this;
                            listM11403w = listM11403w;
                            f12 = f12;
                            c0169d2 = c0169d2;
                        }
                        i14++;
                        c3970p = this;
                        fM12856c = f12;
                    }
                }
                f16 += fFloatValue;
                fM12856c = ((AbstractC5364g.m12856c() * f16) * fFloatValue3) / 100.0f;
                listAsList = Arrays.asList(str8.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll(str6, "\r").split("\r"));
                size = listAsList.size();
                i13 = -1;
                i14 = 0;
                while (i14 < size) {
                    String str10 = (String) listAsList.get(i14);
                    pointF = c0168c.f486m;
                    if (pointF == null) {
                        f11 = 0.0f;
                    } else {
                        f11 = pointF.x;
                    }
                    f12 = fM12856c;
                    listM11403w = c3970p.m11403w(str10, f11, c0169d2, 0.0f, f12, false);
                    i15 = 0;
                    while (i15 < listM11403w.size()) {
                        c3969o = (C3969o) listM11403w.get(i15);
                        i13++;
                        canvas.save();
                        if (c3970p.m11402v(canvas, c0168c, i13, c3969o.f20657b)) {
                            str2 = c3969o.f20656a;
                            length = 0;
                            while (length < str2.length()) {
                                iCodePointAt = str2.codePointAt(length);
                                List list3 = listM11403w;
                                iCharCount = Character.charCount(iCodePointAt) + length;
                                int i25 = i15;
                                while (true) {
                                    if (iCharCount < str2.length()) {
                                        c0169d = c0169d2;
                                        break;
                                    }
                                    iCodePointAt2 = str2.codePointAt(iCharCount);
                                    c0169d = c0169d2;
                                    if (Character.getType(iCodePointAt2) == 16) {
                                    }
                                    iCharCount += Character.charCount(iCodePointAt2);
                                    iCodePointAt = (iCodePointAt * 31) + iCodePointAt2;
                                    c0169d2 = c0169d;
                                }
                                j11 = iCodePointAt;
                                longSparseArray = c3970p.f20664I;
                                if (longSparseArray.containsKey(j11)) {
                                    string = (String) longSparseArray.get(j11);
                                } else {
                                    sb2 = c3970p.f20658C;
                                    sb2.setLength(0);
                                    iCharCount2 = length;
                                    while (iCharCount2 < iCharCount) {
                                        int i26 = iCharCount;
                                        int iCodePointAt4 = str2.codePointAt(iCharCount2);
                                        sb2.appendCodePoint(iCodePointAt4);
                                        iCharCount2 += Character.charCount(iCodePointAt4);
                                        iCharCount = i26;
                                    }
                                    string = sb2.toString();
                                    longSparseArray.put(j11, string);
                                }
                                length += string.length();
                                if (c0168c.f484k) {
                                    m11399s(string, c3967m, canvas);
                                    m11399s(string, c3967m2, canvas);
                                } else {
                                    m11399s(string, c3967m2, canvas);
                                    m11399s(string, c3967m, canvas);
                                }
                                canvas.translate(c3967m.measureText(string) + f12, 0.0f);
                                c3970p = this;
                                listM11403w = list3;
                                f12 = f12;
                                i15 = i25;
                                c0169d2 = c0169d;
                            }
                        }
                        canvas.restore();
                        i15++;
                        c3970p = this;
                        listM11403w = listM11403w;
                        f12 = f12;
                        c0169d2 = c0169d2;
                    }
                    i14++;
                    c3970p = this;
                    fM12856c = f12;
                }
            }
            canvas2 = canvas;
        } else {
            C12293r c12293r7 = c3970p.f20677V;
            float fFloatValue4 = (c12293r7 != null ? ((Float) c12293r7.mo21814f()).floatValue() : c0168c.f476c) / 100.0f;
            AbstractC5364g.m12857d(matrix);
            List listAsList2 = Arrays.asList(c0168c.f474a.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
            int size3 = listAsList2.size();
            float f17 = c0168c.f478e / 10.0f;
            C12293r c12293r8 = c3970p.f20676U;
            if (c12293r8 != null) {
                fFloatValue2 = ((Float) c12293r8.mo21814f()).floatValue();
            } else {
                if (c12284i2 != null) {
                    fFloatValue2 = ((Float) c12284i2.mo21814f()).floatValue();
                }
                f13 = f17;
                i16 = 0;
                i17 = -1;
                while (i16 < size3) {
                    String str11 = (String) listAsList2.get(i16);
                    pointF2 = c0168c.f486m;
                    if (pointF2 == null) {
                        f14 = 0.0f;
                    } else {
                        f14 = pointF2.x;
                    }
                    int i27 = i16;
                    f15 = fFloatValue4;
                    int i28 = size3;
                    listM11403w2 = m11403w(str11, f14, c0169d2, f15, f13, true);
                    i18 = 0;
                    while (i18 < listM11403w2.size()) {
                        c3969o2 = (C3969o) listM11403w2.get(i18);
                        List list4 = listM11403w2;
                        i17++;
                        canvas.save();
                        int i29 = i18;
                        if (m11402v(canvas, c0168c, i17, c3969o2.f20657b)) {
                            str3 = c3969o2.f20656a;
                            i19 = 0;
                            while (i19 < str3.length()) {
                                String str12 = str3;
                                c0170e = (C0170e) c10703i.f42704h.m22438b(C0170e.m400a(str3.charAt(i19), str5, str4));
                                if (c0170e == null) {
                                    f13 = f13;
                                    i19 = i19;
                                    str4 = str4;
                                    listAsList2 = listAsList2;
                                } else {
                                    map = this.f20663H;
                                    if (map.containsKey(c0170e)) {
                                        list = (List) map.get(c0170e);
                                    } else {
                                        arrayList = c0170e.f491a;
                                        size2 = arrayList.size();
                                        arrayList2 = new ArrayList(size2);
                                        i21 = 0;
                                        while (i21 < size2) {
                                            arrayList2.add(new C11631d(c10718w, this, (C1595s) arrayList.get(i21), c10703i));
                                            i21++;
                                            size2 = size2;
                                            arrayList = arrayList;
                                        }
                                        map.put(c0170e, arrayList2);
                                        list = arrayList2;
                                    }
                                    i22 = 0;
                                    while (i22 < list.size()) {
                                        pathMo20933g = ((C11631d) list.get(i22)).mo20933g();
                                        pathMo20933g.computeBounds(this.f20659D, false);
                                        Matrix matrix2 = this.f20660E;
                                        matrix2.reset();
                                        List list5 = list;
                                        matrix2.preTranslate(0.0f, (-c0168c.f480g) * AbstractC5364g.m12856c());
                                        matrix2.preScale(f15, f15);
                                        pathMo20933g.transform(matrix2);
                                        if (c0168c.f484k) {
                                            m11400t(pathMo20933g, c3967m, canvas);
                                            m11400t(pathMo20933g, c3967m2, canvas);
                                        } else {
                                            m11400t(pathMo20933g, c3967m2, canvas);
                                            m11400t(pathMo20933g, c3967m, canvas);
                                        }
                                        i22++;
                                        list = list5;
                                    }
                                    canvas.translate((AbstractC5364g.m12856c() * ((float) c0170e.f493c) * f15) + f13, 0.0f);
                                }
                                i19++;
                                str3 = str12;
                                f13 = f13;
                                listAsList2 = listAsList2;
                                str4 = str4;
                            }
                        }
                        float f18 = f13;
                        String str13 = str4;
                        List list6 = listAsList2;
                        canvas.restore();
                        i18 = i29 + 1;
                        listM11403w2 = list4;
                        f13 = f18;
                        listAsList2 = list6;
                        str4 = str13;
                    }
                    i16 = i27 + 1;
                    fFloatValue4 = f15;
                    size3 = i28;
                }
                canvas2 = canvas;
            }
            f17 += fFloatValue2;
            f13 = f17;
            i16 = 0;
            i17 = -1;
            while (i16 < size3) {
                String str14 = (String) listAsList2.get(i16);
                pointF2 = c0168c.f486m;
                if (pointF2 == null) {
                    f14 = 0.0f;
                } else {
                    f14 = pointF2.x;
                }
                int i210 = i16;
                f15 = fFloatValue4;
                int i211 = size3;
                listM11403w2 = m11403w(str14, f14, c0169d2, f15, f13, true);
                i18 = 0;
                while (i18 < listM11403w2.size()) {
                    c3969o2 = (C3969o) listM11403w2.get(i18);
                    List list7 = listM11403w2;
                    i17++;
                    canvas.save();
                    int i212 = i18;
                    if (m11402v(canvas, c0168c, i17, c3969o2.f20657b)) {
                        str3 = c3969o2.f20656a;
                        i19 = 0;
                        while (i19 < str3.length()) {
                            String str15 = str3;
                            c0170e = (C0170e) c10703i.f42704h.m22438b(C0170e.m400a(str3.charAt(i19), str5, str4));
                            if (c0170e == null) {
                                f13 = f13;
                                i19 = i19;
                                str4 = str4;
                                listAsList2 = listAsList2;
                            } else {
                                map = this.f20663H;
                                if (map.containsKey(c0170e)) {
                                    list = (List) map.get(c0170e);
                                } else {
                                    arrayList = c0170e.f491a;
                                    size2 = arrayList.size();
                                    arrayList2 = new ArrayList(size2);
                                    i21 = 0;
                                    while (i21 < size2) {
                                        arrayList2.add(new C11631d(c10718w, this, (C1595s) arrayList.get(i21), c10703i));
                                        i21++;
                                        size2 = size2;
                                        arrayList = arrayList;
                                    }
                                    map.put(c0170e, arrayList2);
                                    list = arrayList2;
                                }
                                i22 = 0;
                                while (i22 < list.size()) {
                                    pathMo20933g = ((C11631d) list.get(i22)).mo20933g();
                                    pathMo20933g.computeBounds(this.f20659D, false);
                                    Matrix matrix3 = this.f20660E;
                                    matrix3.reset();
                                    List list8 = list;
                                    matrix3.preTranslate(0.0f, (-c0168c.f480g) * AbstractC5364g.m12856c());
                                    matrix3.preScale(f15, f15);
                                    pathMo20933g.transform(matrix3);
                                    if (c0168c.f484k) {
                                        m11400t(pathMo20933g, c3967m, canvas);
                                        m11400t(pathMo20933g, c3967m2, canvas);
                                    } else {
                                        m11400t(pathMo20933g, c3967m2, canvas);
                                        m11400t(pathMo20933g, c3967m, canvas);
                                    }
                                    i22++;
                                    list = list8;
                                }
                                canvas.translate((AbstractC5364g.m12856c() * ((float) c0170e.f493c) * f15) + f13, 0.0f);
                            }
                            i19++;
                            str3 = str15;
                            f13 = f13;
                            listAsList2 = listAsList2;
                            str4 = str4;
                        }
                    }
                    float f19 = f13;
                    String str16 = str4;
                    List list9 = listAsList2;
                    canvas.restore();
                    i18 = i212 + 1;
                    listM11403w2 = list7;
                    f13 = f19;
                    listAsList2 = list9;
                    str4 = str16;
                }
                i16 = i210 + 1;
                fFloatValue4 = f15;
                size3 = i211;
            }
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    /* JADX INFO: renamed from: u */
    public final C3969o m11401u(int i11) {
        ArrayList arrayList = this.f20665J;
        for (int size = arrayList.size(); size < i11; size++) {
            C3969o c3969o = new C3969o();
            c3969o.f20656a = "";
            c3969o.f20657b = 0.0f;
            arrayList.add(c3969o);
        }
        return (C3969o) arrayList.get(i11 - 1);
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11402v(Canvas canvas, C0168c c0168c, int i11, float f11) {
        PointF pointF = c0168c.f485l;
        PointF pointF2 = c0168c.f486m;
        float fM12856c = AbstractC5364g.m12856c();
        float f12 = (i11 * c0168c.f479f * fM12856c) + (pointF == null ? 0.0f : (c0168c.f479f * fM12856c) + pointF.y);
        if (this.f20667L.f42774m2 && pointF2 != null && pointF != null && f12 >= pointF.y + pointF2.y + c0168c.f476c) {
            return false;
        }
        float f13 = pointF == null ? 0.0f : pointF.x;
        float f14 = pointF2 != null ? pointF2.x : 0.0f;
        int i12 = AbstractC3968n.f20655a[c0168c.f477d.ordinal()];
        if (i12 == 1) {
            canvas.translate(f13, f12);
            return true;
        }
        if (i12 == 2) {
            canvas.translate((f13 + f14) - f11, f12);
            return true;
        }
        if (i12 != 3) {
            return true;
        }
        canvas.translate(((f14 / 2.0f) + f13) - (f11 / 2.0f), f12);
        return true;
    }

    /* JADX INFO: renamed from: w */
    public final List m11403w(String str, float f11, C0169d c0169d, float f12, float f13, boolean z9) {
        float fMeasureText;
        int i11 = 0;
        int i12 = 0;
        boolean z11 = false;
        int i13 = 0;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i14 = 0; i14 < str.length(); i14++) {
            char cCharAt = str.charAt(i14);
            if (z9) {
                C0170e c0170e = (C0170e) this.f20668M.f42704h.m22438b(C0170e.m400a(cCharAt, c0169d.f487a, c0169d.f489c));
                if (c0170e != null) {
                    fMeasureText = (AbstractC5364g.m12856c() * ((float) c0170e.f493c) * f12) + f13;
                }
            } else {
                fMeasureText = this.f20661F.measureText(str.substring(i14, i14 + 1)) + f13;
            }
            if (cCharAt == ' ') {
                z11 = true;
                f16 = fMeasureText;
            } else if (z11) {
                z11 = false;
                i13 = i14;
                f15 = fMeasureText;
            } else {
                f15 += fMeasureText;
            }
            f14 += fMeasureText;
            if (f11 > 0.0f && f14 >= f11 && cCharAt != ' ') {
                i11++;
                C3969o c3969oM11401u = m11401u(i11);
                if (i13 == i12) {
                    String strSubstring = str.substring(i12, i14);
                    String strTrim = strSubstring.trim();
                    float length = (f14 - fMeasureText) - ((strTrim.length() - strSubstring.length()) * f16);
                    c3969oM11401u.f20656a = strTrim;
                    c3969oM11401u.f20657b = length;
                    i12 = i14;
                    i13 = i12;
                    f14 = fMeasureText;
                    f15 = f14;
                } else {
                    String strSubstring2 = str.substring(i12, i13 - 1);
                    String strTrim2 = strSubstring2.trim();
                    float length2 = ((f14 - f15) - ((strSubstring2.length() - strTrim2.length()) * f16)) - f16;
                    c3969oM11401u.f20656a = strTrim2;
                    c3969oM11401u.f20657b = length2;
                    f14 = f15;
                    i12 = i13;
                }
            }
        }
        if (f14 > 0.0f) {
            i11++;
            C3969o c3969oM11401u2 = m11401u(i11);
            c3969oM11401u2.f20656a = str.substring(i12);
            c3969oM11401u2.f20657b = f14;
        }
        return this.f20665J.subList(0, i11);
    }
}
