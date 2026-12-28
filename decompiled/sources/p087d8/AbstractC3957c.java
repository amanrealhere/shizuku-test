package p087d8;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.samsung.android.sdk.cover.ScoverState;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p009a8.C0171f;
import p009a8.InterfaceC0172g;
import p010a9.C0179d;
import p031b8.C1082e;
import p048c8.C1586j;
import p048c8.EnumC1585i;
import p115e8.C4206c;
import p143f9.C4679l;
import p188h8.AbstractC5364g;
import p188h8.C5362e;
import p498v7.AbstractC10693d;
import p498v7.C10694d0;
import p498v7.C10718w;
import p498v7.EnumC10687a;
import p499v8.C10725d;
import p543x7.InterfaceC11632e;
import p576y7.AbstractC12280e;
import p576y7.C12284i;
import p576y7.C12292q;
import p576y7.InterfaceC12276a;
import p600z.C12927a;
import p600z.C12937f;

/* JADX INFO: renamed from: d8.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3957c implements InterfaceC11632e, InterfaceC12276a, InterfaceC0172g {

    /* JADX INFO: renamed from: A */
    public float f20578A;

    /* JADX INFO: renamed from: B */
    public BlurMaskFilter f20579B;

    /* JADX INFO: renamed from: a */
    public final Path f20580a = new Path();

    /* JADX INFO: renamed from: b */
    public final Matrix f20581b = new Matrix();

    /* JADX INFO: renamed from: c */
    public final Matrix f20582c = new Matrix();

    /* JADX INFO: renamed from: d */
    public final C3967m f20583d = new C3967m(1, 2);

    /* JADX INFO: renamed from: e */
    public final C3967m f20584e;

    /* JADX INFO: renamed from: f */
    public final C3967m f20585f;

    /* JADX INFO: renamed from: g */
    public final C3967m f20586g;

    /* JADX INFO: renamed from: h */
    public final C3967m f20587h;

    /* JADX INFO: renamed from: i */
    public final RectF f20588i;

    /* JADX INFO: renamed from: j */
    public final RectF f20589j;

    /* JADX INFO: renamed from: k */
    public final RectF f20590k;

    /* JADX INFO: renamed from: l */
    public final RectF f20591l;

    /* JADX INFO: renamed from: m */
    public final RectF f20592m;

    /* JADX INFO: renamed from: n */
    public final Matrix f20593n;

    /* JADX INFO: renamed from: o */
    public final C10718w f20594o;

    /* JADX INFO: renamed from: p */
    public final C3963i f20595p;

    /* JADX INFO: renamed from: q */
    public final C10725d f20596q;

    /* JADX INFO: renamed from: r */
    public final C12284i f20597r;

    /* JADX INFO: renamed from: s */
    public AbstractC3957c f20598s;

    /* JADX INFO: renamed from: t */
    public AbstractC3957c f20599t;

    /* JADX INFO: renamed from: u */
    public List f20600u;

    /* JADX INFO: renamed from: v */
    public final ArrayList f20601v;

    /* JADX INFO: renamed from: w */
    public final C12292q f20602w;

    /* JADX INFO: renamed from: x */
    public boolean f20603x;

    /* JADX INFO: renamed from: y */
    public boolean f20604y;

    /* JADX INFO: renamed from: z */
    public C3967m f20605z;

    public AbstractC3957c(C10718w c10718w, C3963i c3963i) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.f20584e = new C3967m(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f20585f = new C3967m(mode2);
        C3967m c3967m = new C3967m(1, 2);
        this.f20586g = c3967m;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        C3967m c3967m2 = new C3967m();
        c3967m2.setXfermode(new PorterDuffXfermode(mode3));
        this.f20587h = c3967m2;
        this.f20588i = new RectF();
        this.f20589j = new RectF();
        this.f20590k = new RectF();
        this.f20591l = new RectF();
        this.f20592m = new RectF();
        this.f20593n = new Matrix();
        this.f20601v = new ArrayList();
        this.f20603x = true;
        this.f20578A = 0.0f;
        this.f20594o = c10718w;
        this.f20595p = c3963i;
        List list = c3963i.f20627h;
        if (c3963i.f20640u == EnumC3962h.INVERT) {
            c3967m.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c3967m.setXfermode(new PorterDuffXfermode(mode));
        }
        C1082e c1082e = c3963i.f20628i;
        c1082e.getClass();
        C12292q c12292q = new C12292q(c1082e);
        this.f20602w = c12292q;
        c12292q.m21829b(this);
        if (list != null && !list.isEmpty()) {
            C10725d c10725d = new C10725d(list);
            this.f20596q = c10725d;
            Iterator it = ((ArrayList) c10725d.f42839b).iterator();
            while (it.hasNext()) {
                ((AbstractC12280e) it.next()).m21809a(this);
            }
            for (AbstractC12280e abstractC12280e : (ArrayList) this.f20596q.f42840c) {
                m11385d(abstractC12280e);
                abstractC12280e.m21809a(this);
            }
        }
        C3963i c3963i2 = this.f20595p;
        if (c3963i2.f20639t.isEmpty()) {
            if (true != this.f20603x) {
                this.f20603x = true;
                this.f20594o.invalidateSelf();
                return;
            }
            return;
        }
        C12284i c12284i = new C12284i(c3963i2.f20639t);
        this.f20597r = c12284i;
        c12284i.f46542b = true;
        c12284i.m21809a(new InterfaceC12276a() { // from class: d8.a
            @Override // p576y7.InterfaceC12276a
            /* JADX INFO: renamed from: a */
            public final void mo11382a() {
                AbstractC3957c abstractC3957c = this.f20575a;
                boolean z9 = abstractC3957c.f20597r.m21823l() == 1.0f;
                if (z9 != abstractC3957c.f20603x) {
                    abstractC3957c.f20603x = z9;
                    abstractC3957c.f20594o.invalidateSelf();
                }
            }
        });
        boolean z9 = ((Float) this.f20597r.mo21814f()).floatValue() == 1.0f;
        if (z9 != this.f20603x) {
            this.f20603x = z9;
            this.f20594o.invalidateSelf();
        }
        m11385d(this.f20597r);
    }

    @Override // p576y7.InterfaceC12276a
    /* JADX INFO: renamed from: a */
    public final void mo11382a() {
        this.f20594o.invalidateSelf();
    }

    @Override // p543x7.InterfaceC11630c
    /* JADX INFO: renamed from: b */
    public final void mo11383b(List list, List list2) {
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: c */
    public void mo11384c(RectF rectF, Matrix matrix, boolean z9) {
        this.f20588i.set(0.0f, 0.0f, 0.0f, 0.0f);
        m11387i();
        Matrix matrix2 = this.f20593n;
        matrix2.set(matrix);
        if (z9) {
            List list = this.f20600u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((AbstractC3957c) this.f20600u.get(size)).f20602w.m21832e());
                }
            } else {
                AbstractC3957c abstractC3957c = this.f20599t;
                if (abstractC3957c != null) {
                    matrix2.preConcat(abstractC3957c.f20602w.m21832e());
                }
            }
        }
        matrix2.preConcat(this.f20602w.m21832e());
    }

    /* JADX INFO: renamed from: d */
    public final void m11385d(AbstractC12280e abstractC12280e) {
        if (abstractC12280e == null) {
            return;
        }
        this.f20601v.add(abstractC12280e);
    }

    @Override // p543x7.InterfaceC11632e
    /* JADX INFO: renamed from: e */
    public final void mo11386e(Canvas canvas, Matrix matrix, int i11) {
        float f11;
        C3967m c3967m;
        float f12;
        Integer num;
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        if (this.f20603x) {
            C3963i c3963i = this.f20595p;
            if (c3963i.f20641v) {
                return;
            }
            m11387i();
            Matrix matrix2 = this.f20581b;
            matrix2.reset();
            matrix2.set(matrix);
            int i12 = 1;
            for (int size = this.f20600u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((AbstractC3957c) this.f20600u.get(size)).f20602w.m21832e());
            }
            EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
            C12292q c12292q = this.f20602w;
            AbstractC12280e abstractC12280e = c12292q.f46590j;
            int iIntValue = (int) ((((i11 / 255.0f) * ((abstractC12280e == null || (num = (Integer) abstractC12280e.mo21814f()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (this.f20598s == null && !m11391m()) {
                matrix2.preConcat(c12292q.m21832e());
                mo11388j(canvas, matrix2, iIntValue);
                m11392n();
                return;
            }
            RectF rectF = this.f20588i;
            mo11384c(rectF, matrix2, false);
            if (this.f20598s != null && c3963i.f20640u != EnumC3962h.INVERT) {
                RectF rectF2 = this.f20591l;
                rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.f20598s.mo11384c(rectF2, matrix, true);
                if (!rectF.intersect(rectF2)) {
                    rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            matrix2.preConcat(c12292q.m21832e());
            RectF rectF3 = this.f20590k;
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            boolean zM11391m = m11391m();
            int i13 = 2;
            C10725d c10725d = this.f20596q;
            Path path = this.f20580a;
            if (zM11391m) {
                int size2 = ((List) c10725d.f42841d).size();
                int i14 = 0;
                while (true) {
                    if (i14 < size2) {
                        C1586j c1586j = (C1586j) ((List) c10725d.f42841d).get(i14);
                        Path path2 = (Path) ((AbstractC12280e) ((ArrayList) c10725d.f42839b).get(i14)).mo21814f();
                        if (path2 != null) {
                            path.set(path2);
                            path.transform(matrix2);
                            int i15 = AbstractC3956b.f20577b[c1586j.f6477a.ordinal()];
                            if (i15 != i12 && i15 != i13 && ((i15 != 3 && i15 != 4) || !c1586j.f6480d)) {
                                RectF rectF4 = this.f20592m;
                                path.computeBounds(rectF4, false);
                                if (i14 == 0) {
                                    rectF3.set(rectF4);
                                } else {
                                    rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                }
                            }
                        }
                        i14++;
                        i12 = 1;
                        i13 = 2;
                    } else if (!rectF.intersect(rectF3)) {
                        f11 = 0.0f;
                        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        break;
                    }
                    f11 = 0.0f;
                    break;
                }
            } else {
                f11 = 0.0f;
            }
            float width = canvas.getWidth();
            float height = canvas.getHeight();
            RectF rectF5 = this.f20589j;
            rectF5.set(f11, f11, width, height);
            Matrix matrix3 = this.f20582c;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF.intersect(rectF5)) {
                rectF.set(f11, f11, f11, f11);
            }
            EnumC10687a enumC10687a3 = AbstractC10693d.f42680a;
            float f13 = 1.0f;
            if (rectF.width() >= 1.0f && rectF.height() >= 1.0f) {
                C3967m c3967m2 = this.f20583d;
                c3967m2.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
                AbstractC5364g.m12858e(canvas, rectF, c3967m2);
                canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f20587h);
                mo11388j(canvas, matrix2, iIntValue);
                if (m11391m()) {
                    C3967m c3967m3 = this.f20584e;
                    canvas.saveLayer(rectF, c3967m3);
                    int i16 = 0;
                    while (true) {
                        List list = (List) c10725d.f42841d;
                        ArrayList arrayList = (ArrayList) c10725d.f42839b;
                        if (i16 >= list.size()) {
                            break;
                        }
                        C1586j c1586j2 = (C1586j) list.get(i16);
                        AbstractC12280e abstractC12280e2 = (AbstractC12280e) arrayList.get(i16);
                        float f14 = f13;
                        AbstractC12280e abstractC12280e3 = (AbstractC12280e) ((ArrayList) c10725d.f42840c).get(i16);
                        int[] iArr = AbstractC3956b.f20577b;
                        EnumC1585i enumC1585i = c1586j2.f6477a;
                        boolean z9 = c1586j2.f6480d;
                        int i17 = iArr[enumC1585i.ordinal()];
                        int i18 = i16;
                        if (i17 != 1) {
                            C3967m c3967m4 = this.f20585f;
                            if (i17 == 2) {
                                if (i18 == 0) {
                                    c3967m2.setColor(-16777216);
                                    c3967m2.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
                                    canvas.drawRect(rectF, c3967m2);
                                }
                                if (z9) {
                                    AbstractC5364g.m12858e(canvas, rectF, c3967m4);
                                    canvas.drawRect(rectF, c3967m2);
                                    c3967m4.setAlpha((int) (((Integer) abstractC12280e3.mo21814f()).intValue() * 2.55f));
                                    path.set((Path) abstractC12280e2.mo21814f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, c3967m4);
                                    canvas.restore();
                                } else {
                                    path.set((Path) abstractC12280e2.mo21814f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, c3967m4);
                                }
                            } else if (i17 != 3) {
                                if (i17 == 4) {
                                    if (z9) {
                                        AbstractC5364g.m12858e(canvas, rectF, c3967m2);
                                        canvas.drawRect(rectF, c3967m2);
                                        path.set((Path) abstractC12280e2.mo21814f());
                                        path.transform(matrix2);
                                        c3967m2.setAlpha((int) (((Integer) abstractC12280e3.mo21814f()).intValue() * 2.55f));
                                        canvas.drawPath(path, c3967m4);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) abstractC12280e2.mo21814f());
                                        path.transform(matrix2);
                                        c3967m2.setAlpha((int) (((Integer) abstractC12280e3.mo21814f()).intValue() * 2.55f));
                                        canvas.drawPath(path, c3967m2);
                                    }
                                }
                            } else if (z9) {
                                AbstractC5364g.m12858e(canvas, rectF, c3967m3);
                                canvas.drawRect(rectF, c3967m2);
                                c3967m4.setAlpha((int) (((Integer) abstractC12280e3.mo21814f()).intValue() * 2.55f));
                                path.set((Path) abstractC12280e2.mo21814f());
                                path.transform(matrix2);
                                canvas.drawPath(path, c3967m4);
                                canvas.restore();
                            } else {
                                AbstractC5364g.m12858e(canvas, rectF, c3967m3);
                                path.set((Path) abstractC12280e2.mo21814f());
                                path.transform(matrix2);
                                c3967m2.setAlpha((int) (((Integer) abstractC12280e3.mo21814f()).intValue() * 2.55f));
                                canvas.drawPath(path, c3967m2);
                                canvas.restore();
                            }
                        } else {
                            if (!arrayList.isEmpty()) {
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= list.size()) {
                                        c3967m2.setAlpha(ScoverState.TYPE_NFC_SMART_COVER);
                                        canvas.drawRect(rectF, c3967m2);
                                        break;
                                    } else if (((C1586j) list.get(i19)).f6477a == EnumC1585i.MASK_MODE_NONE) {
                                        i19++;
                                    }
                                }
                            }
                            f13 = f14;
                            i16 = i18 + 1;
                        }
                        f13 = f14;
                        i16 = i18 + 1;
                    }
                    f12 = f13;
                    EnumC10687a enumC10687a4 = AbstractC10693d.f42680a;
                    canvas.restore();
                } else {
                    f12 = 1.0f;
                }
                if (this.f20598s != null) {
                    canvas.saveLayer(rectF, this.f20586g);
                    canvas.drawRect(rectF.left - f12, rectF.top - f12, rectF.right + f12, rectF.bottom + f12, this.f20587h);
                    this.f20598s.mo11386e(canvas, matrix, iIntValue);
                    canvas.restore();
                }
                canvas.restore();
            }
            if (this.f20604y && (c3967m = this.f20605z) != null) {
                c3967m.setStyle(Paint.Style.STROKE);
                this.f20605z.setColor(-251901);
                this.f20605z.setStrokeWidth(4.0f);
                canvas.drawRect(rectF, this.f20605z);
                this.f20605z.setStyle(Paint.Style.FILL);
                this.f20605z.setColor(1357638635);
                canvas.drawRect(rectF, this.f20605z);
            }
            m11392n();
        }
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: f */
    public final void mo405f(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
        AbstractC3957c abstractC3957c = this.f20598s;
        C3963i c3963i = this.f20595p;
        if (abstractC3957c != null) {
            String str = abstractC3957c.f20595p.f20622c;
            C0171f c0171f3 = new C0171f(c0171f2);
            c0171f3.f497a.add(str);
            if (c0171f.m401a(i11, this.f20598s.f20595p.f20622c)) {
                AbstractC3957c abstractC3957c2 = this.f20598s;
                C0171f c0171f4 = new C0171f(c0171f3);
                c0171f4.f498b = abstractC3957c2;
                arrayList.add(c0171f4);
            }
            if (c0171f.m404d(i11, c3963i.f20622c)) {
                this.f20598s.mo11394p(c0171f, c0171f.m402b(i11, this.f20598s.f20595p.f20622c) + i11, arrayList, c0171f3);
            }
        }
        String str2 = c3963i.f20622c;
        String str3 = c3963i.f20622c;
        if (c0171f.m403c(i11, str2)) {
            if (!"__container".equals(str3)) {
                C0171f c0171f5 = new C0171f(c0171f2);
                c0171f5.f497a.add(str3);
                if (c0171f.m401a(i11, str3)) {
                    C0171f c0171f6 = new C0171f(c0171f5);
                    c0171f6.f498b = this;
                    arrayList.add(c0171f6);
                }
                c0171f2 = c0171f5;
            }
            if (c0171f.m404d(i11, str3)) {
                mo11394p(c0171f, c0171f.m402b(i11, str3) + i11, arrayList, c0171f2);
            }
        }
    }

    @Override // p009a8.InterfaceC0172g
    /* JADX INFO: renamed from: h */
    public void mo406h(C4679l c4679l, Object obj) {
        this.f20602w.m21830c(c4679l, obj);
    }

    /* JADX INFO: renamed from: i */
    public final void m11387i() {
        if (this.f20600u != null) {
            return;
        }
        if (this.f20599t == null) {
            this.f20600u = Collections.EMPTY_LIST;
            return;
        }
        this.f20600u = new ArrayList();
        for (AbstractC3957c abstractC3957c = this.f20599t; abstractC3957c != null; abstractC3957c = abstractC3957c.f20599t) {
            this.f20600u.add(abstractC3957c);
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo11388j(Canvas canvas, Matrix matrix, int i11);

    /* JADX INFO: renamed from: k */
    public C4206c mo11389k() {
        return this.f20595p.f20642w;
    }

    /* JADX INFO: renamed from: l */
    public C0179d mo11390l() {
        return this.f20595p.f20643x;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m11391m() {
        C10725d c10725d = this.f20596q;
        return (c10725d == null || ((ArrayList) c10725d.f42839b).isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: n */
    public final void m11392n() {
        C10694d0 c10694d0 = this.f20594o.f42763a.f42697a;
        String str = this.f20595p.f20622c;
        HashMap map = c10694d0.f42685c;
        if (c10694d0.f42683a) {
            C5362e c5362e = (C5362e) map.get(str);
            if (c5362e == null) {
                c5362e = new C5362e();
                map.put(str, c5362e);
            }
            int i11 = c5362e.f24834a + 1;
            c5362e.f24834a = i11;
            if (i11 == Integer.MAX_VALUE) {
                c5362e.f24834a = i11 / 2;
            }
            if (str.equals("__container")) {
                C12937f c12937f = c10694d0.f42684b;
                c12937f.getClass();
                C12927a c12927a = new C12927a(c12937f);
                if (c12927a.hasNext()) {
                    c12927a.next().getClass();
                    throw new ClassCastException();
                }
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11393o(AbstractC12280e abstractC12280e) {
        this.f20601v.remove(abstractC12280e);
    }

    /* JADX INFO: renamed from: p */
    public void mo11394p(C0171f c0171f, int i11, ArrayList arrayList, C0171f c0171f2) {
    }

    /* JADX INFO: renamed from: q */
    public void mo11395q(boolean z9) {
        if (z9 && this.f20605z == null) {
            this.f20605z = new C3967m();
        }
        this.f20604y = z9;
    }

    /* JADX INFO: renamed from: r */
    public void mo11396r(float f11) {
        EnumC10687a enumC10687a = AbstractC10693d.f42680a;
        C12292q c12292q = this.f20602w;
        AbstractC12280e abstractC12280e = c12292q.f46590j;
        if (abstractC12280e != null) {
            abstractC12280e.mo21818j(f11);
        }
        AbstractC12280e abstractC12280e2 = c12292q.f46593m;
        if (abstractC12280e2 != null) {
            abstractC12280e2.mo21818j(f11);
        }
        AbstractC12280e abstractC12280e3 = c12292q.f46594n;
        if (abstractC12280e3 != null) {
            abstractC12280e3.mo21818j(f11);
        }
        AbstractC12280e abstractC12280e4 = c12292q.f46586f;
        if (abstractC12280e4 != null) {
            abstractC12280e4.mo21818j(f11);
        }
        AbstractC12280e abstractC12280e5 = c12292q.f46587g;
        if (abstractC12280e5 != null) {
            abstractC12280e5.mo21818j(f11);
        }
        AbstractC12280e abstractC12280e6 = c12292q.f46588h;
        if (abstractC12280e6 != null) {
            abstractC12280e6.mo21818j(f11);
        }
        AbstractC12280e abstractC12280e7 = c12292q.f46589i;
        if (abstractC12280e7 != null) {
            abstractC12280e7.mo21818j(f11);
        }
        C12284i c12284i = c12292q.f46591k;
        if (c12284i != null) {
            c12284i.mo21818j(f11);
        }
        C12284i c12284i2 = c12292q.f46592l;
        if (c12284i2 != null) {
            c12284i2.mo21818j(f11);
        }
        C10725d c10725d = this.f20596q;
        if (c10725d != null) {
            ArrayList arrayList = (ArrayList) c10725d.f42839b;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                ((AbstractC12280e) arrayList.get(i11)).mo21818j(f11);
            }
            EnumC10687a enumC10687a2 = AbstractC10693d.f42680a;
        }
        C12284i c12284i3 = this.f20597r;
        if (c12284i3 != null) {
            c12284i3.mo21818j(f11);
        }
        AbstractC3957c abstractC3957c = this.f20598s;
        if (abstractC3957c != null) {
            abstractC3957c.mo11396r(f11);
        }
        ArrayList arrayList2 = this.f20601v;
        arrayList2.size();
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            ((AbstractC12280e) arrayList2.get(i12)).mo21818j(f11);
        }
        arrayList2.size();
        EnumC10687a enumC10687a3 = AbstractC10693d.f42680a;
    }
}
