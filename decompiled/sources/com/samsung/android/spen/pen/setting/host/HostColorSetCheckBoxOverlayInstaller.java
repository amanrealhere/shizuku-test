package com.samsung.android.spen.pen.setting.host;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.C3169R;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0010\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\b\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/spen/pen/setting/host/HostColorSetCheckBoxOverlayInstaller;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "contentView", "Landroid/view/View;", "hostContext", "Landroid/content/Context;", "<init>", "(Landroid/view/View;Landroid/content/Context;)V", "getContentView", "()Landroid/view/View;", "preDrawRegistered", "", "preDrawListener", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "attachListener", "com/samsung/android/spen/pen/setting/host/HostColorSetCheckBoxOverlayInstaller$attachListener$1", "Lcom/samsung/android/spen/pen/setting/host/HostColorSetCheckBoxOverlayInstaller$attachListener$1;", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "installItemClickInterceptor", "view", "registerPreDrawListener", "unregisterPreDrawListener", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class HostColorSetCheckBoxOverlayInstaller implements AutoCloseable {
    private final HostColorSetCheckBoxOverlayInstaller$attachListener$1 attachListener;
    private final View contentView;
    private final Context hostContext;
    private final ViewTreeObserver.OnPreDrawListener preDrawListener;
    private boolean preDrawRegistered;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View$OnAttachStateChangeListener, com.samsung.android.spen.pen.setting.host.HostColorSetCheckBoxOverlayInstaller$attachListener$1] */
    public HostColorSetCheckBoxOverlayInstaller(View contentView, Context hostContext) {
        AbstractC6405j.m14278f(contentView, "contentView");
        AbstractC6405j.m14278f(hostContext, "hostContext");
        this.contentView = contentView;
        this.hostContext = hostContext;
        this.preDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.samsung.android.spen.pen.setting.host.c
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return HostColorSetCheckBoxOverlayInstaller.preDrawListener$lambda$0(this.f18637a);
            }
        };
        ?? r5 = new View.OnAttachStateChangeListener() { // from class: com.samsung.android.spen.pen.setting.host.HostColorSetCheckBoxOverlayInstaller$attachListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                AbstractC6405j.m14278f(view, "view");
                this.this$0.registerPreDrawListener();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                AbstractC6405j.m14278f(view, "view");
                this.this$0.unregisterPreDrawListener();
            }
        };
        this.attachListener = r5;
        contentView.addOnAttachStateChangeListener(r5);
        if (contentView.isAttachedToWindow()) {
            registerPreDrawListener();
        }
    }

    private final void installItemClickInterceptor(View view) {
        AdapterView adapterView;
        final AdapterView.OnItemClickListener onItemClickListener;
        if (view instanceof AdapterView) {
            Object tag = view.getTag(C3169R.id.spen_host_color_set_item_click_overlay_applied);
            Boolean bool = Boolean.TRUE;
            if (!AbstractC6405j.m14274b(tag, bool) && (onItemClickListener = (adapterView = (AdapterView) view).getOnItemClickListener()) != null) {
                adapterView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.samsung.android.spen.pen.setting.host.b
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView adapterView2, View view2, int i11, long j11) {
                        HostColorSetCheckBoxOverlayInstaller.installItemClickInterceptor$lambda$1(onItemClickListener, adapterView2, view2, i11, j11);
                    }
                });
                view.setTag(C3169R.id.spen_host_color_set_item_click_overlay_applied, bool);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = viewGroup.getChildAt(i11);
                AbstractC6405j.m14277e(childAt, "getChildAt(...)");
                installItemClickInterceptor(childAt);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void installItemClickInterceptor$lambda$1(AdapterView.OnItemClickListener onItemClickListener, AdapterView adapterView, View view, int i11, long j11) {
        HostColorSetCheckBoxOverlay hostColorSetCheckBoxOverlay = HostColorSetCheckBoxOverlay.INSTANCE;
        AbstractC6405j.m14275c(view);
        hostColorSetCheckBoxOverlay.toggleHostCheckBox(view);
        onItemClickListener.onItemClick(adapterView, view, i11, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean preDrawListener$lambda$0(HostColorSetCheckBoxOverlayInstaller hostColorSetCheckBoxOverlayInstaller) {
        HostColorSetCheckBoxOverlay hostColorSetCheckBoxOverlay = HostColorSetCheckBoxOverlay.INSTANCE;
        hostColorSetCheckBoxOverlay.install(hostColorSetCheckBoxOverlayInstaller.contentView, hostColorSetCheckBoxOverlayInstaller.hostContext);
        hostColorSetCheckBoxOverlayInstaller.installItemClickInterceptor(hostColorSetCheckBoxOverlayInstaller.contentView);
        hostColorSetCheckBoxOverlay.sync(hostColorSetCheckBoxOverlayInstaller.contentView);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerPreDrawListener() {
        if (this.preDrawRegistered) {
            return;
        }
        ViewTreeObserver viewTreeObserver = this.contentView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(this.preDrawListener);
            this.preDrawRegistered = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterPreDrawListener() {
        if (this.preDrawRegistered) {
            ViewTreeObserver viewTreeObserver = this.contentView.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.preDrawListener);
            }
            this.preDrawRegistered = false;
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        unregisterPreDrawListener();
        this.contentView.removeOnAttachStateChangeListener(this.attachListener);
    }

    public final View getContentView() {
        return this.contentView;
    }
}
