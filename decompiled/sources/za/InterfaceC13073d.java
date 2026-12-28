package za;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.InterfaceC0322j0;
import p546xa.C12004u;

/* JADX INFO: renamed from: za.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC13073d {
    /* JADX INFO: renamed from: t */
    static boolean m22558t(View view) {
        CharSequence text;
        if (!(view instanceof ViewGroup)) {
            return !(view instanceof TextView) ? view.getClass() != View.class : !((text = ((TextView) view).getText()) == null || text.length() == 0);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int i11 = 0;
        while (true) {
            if (!(i11 < viewGroup.getChildCount())) {
                break;
            }
            int i12 = i11 + 1;
            View childAt = viewGroup.getChildAt(i11);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            if (childAt.getVisibility() != 0) {
                i11 = i12;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    default boolean mo22259a(int i11, int i12, int i13, int i14) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    default InterfaceC0322j0 mo22260b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    void mo15594c(C12004u c12004u);

    /* JADX INFO: renamed from: d */
    void mo15595d(C12004u c12004u);

    void dispose();
}
