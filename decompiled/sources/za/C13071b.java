package za;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.InterfaceC0322j0;
import androidx.core.widget.InterfaceC0328o;
import androidx.core.widget.NestedScrollView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import p359ow.C8056e;
import p458ta.InterfaceC9782a;
import p495v3.AbstractC10659a;
import p546xa.C12004u;

/* JADX INFO: renamed from: za.b */
/* JADX INFO: loaded from: classes.dex */
public final class C13071b implements InterfaceC13073d, InterfaceC9782a {

    /* JADX INFO: renamed from: a */
    public final WeakReference f48240a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f48241b;

    /* JADX INFO: renamed from: c */
    public boolean f48242c;

    /* JADX INFO: renamed from: d */
    public final C13070a f48243d;

    public C13071b(NestedScrollView view) {
        AbstractC6405j.m14278f(view, "view");
        this.f48240a = new WeakReference(view);
        this.f48241b = new ArrayList();
        C13070a c13070a = new C13070a(this);
        this.f48243d = c13070a;
        InterfaceC0328o c8056e = new C8056e(26, this);
        AbstractC10659a.m20000a(this, "init " + this + ", view=" + view);
        view.addOnScrollChangeListener(c13070a);
        view.seslSetOnFastScrollListener(c8056e);
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: a */
    public final boolean mo22259a(int i11, int i12, int i13, int i14) {
        NestedScrollView nestedScrollView = (NestedScrollView) this.f48240a.get();
        if (nestedScrollView != null) {
            if (nestedScrollView.getChildCount() != 0) {
                View childAt = nestedScrollView.getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (viewGroup.getChildCount() >= 2) {
                        int childCount = viewGroup.getChildCount() - 1;
                        View childAt2 = null;
                        View childAt3 = null;
                        while (true) {
                            if (-1 >= childCount) {
                                childCount = 0;
                                break;
                            }
                            childAt3 = viewGroup.getChildAt(childCount);
                            if (childAt3 != null && childAt3.getVisibility() == 0) {
                                break;
                            }
                            childCount--;
                        }
                        if (childAt3 != null) {
                            if (InterfaceC13073d.m22558t(childAt3)) {
                                for (int i15 = childCount - 1; -1 < i15; i15--) {
                                    childAt2 = viewGroup.getChildAt(i15);
                                    if (childAt2 != null && childAt2.getVisibility() == 0) {
                                        break;
                                    }
                                }
                                childAt3 = childAt2;
                            }
                            if (childAt3 != null) {
                                if (childAt3.getBottom() <= viewGroup.getTop() + viewGroup.getHeight()) {
                                    Rect rectSeslGetAvailableBounds = nestedScrollView.seslGetAvailableBounds();
                                    if (viewGroup.getTop() + childAt3.getBottom() <= (rectSeslGetAvailableBounds != null ? rectSeslGetAvailableBounds.bottom : 0) + i13) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: b */
    public final InterfaceC0322j0 mo22260b() {
        return (NestedScrollView) this.f48240a.get();
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: c */
    public final void mo15594c(C12004u listener) {
        AbstractC6405j.m14278f(listener, "listener");
        Iterator it = this.f48241b.iterator();
        while (it.hasNext()) {
            C12004u c12004u = (C12004u) ((WeakReference) it.next()).get();
            if (c12004u == null) {
                it.remove();
            } else if (c12004u == listener) {
                it.remove();
                return;
            }
        }
    }

    @Override // za.InterfaceC13073d
    /* JADX INFO: renamed from: d */
    public final void mo15595d(C12004u listener) {
        AbstractC6405j.m14278f(listener, "listener");
        ArrayList arrayList = this.f48241b;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == listener) {
                    return;
                }
            }
        }
        arrayList.add(new WeakReference(listener));
    }

    @Override // za.InterfaceC13073d
    public final void dispose() {
        AbstractC10659a.m20000a(this, "dispose " + this);
        NestedScrollView nestedScrollView = (NestedScrollView) this.f48240a.get();
        if (nestedScrollView != null) {
            nestedScrollView.removeOnScrollChangeListener(this.f48243d);
            nestedScrollView.seslSetOnFastScrollListener(null);
        }
        this.f48241b.clear();
        this.f48242c = false;
    }

    @Override // p458ta.InterfaceC9782a
    public final String getLogTag() {
        return "FloatingNestedScrollViewAdapter";
    }
}
