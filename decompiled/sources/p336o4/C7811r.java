package p336o4;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p474u9.AbstractC10299x;

/* JADX INFO: renamed from: o4.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7811r extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a */
    public final Class f32620a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f32621b;

    public C7811r(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f32621b = new ArrayList();
        AbstractC10299x.m19558a(cls, "watcherClass cannot be null");
        this.f32620a = cls;
    }

    /* JADX INFO: renamed from: a */
    public final void m16544a() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f32621b;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((C7810q) arrayList.get(i11)).f32619b.incrementAndGet();
            i11++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final void m16545b() {
        m16548e();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f32621b;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((C7810q) arrayList.get(i11)).onTextChanged(this, 0, length(), length());
            i11++;
        }
    }

    /* JADX INFO: renamed from: c */
    public final C7810q m16546c(Object obj) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f32621b;
            if (i11 >= arrayList.size()) {
                return null;
            }
            C7810q c7810q = (C7810q) arrayList.get(i11);
            if (c7810q.f32618a == obj) {
                return c7810q;
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m16547d(Object obj) {
        if (obj != null) {
            return this.f32620a == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i11, int i12) {
        super.delete(i11, i12);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final void m16548e() {
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f32621b;
            if (i11 >= arrayList.size()) {
                return;
            }
            ((C7810q) arrayList.get(i11)).f32619b.decrementAndGet();
            i11++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        C7810q c7810qM16546c;
        if (m16547d(obj) && (c7810qM16546c = m16546c(obj)) != null) {
            obj = c7810qM16546c;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        C7810q c7810qM16546c;
        if (m16547d(obj) && (c7810qM16546c = m16546c(obj)) != null) {
            obj = c7810qM16546c;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        C7810q c7810qM16546c;
        if (m16547d(obj) && (c7810qM16546c = m16546c(obj)) != null) {
            obj = c7810qM16546c;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i11, int i12, Class cls) {
        if (this.f32620a != cls) {
            return super.getSpans(i11, i12, cls);
        }
        C7810q[] c7810qArr = (C7810q[]) super.getSpans(i11, i12, C7810q.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, c7810qArr.length);
        for (int i13 = 0; i13 < c7810qArr.length; i13++) {
            objArr[i13] = c7810qArr[i13].f32618a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i11, CharSequence charSequence) {
        super.insert(i11, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i11, int i12, Class cls) {
        if (cls == null || this.f32620a == cls) {
            cls = C7810q.class;
        }
        return super.nextSpanTransition(i11, i12, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        C7810q c7810qM16546c;
        if (m16547d(obj)) {
            c7810qM16546c = m16546c(obj);
            if (c7810qM16546c != null) {
                obj = c7810qM16546c;
            }
        } else {
            c7810qM16546c = null;
        }
        super.removeSpan(obj);
        if (c7810qM16546c != null) {
            this.f32621b.remove(c7810qM16546c);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i11, int i12, CharSequence charSequence) {
        replace(i11, i12, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i11, int i12, int i13) {
        if (m16547d(obj)) {
            C7810q c7810q = new C7810q(obj);
            this.f32621b.add(c7810q);
            obj = c7810q;
        }
        super.setSpan(obj, i11, i12, i13);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i11, int i12) {
        return new C7811r(this.f32620a, this, i11, i12);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i11, int i12) {
        super.delete(i11, i12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i11, CharSequence charSequence) {
        super.insert(i11, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i11, int i12, CharSequence charSequence, int i13, int i14) {
        replace(i11, i12, charSequence, i13, i14);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i11, CharSequence charSequence, int i12, int i13) {
        super.insert(i11, charSequence, i12, i13);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i11, int i12, CharSequence charSequence) {
        m16544a();
        super.replace(i11, i12, charSequence);
        m16548e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c11) {
        super.append(c11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i11, CharSequence charSequence, int i12, int i13) {
        super.insert(i11, charSequence, i12, i13);
        return this;
    }

    public C7811r(Class cls, C7811r c7811r, int i11, int i12) {
        super(c7811r, i11, i12);
        this.f32621b = new ArrayList();
        AbstractC10299x.m19558a(cls, "watcherClass cannot be null");
        this.f32620a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c11) {
        super.append(c11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c11) {
        super.append(c11);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i11, int i12, CharSequence charSequence, int i13, int i14) {
        m16544a();
        super.replace(i11, i12, charSequence, i13, i14);
        m16548e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i11, int i12) {
        super.append(charSequence, i11, i12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i11, int i12) {
        super.append(charSequence, i11, i12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i11, int i12) {
        super.append(charSequence, i11, i12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i11) {
        super.append(charSequence, obj, i11);
        return this;
    }
}
