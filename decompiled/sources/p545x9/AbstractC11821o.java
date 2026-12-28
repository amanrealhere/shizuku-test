package p545x9;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: x9.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11821o {
    /* JADX INFO: renamed from: a */
    public static View m21127a(View view, int i11) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View viewFindViewById = viewGroup.getChildAt(i12).findViewById(i11);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }
}
