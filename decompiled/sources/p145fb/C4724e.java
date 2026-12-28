package p145fb;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import p089da.AbstractC3985a;
import p179h.AbstractC5200a;
import p209i3.AbstractC5624a;
import p276l3.AbstractC6559k;
import p474u9.AbstractC10248r8;
import p474u9.AbstractC10258s8;
import p474u9.AbstractC10268t8;

/* JADX INFO: renamed from: fb.e */
/* JADX INFO: loaded from: classes.dex */
public final class C4724e {

    /* JADX INFO: renamed from: a */
    public final ColorStateList f23044a;

    /* JADX INFO: renamed from: b */
    public final String f23045b;

    /* JADX INFO: renamed from: c */
    public final String f23046c;

    /* JADX INFO: renamed from: d */
    public final int f23047d;

    /* JADX INFO: renamed from: e */
    public final int f23048e;

    /* JADX INFO: renamed from: f */
    public final float f23049f;

    /* JADX INFO: renamed from: g */
    public final float f23050g;

    /* JADX INFO: renamed from: h */
    public final float f23051h;

    /* JADX INFO: renamed from: i */
    public final boolean f23052i;

    /* JADX INFO: renamed from: j */
    public final float f23053j;

    /* JADX INFO: renamed from: k */
    public final ColorStateList f23054k;

    /* JADX INFO: renamed from: l */
    public final float f23055l;

    /* JADX INFO: renamed from: m */
    public final int f23056m;

    /* JADX INFO: renamed from: n */
    public boolean f23057n = false;

    /* JADX INFO: renamed from: o */
    public boolean f23058o = false;

    /* JADX INFO: renamed from: p */
    public Typeface f23059p;

    public C4724e(Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, AbstractC5200a.f24252A);
        this.f23055l = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        this.f23054k = AbstractC10248r8.m19518a(context, typedArrayObtainStyledAttributes, 3);
        AbstractC10248r8.m19518a(context, typedArrayObtainStyledAttributes, 4);
        AbstractC10248r8.m19518a(context, typedArrayObtainStyledAttributes, 5);
        this.f23047d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f23048e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i12 = typedArrayObtainStyledAttributes.hasValue(12) ? 12 : 10;
        this.f23056m = typedArrayObtainStyledAttributes.getResourceId(i12, 0);
        this.f23045b = typedArrayObtainStyledAttributes.getString(i12);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f23044a = AbstractC10248r8.m19518a(context, typedArrayObtainStyledAttributes, 6);
        this.f23049f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f23050g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f23051h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i11, AbstractC3985a.f20733r);
        this.f23052i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f23053j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        this.f23046c = typedArrayObtainStyledAttributes2.getString(typedArrayObtainStyledAttributes2.hasValue(3) ? 3 : 1);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: a */
    public final void m12208a() {
        String str;
        Typeface typeface = this.f23059p;
        int i11 = this.f23047d;
        if (typeface == null && (str = this.f23045b) != null) {
            this.f23059p = Typeface.create(str, i11);
        }
        if (this.f23059p == null) {
            int i12 = this.f23048e;
            if (i12 == 1) {
                this.f23059p = Typeface.SANS_SERIF;
            } else if (i12 == 2) {
                this.f23059p = Typeface.SERIF;
            } else if (i12 != 3) {
                this.f23059p = Typeface.DEFAULT;
            } else {
                this.f23059p = Typeface.MONOSPACE;
            }
            this.f23059p = Typeface.create(this.f23059p, i11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m12209b(Context context, AbstractC10258s8 abstractC10258s8) {
        if (!m12210c(context)) {
            m12208a();
        }
        int i11 = this.f23056m;
        if (i11 == 0) {
            this.f23057n = true;
        }
        if (this.f23057n) {
            abstractC10258s8.mo12205b(this.f23059p, true);
            return;
        }
        try {
            C4722c c4722c = new C4722c(this, abstractC10258s8);
            ThreadLocal threadLocal = AbstractC6559k.f28705a;
            if (context.isRestricted()) {
                c4722c.m14609a(-4);
            } else {
                AbstractC6559k.m14613b(context, i11, new TypedValue(), 0, c4722c, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f23057n = true;
            abstractC10258s8.mo12204a(1);
        } catch (Exception e2) {
            Log.d("TextAppearance", "Error loading font " + this.f23045b, e2);
            this.f23057n = true;
            abstractC10258s8.mo12204a(-3);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m12210c(Context context) {
        Context context2;
        Typeface typefaceM14613b;
        String string;
        Typeface typefaceCreate;
        if (this.f23057n) {
            return true;
        }
        int i11 = this.f23056m;
        if (i11 != 0) {
            ThreadLocal threadLocal = AbstractC6559k.f28705a;
            Typeface typefaceCreate2 = null;
            if (context.isRestricted()) {
                context2 = context;
                typefaceM14613b = null;
            } else {
                context2 = context;
                typefaceM14613b = AbstractC6559k.m14613b(context2, i11, new TypedValue(), 0, null, false, true);
            }
            if (typefaceM14613b != null) {
                this.f23059p = typefaceM14613b;
                this.f23057n = true;
                return true;
            }
            if (!this.f23058o) {
                this.f23058o = true;
                Resources resources = context2.getResources();
                int i12 = this.f23056m;
                if (i12 == 0 || !resources.getResourceTypeName(i12).equals("font")) {
                    string = null;
                    break;
                }
                try {
                    XmlResourceParser xml = resources.getXml(i12);
                    while (true) {
                        if (xml.getEventType() == 1) {
                            string = null;
                            break;
                        }
                        if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                            TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), AbstractC5624a.f25682b);
                            string = typedArrayObtainAttributes.getString(7);
                            typedArrayObtainAttributes.recycle();
                            break;
                        }
                        xml.next();
                        string = null;
                        break;
                    }
                } catch (Throwable unused) {
                }
                if (string != null && (typefaceCreate = Typeface.create(string, 0)) != Typeface.DEFAULT) {
                    typefaceCreate2 = Typeface.create(typefaceCreate, this.f23047d);
                }
            }
            if (typefaceCreate2 != null) {
                this.f23059p = typefaceCreate2;
                this.f23057n = true;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final void m12211d(Context context, TextPaint textPaint, AbstractC10258s8 abstractC10258s8) {
        Typeface typeface;
        if (m12210c(context) && this.f23057n && (typeface = this.f23059p) != null) {
            m12212e(context, textPaint, typeface);
            return;
        }
        m12208a();
        m12212e(context, textPaint, this.f23059p);
        m12209b(context, new C4723d(this, context, textPaint, abstractC10258s8));
    }

    /* JADX INFO: renamed from: e */
    public final void m12212e(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceM19539a = AbstractC10268t8.m19539a(context.getResources().getConfiguration(), typeface);
        if (typefaceM19539a != null) {
            typeface = typefaceM19539a;
        }
        textPaint.setTypeface(typeface);
        int i11 = (~typeface.getStyle()) & this.f23047d;
        textPaint.setFakeBoldText((i11 & 1) != 0);
        textPaint.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f23055l);
        textPaint.setFontVariationSettings(this.f23046c);
        if (this.f23052i) {
            textPaint.setLetterSpacing(this.f23053j);
        }
    }
}
