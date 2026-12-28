package com.samsung.android.spen.pen.setting.host;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.CheckBox;
import com.samsung.android.spen.C3169R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0002J\u0018\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostColorSetCheckBoxOverlay;", "", "<init>", "()V", "TAG", "", "COLOR_SET_ITEM_CONTENT_ID_NAME", "install", "", "root", "Landroid/view/View;", "hostContext", "Landroid/content/Context;", "sync", "", "toggleHostCheckBox", "", "collectTargets", "view", "out", "", "Landroid/widget/CheckBox;", "isColorSetCheckBox", "wrap", "backend", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class HostColorSetCheckBoxOverlay {
    private static final String COLOR_SET_ITEM_CONTENT_ID_NAME = "item_content";
    public static final HostColorSetCheckBoxOverlay INSTANCE = new HostColorSetCheckBoxOverlay();
    private static final String TAG = "HostColorSetOverlay";

    private HostColorSetCheckBoxOverlay() {
    }

    private final void collectTargets(View view, List<CheckBox> out) {
        if (view instanceof HostCheckBoxOverlayView) {
            return;
        }
        if ((view instanceof CheckBox) && !AbstractC6405j.m14274b(view.getTag(C3169R.id.spen_host_color_set_checkbox_overlay_applied), Boolean.TRUE) && isColorSetCheckBox(view)) {
            out.add(view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                AbstractC6405j.m14277e(childAt, "getChildAt(...)");
                collectTargets(childAt, out);
            }
        }
    }

    private final boolean isColorSetCheckBox(View view) {
        Object objM20541a;
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 == null || view2.getId() == -1) {
            return false;
        }
        try {
            objM20541a = Boolean.valueOf(AbstractC6405j.m14274b(view2.getResources().getResourceEntryName(view2.getId()), COLOR_SET_ITEM_CONTENT_ID_NAME));
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objM20541a instanceof C6864m) {
            objM20541a = obj;
        }
        return ((Boolean) objM20541a).booleanValue();
    }

    private final void wrap(CheckBox backend, Context hostContext) {
        int iIndexOfChild;
        ViewParent parent = backend.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null && (iIndexOfChild = viewGroup.indexOfChild(backend)) >= 0) {
            HostCheckBoxOverlayView hostCheckBoxOverlayView = new HostCheckBoxOverlayView(hostContext, backend);
            hostCheckBoxOverlayView.setLayoutParams(backend.getLayoutParams());
            viewGroup.removeView(backend);
            hostCheckBoxOverlayView.addBackend();
            viewGroup.addView(hostCheckBoxOverlayView, iIndexOfChild);
            backend.setTag(C3169R.id.spen_host_color_set_checkbox_overlay_applied, Boolean.TRUE);
        }
    }

    public final int install(View root, Context hostContext) {
        AbstractC6405j.m14278f(root, "root");
        AbstractC6405j.m14278f(hostContext, "hostContext");
        ArrayList arrayList = new ArrayList();
        collectTargets(root, arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            INSTANCE.wrap((CheckBox) it.next(), hostContext);
        }
        if (!arrayList.isEmpty()) {
            Log.i(TAG, "Applied overlay to " + arrayList.size() + " color-set check box(es)");
        }
        return arrayList.size();
    }

    public final void sync(View root) {
        AbstractC6405j.m14278f(root, "root");
        if (root instanceof HostCheckBoxOverlayView) {
            HostCheckBoxOverlayView.syncState$default((HostCheckBoxOverlayView) root, false, 1, null);
            return;
        }
        if (root instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) root;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                AbstractC6405j.m14277e(childAt, "getChildAt(...)");
                sync(childAt);
            }
        }
    }

    public final boolean toggleHostCheckBox(View root) {
        AbstractC6405j.m14278f(root, "root");
        if (root instanceof HostCheckBoxOverlayView) {
            ((HostCheckBoxOverlayView) root).toggleFromUser();
            return true;
        }
        if (root instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) root;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                AbstractC6405j.m14277e(childAt, "getChildAt(...)");
                if (toggleHostCheckBox(childAt)) {
                    return true;
                }
            }
        }
        return false;
    }
}
