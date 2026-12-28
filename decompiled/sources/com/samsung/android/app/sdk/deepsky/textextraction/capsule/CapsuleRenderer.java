package com.samsung.android.app.sdk.deepsky.textextraction.capsule;

import android.view.View;
import android.widget.LinearLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.CapsuleEvent;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.CapsuleUpdateListener;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.CompositeCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.CompositeCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.ExpandableCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.ToggleCapsuleLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010J \u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleRenderer;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleUpdateListener;", "viewFactory", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleViewFactory;", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleViewFactory;)V", "renderedViews", "", "", "Landroid/view/View;", "drawCapsules", "", "capsules", "", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;", "parentLayout", "Landroid/widget/LinearLayout;", "addChildView", "capsule", "capsuleView", "onCapsuleUpdate", "event", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/CapsuleEvent;", "updateViews", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CapsuleRenderer implements CapsuleUpdateListener {
    private final Map<String, View> renderedViews;
    private final CapsuleViewFactory viewFactory;

    public CapsuleRenderer(CapsuleViewFactory viewFactory) {
        AbstractC6405j.m14278f(viewFactory, "viewFactory");
        this.viewFactory = viewFactory;
        this.renderedViews = new LinkedHashMap();
    }

    private final void addChildView(Capsule capsule, View capsuleView, LinearLayout parentLayout) {
        if (capsule instanceof CompositeCapsule) {
            List<Capsule> children = ((CompositeCapsule) capsule).getChildren();
            AbstractC6405j.m14276d(capsuleView, "null cannot be cast to non-null type com.samsung.android.app.sdk.deepsky.textextraction.capsule.ui.CompositeCapsuleLayout");
            CompositeCapsuleLayout compositeCapsuleLayout = (CompositeCapsuleLayout) capsuleView;
            int i11 = 0;
            for (Object obj : children) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    AbstractC7333p.m15785o();
                    throw null;
                }
                this.renderedViews.put(((Capsule) obj).getId(), compositeCapsuleLayout.getContainerLayout().getChildAt(i11));
                i11 = i12;
            }
        }
        parentLayout.addView(capsuleView);
        this.renderedViews.put(capsule.getId(), capsuleView);
    }

    private final void updateViews(CapsuleEvent event) {
        if (event instanceof CapsuleEvent.OnToggled) {
            CapsuleEvent.OnToggled onToggled = (CapsuleEvent.OnToggled) event;
            View view = this.renderedViews.get(onToggled.getCapsule().getId());
            if (view != null) {
                ToggleCapsuleLayout toggleCapsuleLayout = view instanceof ToggleCapsuleLayout ? (ToggleCapsuleLayout) view : null;
                if (toggleCapsuleLayout != null) {
                    toggleCapsuleLayout.handleToggleEvent(onToggled.getState());
                    return;
                }
                return;
            }
            return;
        }
        if (event instanceof CapsuleEvent.OnExpanded) {
            CapsuleEvent.OnExpanded onExpanded = (CapsuleEvent.OnExpanded) event;
            View view2 = this.renderedViews.get(onExpanded.getCapsule().getId());
            if (view2 != null) {
                ExpandableCapsuleLayout expandableCapsuleLayout = view2 instanceof ExpandableCapsuleLayout ? (ExpandableCapsuleLayout) view2 : null;
                if (expandableCapsuleLayout != null) {
                    expandableCapsuleLayout.handleExpandedEvent(onExpanded.getState(), false);
                }
            }
        }
    }

    public final void drawCapsules(List<? extends Capsule> capsules, LinearLayout parentLayout) {
        AbstractC6405j.m14278f(capsules, "capsules");
        AbstractC6405j.m14278f(parentLayout, "parentLayout");
        parentLayout.removeAllViews();
        this.renderedViews.clear();
        for (Capsule capsule : capsules) {
            addChildView(capsule, this.viewFactory.createView(capsule), parentLayout);
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.CapsuleUpdateListener
    public void onCapsuleUpdate(CapsuleEvent event) {
        AbstractC6405j.m14278f(event, "event");
        updateViews(event);
    }
}
