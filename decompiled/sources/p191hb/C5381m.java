package p191hb;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import p089da.AbstractC3985a;
import p522w9.AbstractC11197n1;
import p522w9.AbstractC11216o1;

/* JADX INFO: renamed from: hb.m */
/* JADX INFO: loaded from: classes.dex */
public final class C5381m {

    /* JADX INFO: renamed from: a */
    public AbstractC11197n1 f24964a = new C5379k();

    /* JADX INFO: renamed from: b */
    public AbstractC11197n1 f24965b = new C5379k();

    /* JADX INFO: renamed from: c */
    public AbstractC11197n1 f24966c = new C5379k();

    /* JADX INFO: renamed from: d */
    public AbstractC11197n1 f24967d = new C5379k();

    /* JADX INFO: renamed from: e */
    public InterfaceC5372d f24968e = new C5369a(0.0f);

    /* JADX INFO: renamed from: f */
    public InterfaceC5372d f24969f = new C5369a(0.0f);

    /* JADX INFO: renamed from: g */
    public InterfaceC5372d f24970g = new C5369a(0.0f);

    /* JADX INFO: renamed from: h */
    public InterfaceC5372d f24971h = new C5369a(0.0f);

    /* JADX INFO: renamed from: i */
    public C5374f f24972i;

    /* JADX INFO: renamed from: j */
    public C5374f f24973j;

    /* JADX INFO: renamed from: k */
    public C5374f f24974k;

    /* JADX INFO: renamed from: l */
    public C5374f f24975l;

    public C5381m() {
        int i11 = 0;
        this.f24972i = new C5374f(i11);
        this.f24973j = new C5374f(i11);
        this.f24974k = new C5374f(i11);
        this.f24975l = new C5374f(i11);
    }

    /* JADX INFO: renamed from: a */
    public static C5380l m12893a(Context context, int i11, int i12, C5369a c5369a) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i11);
        if (i12 != 0) {
            contextThemeWrapper.getTheme().applyStyle(i12, true);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(AbstractC3985a.f20737v);
        try {
            int i13 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i14 = typedArrayObtainStyledAttributes.getInt(3, i13);
            int i15 = typedArrayObtainStyledAttributes.getInt(4, i13);
            int i16 = typedArrayObtainStyledAttributes.getInt(2, i13);
            int i17 = typedArrayObtainStyledAttributes.getInt(1, i13);
            InterfaceC5372d interfaceC5372dM12895c = m12895c(typedArrayObtainStyledAttributes, 5, c5369a);
            InterfaceC5372d interfaceC5372dM12895c2 = m12895c(typedArrayObtainStyledAttributes, 8, interfaceC5372dM12895c);
            InterfaceC5372d interfaceC5372dM12895c3 = m12895c(typedArrayObtainStyledAttributes, 9, interfaceC5372dM12895c);
            InterfaceC5372d interfaceC5372dM12895c4 = m12895c(typedArrayObtainStyledAttributes, 7, interfaceC5372dM12895c);
            InterfaceC5372d interfaceC5372dM12895c5 = m12895c(typedArrayObtainStyledAttributes, 6, interfaceC5372dM12895c);
            C5380l c5380l = new C5380l();
            c5380l.f24952a = AbstractC11216o1.m20512a(i14);
            c5380l.f24956e = interfaceC5372dM12895c2;
            c5380l.f24953b = AbstractC11216o1.m20512a(i15);
            c5380l.f24957f = interfaceC5372dM12895c3;
            c5380l.f24954c = AbstractC11216o1.m20512a(i16);
            c5380l.f24958g = interfaceC5372dM12895c4;
            c5380l.f24955d = AbstractC11216o1.m20512a(i17);
            c5380l.f24959h = interfaceC5372dM12895c5;
            return c5380l;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: b */
    public static C5380l m12894b(Context context, AttributeSet attributeSet, int i11, int i12) {
        C5369a c5369a = new C5369a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3985a.f20731p, i11, i12);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return m12893a(context, resourceId, resourceId2, c5369a);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC5372d m12895c(TypedArray typedArray, int i11, InterfaceC5372d interfaceC5372d) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i11);
        if (typedValuePeekValue != null) {
            int i12 = typedValuePeekValue.type;
            if (i12 == 5) {
                return new C5369a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i12 == 6) {
                return new C5378j(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return interfaceC5372d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12896d() {
        return (this.f24965b instanceof C5379k) && (this.f24964a instanceof C5379k) && (this.f24966c instanceof C5379k) && (this.f24967d instanceof C5379k);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m12897e(RectF rectF) {
        boolean z9 = this.f24975l.getClass().equals(C5374f.class) && this.f24973j.getClass().equals(C5374f.class) && this.f24972i.getClass().equals(C5374f.class) && this.f24974k.getClass().equals(C5374f.class);
        float fMo12868a = this.f24968e.mo12868a(rectF);
        return z9 && ((this.f24969f.mo12868a(rectF) > fMo12868a ? 1 : (this.f24969f.mo12868a(rectF) == fMo12868a ? 0 : -1)) == 0 && (this.f24971h.mo12868a(rectF) > fMo12868a ? 1 : (this.f24971h.mo12868a(rectF) == fMo12868a ? 0 : -1)) == 0 && (this.f24970g.mo12868a(rectF) > fMo12868a ? 1 : (this.f24970g.mo12868a(rectF) == fMo12868a ? 0 : -1)) == 0) && m12896d();
    }

    /* JADX INFO: renamed from: f */
    public final C5380l m12898f() {
        C5380l c5380l = new C5380l();
        c5380l.f24952a = this.f24964a;
        c5380l.f24953b = this.f24965b;
        c5380l.f24954c = this.f24966c;
        c5380l.f24955d = this.f24967d;
        c5380l.f24956e = this.f24968e;
        c5380l.f24957f = this.f24969f;
        c5380l.f24958g = this.f24970g;
        c5380l.f24959h = this.f24971h;
        c5380l.f24960i = this.f24972i;
        c5380l.f24961j = this.f24973j;
        c5380l.f24962k = this.f24974k;
        c5380l.f24963l = this.f24975l;
        return c5380l;
    }

    public final String toString() {
        return "[" + this.f24968e + ArcCommonLog.TAG_COMMA + this.f24969f + ArcCommonLog.TAG_COMMA + this.f24970g + ArcCommonLog.TAG_COMMA + this.f24971h + "]";
    }
}
