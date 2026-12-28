package p545x9;

import android.content.res.Resources;
import android.view.View;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: x9.n9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11819n9 {
    /* JADX INFO: renamed from: a */
    public static final String m21124a(View view) {
        String str;
        AbstractC6405j.m14278f(view, "<this>");
        if (view.getId() != -1) {
            try {
                str = "#" + view.getResources().getResourceEntryName(view.getId());
            } catch (Resources.NotFoundException unused) {
                str = "#0x" + Integer.toHexString(view.getId());
            }
        } else {
            str = "";
        }
        return view.getClass().getSimpleName() + str + '@' + Integer.toHexString(System.identityHashCode(view)) + ' ' + view.getWidth() + 'x' + view.getHeight() + " vis=" + view.getVisibility() + " attached=" + view.isAttachedToWindow() + " laidOut=" + view.isLaidOut();
    }
}
