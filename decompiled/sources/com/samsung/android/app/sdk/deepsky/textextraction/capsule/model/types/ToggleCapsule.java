package com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types;

import android.net.Uri;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.CapsuleEvent;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.UnifiedCapsuleListener;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.state.ToggleState;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\b\u0010\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u001c\u001a\u00020\u001dR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ToggleCapsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/SingleActionCapsule;", "id", "", "title", "actionType", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "icon", "Landroid/net/Uri;", "listener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;", "currentState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;Landroid/net/Uri;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState;)V", "getId", "()Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "getActionType", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "getIcon", "()Landroid/net/Uri;", "getListener", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;", "getCurrentState", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState;", "setCurrentState", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState;)V", "toggle", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class ToggleCapsule extends SingleActionCapsule {
    private final CapsuleActionType actionType;
    private ToggleState currentState;
    private final Uri icon;
    private final String id;
    private final UnifiedCapsuleListener listener;
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleCapsule(String id2, String title, CapsuleActionType actionType, Uri icon, UnifiedCapsuleListener listener, ToggleState currentState) {
        super(id2, title, actionType, icon, listener);
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(actionType, "actionType");
        AbstractC6405j.m14278f(icon, "icon");
        AbstractC6405j.m14278f(listener, "listener");
        AbstractC6405j.m14278f(currentState, "currentState");
        this.id = id2;
        this.title = title;
        this.actionType = actionType;
        this.icon = icon;
        this.listener = listener;
        this.currentState = currentState;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule
    public abstract CapsuleActionType getActionType();

    public abstract ToggleState getCurrentState();

    public abstract Uri getIcon();

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule
    public abstract String getId();

    public abstract UnifiedCapsuleListener getListener();

    public abstract String getTitle();

    public abstract void setCurrentState(ToggleState toggleState);

    public final void toggle() {
        ToggleState toggleState;
        ToggleState currentState = getCurrentState();
        if (currentState instanceof ToggleState.C2170On) {
            toggleState = ToggleState.Off.INSTANCE;
        } else {
            if (!(currentState instanceof ToggleState.Off)) {
                throw new C0436e0(7);
            }
            toggleState = ToggleState.C2170On.INSTANCE;
        }
        getListener().onCapsuleEvent(new CapsuleEvent.OnToggled(this, toggleState));
    }
}
