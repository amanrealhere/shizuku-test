package androidx.core.widget;

import android.graphics.Rect;

/* JADX INFO: renamed from: androidx.core.widget.j0 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0322j0 {
    void seslForceTopFadingEdgeClamped(int i11);

    Rect seslGetAvailableBounds();

    int seslGetGoToTopBottomPadding();

    int seslGetGoToTopDefaultBottomPadding();

    void seslHideGoToTop();

    boolean seslIsNestedScrollbarDragging();

    void seslSetAvailableBounds(Rect rect, boolean z9);

    void seslSetBottomScrollOffset(int i11);

    void seslSetGoToTopBottomPadding(int i11);

    void seslSetGoToTopSuppressed(boolean z9);

    void seslSetHoverBottomPadding(int i11);

    void seslSetHoverTopPadding(int i11);

    void seslSetScrollBarBottomOffset(int i11);

    void seslSetScrollBarTopOffset(int i11);

    void seslShowGoToTop();
}
