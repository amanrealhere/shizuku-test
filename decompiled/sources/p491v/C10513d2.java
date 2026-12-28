package p491v;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.collection.LongSparseArray;
import com.samsung.android.app.smartcapture.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p304m6.C7211p;

/* JADX INFO: renamed from: v.d2 */
/* JADX INFO: loaded from: classes.dex */
public final class C10513d2 {

    /* JADX INFO: renamed from: e */
    public static C10513d2 f42036e;

    /* JADX INFO: renamed from: a */
    public final WeakHashMap f42038a = new WeakHashMap(0);

    /* JADX INFO: renamed from: b */
    public TypedValue f42039b;

    /* JADX INFO: renamed from: c */
    public boolean f42040c;

    /* JADX INFO: renamed from: d */
    public static final PorterDuff.Mode f42035d = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: f */
    public static final C10507c2 f42037f = new C10507c2(6);

    /* JADX INFO: renamed from: a */
    public static synchronized C10513d2 m19799a() {
        try {
            if (f42036e == null) {
                f42036e = new C10513d2();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f42036e;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized PorterDuffColorFilter m19800e(int i11, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        C10507c2 c10507c2 = f42037f;
        c10507c2.getClass();
        int i12 = (31 + i11) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) c10507c2.m17290h(Integer.valueOf(mode.hashCode() + i12));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i11, mode);
        }
        return porterDuffColorFilter;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized Drawable m19801b(Context context, long j11) {
        LongSparseArray longSparseArray = (LongSparseArray) this.f42038a.get(context);
        if (longSparseArray == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) longSparseArray.get(j11);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            longSparseArray.remove(j11);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized Drawable m19802c(Context context, int i11) {
        return m19803d(context, i11, false);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized Drawable m19803d(Context context, int i11, boolean z9) {
        Drawable drawableM19801b;
        try {
            if (!this.f42040c) {
                this.f42040c = true;
                Drawable drawableM19802c = m19802c(context, R.drawable.abc_vector_test);
                if (drawableM19802c == null || (!(drawableM19802c instanceof C7211p) && !"android.graphics.drawable.VectorDrawable".equals(drawableM19802c.getClass().getName()))) {
                    this.f42040c = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            if (this.f42039b == null) {
                this.f42039b = new TypedValue();
            }
            TypedValue typedValue = this.f42039b;
            context.getResources().getValue(i11, typedValue, true);
            drawableM19801b = m19801b(context, (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data));
            Drawable drawable = null;
            if (drawableM19801b == null) {
                drawableM19801b = null;
            }
            if (drawableM19801b == null) {
                drawableM19801b = context.getDrawable(i11);
            }
            if (drawableM19801b != null) {
                synchronized (this) {
                    if (!z9) {
                        drawable = drawableM19801b;
                    }
                    drawableM19801b = drawable;
                }
            }
            if (drawableM19801b != null) {
                Rect rect = AbstractC10518e1.f42044a;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableM19801b;
    }
}
