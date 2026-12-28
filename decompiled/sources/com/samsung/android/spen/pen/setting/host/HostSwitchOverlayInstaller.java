package com.samsung.android.spen.pen.setting.host;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostSwitchOverlayInstaller;", "", "<init>", "()V", "installWhenReady", "", "contentView", "Landroid/view/View;", "hostContext", "Landroid/content/Context;", "switchIdAllowlist", "", "", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class HostSwitchOverlayInstaller {
    public static final HostSwitchOverlayInstaller INSTANCE = new HostSwitchOverlayInstaller();

    private HostSwitchOverlayInstaller() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installWhenReady$registerPreDrawListener(Ref$BooleanRef ref$BooleanRef, C6415t c6415t, View view) {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener;
        if (ref$BooleanRef.f28135a || (onPreDrawListener = (ViewTreeObserver.OnPreDrawListener) c6415t.f28155a) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
            ref$BooleanRef.f28135a = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installWhenReady$teardown(C6415t c6415t, C6415t c6415t2, View view, Ref$BooleanRef ref$BooleanRef) {
        installWhenReady$unregisterPreDrawListener(c6415t2, view, ref$BooleanRef);
        View.OnAttachStateChangeListener onAttachStateChangeListener = (View.OnAttachStateChangeListener) c6415t.f28155a;
        if (onAttachStateChangeListener != null) {
            view.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        c6415t.f28155a = null;
        c6415t2.f28155a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installWhenReady$unregisterPreDrawListener(C6415t c6415t, View view, Ref$BooleanRef ref$BooleanRef) {
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = (ViewTreeObserver.OnPreDrawListener) c6415t.f28155a;
        if (onPreDrawListener == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        }
        ref$BooleanRef.f28135a = false;
    }

    public final void installWhenReady(final View contentView, final Context hostContext, final Set<String> switchIdAllowlist) {
        AbstractC6405j.m14278f(contentView, "contentView");
        AbstractC6405j.m14278f(hostContext, "hostContext");
        AbstractC6405j.m14278f(switchIdAllowlist, "switchIdAllowlist");
        final C6415t c6415t = new C6415t();
        final C6415t c6415t2 = new C6415t();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        installWhenReady$teardown(c6415t2, c6415t, contentView, ref$BooleanRef);
        c6415t.f28155a = new ViewTreeObserver.OnPreDrawListener() { // from class: com.samsung.android.spen.pen.setting.host.HostSwitchOverlayInstaller.installWhenReady.1
            private int passCount;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                boolean z9 = true;
                if (!contentView.isAttachedToWindow()) {
                    HostSwitchOverlayInstaller.installWhenReady$teardown(c6415t2, c6415t, contentView, ref$BooleanRef);
                    return true;
                }
                HostSwitchOverlay hostSwitchOverlay = HostSwitchOverlay.INSTANCE;
                if (!hostSwitchOverlay.isFullyApplied(contentView, switchIdAllowlist)) {
                    hostSwitchOverlay.install(contentView, hostContext, switchIdAllowlist);
                }
                this.passCount++;
                if (!hostSwitchOverlay.isFullyApplied(contentView, switchIdAllowlist) && this.passCount < 6) {
                    z9 = false;
                }
                if (z9) {
                    HostSwitchOverlayInstaller.installWhenReady$teardown(c6415t2, c6415t, contentView, ref$BooleanRef);
                }
                return z9;
            }
        };
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.samsung.android.spen.pen.setting.host.HostSwitchOverlayInstaller.installWhenReady.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                AbstractC6405j.m14278f(view, "view");
                HostSwitchOverlayInstaller.installWhenReady$registerPreDrawListener(ref$BooleanRef, c6415t, contentView);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                AbstractC6405j.m14278f(view, "view");
                HostSwitchOverlayInstaller.installWhenReady$unregisterPreDrawListener(c6415t, contentView, ref$BooleanRef);
            }
        };
        c6415t2.f28155a = onAttachStateChangeListener;
        contentView.addOnAttachStateChangeListener(onAttachStateChangeListener);
        if (contentView.isAttachedToWindow()) {
            installWhenReady$registerPreDrawListener(ref$BooleanRef, c6415t, contentView);
        }
    }
}
