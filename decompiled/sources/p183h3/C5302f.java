package p183h3;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.samsung.android.ocr.AbstractC2834b;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import p166g3.AbstractC5042a;

/* JADX INFO: renamed from: h3.f */
/* JADX INFO: loaded from: classes.dex */
public final class C5302f extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a */
    public AbstractC5299c f24552a;

    /* JADX INFO: renamed from: b */
    public boolean f24553b;

    /* JADX INFO: renamed from: c */
    public int f24554c;

    /* JADX INFO: renamed from: d */
    public int f24555d;

    /* JADX INFO: renamed from: e */
    public final int f24556e;

    /* JADX INFO: renamed from: f */
    public final int f24557f;

    /* JADX INFO: renamed from: g */
    public final int f24558g;

    /* JADX INFO: renamed from: h */
    public int f24559h;

    /* JADX INFO: renamed from: i */
    public int f24560i;

    /* JADX INFO: renamed from: j */
    public int f24561j;

    /* JADX INFO: renamed from: k */
    public View f24562k;

    /* JADX INFO: renamed from: l */
    public View f24563l;

    /* JADX INFO: renamed from: m */
    public boolean f24564m;

    /* JADX INFO: renamed from: n */
    public boolean f24565n;

    /* JADX INFO: renamed from: o */
    public boolean f24566o;

    /* JADX INFO: renamed from: p */
    public final Rect f24567p;

    public C5302f() {
        super(-2, -2);
        this.f24553b = false;
        this.f24554c = 0;
        this.f24555d = 0;
        this.f24556e = -1;
        this.f24557f = -1;
        this.f24558g = 0;
        this.f24559h = 0;
        this.f24567p = new Rect();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12758a(int i11) {
        if (i11 == 0) {
            return this.f24564m;
        }
        if (i11 != 1) {
            return false;
        }
        return this.f24565n;
    }

    /* JADX INFO: renamed from: b */
    public final void m12759b(AbstractC5299c abstractC5299c) {
        AbstractC5299c abstractC5299c2 = this.f24552a;
        if (abstractC5299c2 != abstractC5299c) {
            if (abstractC5299c2 != null) {
                abstractC5299c2.mo3694f();
            }
            this.f24552a = abstractC5299c;
            this.f24553b = true;
            if (abstractC5299c != null) {
                abstractC5299c.mo3693c(this);
            }
        }
    }

    public C5302f(Context context, AttributeSet attributeSet) {
        AbstractC5299c abstractC5299c;
        super(context, attributeSet);
        this.f24553b = false;
        this.f24554c = 0;
        this.f24555d = 0;
        this.f24556e = -1;
        this.f24557f = -1;
        this.f24558g = 0;
        this.f24559h = 0;
        this.f24567p = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5042a.f23754b);
        this.f24554c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f24557f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f24555d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f24556e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f24558g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f24559h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f24553b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f1445p2;
            if (TextUtils.isEmpty(string)) {
                abstractC5299c = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f1445p2;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f1447r2;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f1446q2);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC5299c = (AbstractC5299c) constructor.newInstance(context, attributeSet);
                } catch (Exception e2) {
                    throw new RuntimeException(AbstractC2834b.m8492i("Could not inflate Behavior subclass ", string), e2);
                }
            }
            this.f24552a = abstractC5299c;
        }
        typedArrayObtainStyledAttributes.recycle();
        AbstractC5299c abstractC5299c2 = this.f24552a;
        if (abstractC5299c2 != null) {
            abstractC5299c2.mo3693c(this);
        }
    }

    public C5302f(C5302f c5302f) {
        super((ViewGroup.MarginLayoutParams) c5302f);
        this.f24553b = false;
        this.f24554c = 0;
        this.f24555d = 0;
        this.f24556e = -1;
        this.f24557f = -1;
        this.f24558g = 0;
        this.f24559h = 0;
        this.f24567p = new Rect();
    }

    public C5302f(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f24553b = false;
        this.f24554c = 0;
        this.f24555d = 0;
        this.f24556e = -1;
        this.f24557f = -1;
        this.f24558g = 0;
        this.f24559h = 0;
        this.f24567p = new Rect();
    }

    public C5302f(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f24553b = false;
        this.f24554c = 0;
        this.f24555d = 0;
        this.f24556e = -1;
        this.f24557f = -1;
        this.f24558g = 0;
        this.f24559h = 0;
        this.f24567p = new Rect();
    }
}
