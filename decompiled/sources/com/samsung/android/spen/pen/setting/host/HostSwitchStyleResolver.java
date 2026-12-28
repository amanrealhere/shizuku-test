package com.samsung.android.spen.pen.setting.host;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u0017\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u001a"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostSwitchStyleResolver;", "", "<init>", "()V", "resolveRemoverLabelStyle", "Lcom/samsung/android/spen/pen/setting/host/RemoverLabelStyle;", "root", "Landroid/view/View;", "backend", "findTextView", "Landroid/widget/TextView;", "resolveThemeColor", "", "hostContext", "Landroid/content/Context;", "attr", "loadHostDrawable", "Landroid/graphics/drawable/Drawable;", "name", "", "loadHostDimensionPx", "resolveHostSwitchThumb", "resolveHostSwitchTrack", "resolveDimensionFromTheme", "isNightMode", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class HostSwitchStyleResolver {
    public static final HostSwitchStyleResolver INSTANCE = new HostSwitchStyleResolver();

    private HostSwitchStyleResolver() {
    }

    private final TextView findTextView(View root) {
        if (root instanceof TextView) {
            return (TextView) root;
        }
        if (!(root instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) root;
        int childCount = viewGroup.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            AbstractC6405j.m14277e(childAt, "getChildAt(...)");
            TextView textViewFindTextView = findTextView(childAt);
            if (textViewFindTextView != null) {
                return textViewFindTextView;
            }
        }
        return null;
    }

    private final boolean isNightMode(Context hostContext) {
        return (hostContext.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public final int loadHostDimensionPx(Context hostContext, String name) {
        AbstractC6405j.m14278f(hostContext, "hostContext");
        AbstractC6405j.m14278f(name, "name");
        int identifier = hostContext.getResources().getIdentifier(name, "dimen", hostContext.getPackageName());
        if (identifier != 0) {
            return hostContext.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public final Drawable loadHostDrawable(Context hostContext, String name) {
        AbstractC6405j.m14278f(hostContext, "hostContext");
        AbstractC6405j.m14278f(name, "name");
        int identifier = hostContext.getResources().getIdentifier(name, "drawable", hostContext.getPackageName());
        if (identifier == 0) {
            return null;
        }
        return hostContext.getDrawable(identifier);
    }

    public final int resolveDimensionFromTheme(Context hostContext, int attr) {
        AbstractC6405j.m14278f(hostContext, "hostContext");
        TypedValue typedValue = new TypedValue();
        if (hostContext.getTheme().resolveAttribute(attr, typedValue, true)) {
            return typedValue.resourceId != 0 ? hostContext.getResources().getDimensionPixelSize(typedValue.resourceId) : TypedValue.complexToDimensionPixelSize(typedValue.data, hostContext.getResources().getDisplayMetrics());
        }
        return 0;
    }

    public final Drawable resolveHostSwitchThumb(Context hostContext) {
        AbstractC6405j.m14278f(hostContext, "hostContext");
        return loadHostDrawable(hostContext, isNightMode(hostContext) ? "sesl_switch_thumb_selector_dark" : "sesl_switch_thumb_selector_light");
    }

    public final Drawable resolveHostSwitchTrack(Context hostContext) {
        AbstractC6405j.m14278f(hostContext, "hostContext");
        return loadHostDrawable(hostContext, isNightMode(hostContext) ? "sesl_switch_track_selector_dark" : "sesl_switch_track_selector_light");
    }

    public final RemoverLabelStyle resolveRemoverLabelStyle(View root, View backend) {
        AbstractC6405j.m14278f(root, "root");
        AbstractC6405j.m14278f(backend, "backend");
        TextView textViewFindTextView = findTextView(backend);
        if (textViewFindTextView == null) {
            return null;
        }
        return new RemoverLabelStyle(textViewFindTextView.getTextSize(), textViewFindTextView.getTextColors(), textViewFindTextView.getTypeface());
    }

    public final int resolveThemeColor(Context hostContext, int attr) {
        AbstractC6405j.m14278f(hostContext, "hostContext");
        TypedValue typedValue = new TypedValue();
        if (!hostContext.getTheme().resolveAttribute(attr, typedValue, true)) {
            return 0;
        }
        int i11 = typedValue.resourceId;
        return i11 != 0 ? hostContext.getColor(i11) : typedValue.data;
    }
}
