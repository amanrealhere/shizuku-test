package com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types;

import android.net.Uri;
import com.samsung.android.app.bixby2.Constants;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.data.CapsuleActionType;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.Prioritized;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.event.UnifiedCapsuleListener;
import com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.state.ExpandState;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012&\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00110\u00100\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0016\u0012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\rX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R4\u0010\u000e\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00110\u00100\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010\u0013\u001a\u00020\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00120\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,¨\u0006."}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/AiSuggestionCapsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/types/ExpandableCapsule;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/Prioritized;", "id", "", "title", "actionType", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "icon", "Landroid/net/Uri;", "listener", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;", "currentState", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ExpandState;", Constants.BixbyResponse.CONTENTS, "", "Lkotlin/Pair;", "Lkotlin/Function0;", "", "priority", "", "onClickBack", "Lkotlin/Function1;", "onClickNext", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;Landroid/net/Uri;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ExpandState;Ljava/util/Map;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getId", "()Ljava/lang/String;", DynamicActionBarProvider.METHOD_GET_DATA, "getActionType", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/data/CapsuleActionType;", "getIcon", "()Landroid/net/Uri;", "getListener", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/event/UnifiedCapsuleListener;", "getCurrentState", "()Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ExpandState;", "setCurrentState", "(Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ExpandState;)V", "getContents", "()Ljava/util/Map;", "getPriority", "()I", "getOnClickBack", "()Lkotlin/jvm/functions/Function1;", "getOnClickNext", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class AiSuggestionCapsule extends ExpandableCapsule implements Prioritized {
    private final CapsuleActionType actionType;
    private final Map<String, Pair> contents;
    private ExpandState currentState;
    private final Uri icon;
    private final String id;
    private final UnifiedCapsuleListener listener;
    private final Function1 onClickBack;
    private final Function1 onClickNext;
    private final int priority;
    private final String title;

    public /* synthetic */ AiSuggestionCapsule(String str, String str2, CapsuleActionType capsuleActionType, Uri uri, UnifiedCapsuleListener unifiedCapsuleListener, ExpandState expandState, Map map, int i11, Function1 function1, Function1 function2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, capsuleActionType, uri, unifiedCapsuleListener, (i12 & 32) != 0 ? ExpandState.Collapsed.INSTANCE : expandState, map, (i12 & 128) != 0 ? 10 : i11, function1, function2);
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule, com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule
    public CapsuleActionType getActionType() {
        return this.actionType;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule
    public Map<String, Pair> getContents() {
        return this.contents;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule
    public ExpandState getCurrentState() {
        return this.currentState;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule
    public Uri getIcon() {
        return this.icon;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule, com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.Capsule
    public String getId() {
        return this.id;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule
    public UnifiedCapsuleListener getListener() {
        return this.listener;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule
    public Function1 getOnClickBack() {
        return this.onClickBack;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule
    public Function1 getOnClickNext() {
        return this.onClickNext;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.Prioritized
    public int getPriority() {
        return this.priority;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule
    public String getTitle() {
        return this.title;
    }

    @Override // com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.types.ExpandableCapsule
    public void setCurrentState(ExpandState expandState) {
        AbstractC6405j.m14278f(expandState, "<set-?>");
        this.currentState = expandState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AiSuggestionCapsule(String id2, String title, CapsuleActionType actionType, Uri icon, UnifiedCapsuleListener listener, ExpandState currentState, Map<String, ? extends Pair> contents, int i11, Function1 onClickBack, Function1 onClickNext) {
        super(id2, title, actionType, icon, listener, currentState, contents, onClickBack, onClickNext);
        AbstractC6405j.m14278f(id2, "id");
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(actionType, "actionType");
        AbstractC6405j.m14278f(icon, "icon");
        AbstractC6405j.m14278f(listener, "listener");
        AbstractC6405j.m14278f(currentState, "currentState");
        AbstractC6405j.m14278f(contents, "contents");
        AbstractC6405j.m14278f(onClickBack, "onClickBack");
        AbstractC6405j.m14278f(onClickNext, "onClickNext");
        this.id = id2;
        this.title = title;
        this.actionType = actionType;
        this.icon = icon;
        this.listener = listener;
        this.currentState = currentState;
        this.contents = contents;
        this.priority = i11;
        this.onClickBack = onClickBack;
        this.onClickNext = onClickNext;
    }
}
