package p228j;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import java.lang.reflect.Constructor;
import p491v.C10511d0;
import p491v.C10571p;
import p491v.C10581r;
import p491v.C10586s;
import p600z.C12938f0;

/* JADX INFO: renamed from: j.j0 */
/* JADX INFO: loaded from: classes.dex */
public class C5945j0 {

    /* JADX INFO: renamed from: b */
    public static final Class[] f26717b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c */
    public static final int[] f26718c = {R.attr.onClick};

    /* JADX INFO: renamed from: d */
    public static final String[] f26719d = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: e */
    public static final C12938f0 f26720e = new C12938f0(0);

    /* JADX INFO: renamed from: a */
    public final Object[] f26721a = new Object[2];

    /* JADX INFO: renamed from: a */
    public C10571p mo3790a(Context context, AttributeSet attributeSet) {
        return new C10571p(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.autoCompleteTextViewStyle);
    }

    /* JADX INFO: renamed from: b */
    public C10581r mo3791b(Context context, AttributeSet attributeSet) {
        return new C10581r(context, attributeSet, com.samsung.android.app.smartcapture.R.attr.buttonStyle);
    }

    /* JADX INFO: renamed from: c */
    public C10586s mo3792c(Context context, AttributeSet attributeSet) {
        return new C10586s(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    public C10511d0 mo3793d(Context context, AttributeSet attributeSet) {
        return new C10511d0(context, attributeSet);
    }

    /* JADX INFO: renamed from: e */
    public AppCompatTextView mo3794e(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* JADX INFO: renamed from: f */
    public final View m13615f(Context context, String str, String str2) {
        String strConcat;
        C12938f0 c12938f0 = f26720e;
        Constructor constructor = (Constructor) c12938f0.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    strConcat = str2.concat(str);
                } catch (Exception unused) {
                    return null;
                }
            } else {
                strConcat = str;
            }
            constructor = Class.forName(strConcat, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f26717b);
            c12938f0.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f26721a);
    }
}
