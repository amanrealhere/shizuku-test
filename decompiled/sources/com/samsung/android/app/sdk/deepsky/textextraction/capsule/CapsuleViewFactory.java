package com.samsung.android.app.sdk.deepsky.textextraction.capsule;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.CompositeCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.SimpleCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ToggleCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ViewTableCapsule;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.CapsuleColor;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.CompositeCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.ExpandableCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.SimpleCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.ToggleCapsuleLayout;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.p057ui.ViewTableCapsuleLayout;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/CapsuleViewFactory;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "capsuleColor", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;)V", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/SimpleCapsule;", "capsule", "Landroid/view/View;", "createSimpleCapsuleView", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/SimpleCapsule;)Landroid/view/View;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ToggleCapsule;", "createToggleCapsuleView", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ToggleCapsule;)Landroid/view/View;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ExpandableCapsule;", "createExpandableCapsuleView", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ExpandableCapsule;)Landroid/view/View;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ViewTableCapsule;", "createViewTableCapsuleView", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ViewTableCapsule;)Landroid/view/View;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/CompositeCapsule;", "createCompositeCapsuleView", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/CompositeCapsule;)Landroid/view/View;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;", "capsuleModel", "createView", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/Capsule;)Landroid/view/View;", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "getCapsuleColor", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;", "setCapsuleColor", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/ui/CapsuleColor;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "getInflater", "()Landroid/view/LayoutInflater;", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class CapsuleViewFactory {
    private CapsuleColor capsuleColor;
    private final Context context;
    private final LayoutInflater inflater;

    public CapsuleViewFactory(Context context, CapsuleColor capsuleColor) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(capsuleColor, "capsuleColor");
        this.context = context;
        this.capsuleColor = capsuleColor;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        AbstractC6405j.m14277e(layoutInflaterFrom, "from(...)");
        this.inflater = layoutInflaterFrom;
    }

    private final View createCompositeCapsuleView(CompositeCapsule capsule) {
        CompositeCapsuleLayout compositeCapsuleLayout = new CompositeCapsuleLayout(this.context, null, 0, 6, null);
        compositeCapsuleLayout.bind(this.capsuleColor);
        Iterator<T> it = capsule.getChildren().iterator();
        while (it.hasNext()) {
            compositeCapsuleLayout.addCapsuleView(createView((Capsule) it.next()));
        }
        compositeCapsuleLayout.ignoreMarginOfLastAddedView();
        return compositeCapsuleLayout;
    }

    private final View createExpandableCapsuleView(ExpandableCapsule capsule) {
        ExpandableCapsuleLayout expandableCapsuleLayout = new ExpandableCapsuleLayout(this.context, null, 0, 6, null);
        expandableCapsuleLayout.bind(capsule, this.capsuleColor);
        return expandableCapsuleLayout;
    }

    private final View createSimpleCapsuleView(SimpleCapsule capsule) {
        SimpleCapsuleLayout simpleCapsuleLayout = new SimpleCapsuleLayout(this.context, null, 0, 6, null);
        simpleCapsuleLayout.bind(capsule, this.capsuleColor);
        return simpleCapsuleLayout;
    }

    private final View createToggleCapsuleView(ToggleCapsule capsule) {
        ToggleCapsuleLayout toggleCapsuleLayout = new ToggleCapsuleLayout(this.context, null, 0, 6, null);
        toggleCapsuleLayout.bind(capsule, this.capsuleColor);
        return toggleCapsuleLayout;
    }

    private final View createViewTableCapsuleView(ViewTableCapsule capsule) {
        ViewTableCapsuleLayout viewTableCapsuleLayout = new ViewTableCapsuleLayout(this.context, null, 0, 6, null);
        viewTableCapsuleLayout.bind(capsule, this.capsuleColor);
        return viewTableCapsuleLayout;
    }

    public final View createView(Capsule capsuleModel) {
        AbstractC6405j.m14278f(capsuleModel, "capsuleModel");
        if (capsuleModel instanceof SimpleCapsule) {
            return createSimpleCapsuleView((SimpleCapsule) capsuleModel);
        }
        if (capsuleModel instanceof ToggleCapsule) {
            return createToggleCapsuleView((ToggleCapsule) capsuleModel);
        }
        if (capsuleModel instanceof ExpandableCapsule) {
            return createExpandableCapsuleView((ExpandableCapsule) capsuleModel);
        }
        if (capsuleModel instanceof CompositeCapsule) {
            return createCompositeCapsuleView((CompositeCapsule) capsuleModel);
        }
        if (capsuleModel instanceof ViewTableCapsule) {
            return createViewTableCapsuleView((ViewTableCapsule) capsuleModel);
        }
        throw new IllegalArgumentException("inflating unsupported capsule type!");
    }
}
