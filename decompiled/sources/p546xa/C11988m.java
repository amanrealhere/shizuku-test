package p546xa;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import p578y9.AbstractC12308ac;

/* JADX INFO: renamed from: xa.m */
/* JADX INFO: loaded from: classes.dex */
public final class C11988m extends FrameLayout {
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int childCount = getChildCount();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt instanceof C12009w0) {
                C12009w0 c12009w0 = (C12009w0) childAt;
                if (c12009w0.getWidth() > 0 && c12009w0.getHeight() > 0) {
                    linkedHashMap.put(childAt, new Rect(c12009w0.getLeft(), c12009w0.getTop(), c12009w0.getRight(), c12009w0.getBottom()));
                }
            }
        }
        super.onLayout(z9, i11, i12, i13, i14);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            AbstractC12308ac.m21838b((Rect) entry.getValue(), (View) entry.getKey());
        }
    }
}
