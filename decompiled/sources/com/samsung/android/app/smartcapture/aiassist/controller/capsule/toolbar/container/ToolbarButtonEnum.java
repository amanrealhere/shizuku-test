package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container;

import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarButtonEnum[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarButtonEnum[]) from 0x0092: INVOKE (r0v1 com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.container.ToolbarButtonEnum[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/toolbar/container/ToolbarButtonEnum;", "", "", WiggleAnimationConfig.KEY_POSITION, "I", "c", "()I", "", "buttonName", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EDIT_BUTTON", "PIN_BUTTON", "COPY_BUTTON", "TEXT_COPY_BUTTON", "SHARE_BUTTON", "TEXT_SHARE_BUTTON", "ADD_TO_MY_COLLECTION_BUTTON", "SAVE_BUTTON", "TEXT_TOGGLE_BUTTON", "TEXT_SEARCH_BUTTON", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ToolbarButtonEnum {
    EDIT_BUTTON(0, "edit"),
    PIN_BUTTON(10, "pin"),
    COPY_BUTTON(20, "copy"),
    TEXT_COPY_BUTTON(21, "copy(text)"),
    SHARE_BUTTON(30, "share"),
    TEXT_SHARE_BUTTON(31, "share(text)"),
    ADD_TO_MY_COLLECTION_BUTTON(40, "add to my collection"),
    SAVE_BUTTON(50, "save"),
    TEXT_TOGGLE_BUTTON(70, "text extract"),
    TEXT_SEARCH_BUTTON(80, "text search");

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final String buttonName;
    private final int position;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(toolbarButtonEnumArr);
    }

    public ToolbarButtonEnum(int i11, String str) {
        super(str, i);
        this.position = i11;
        this.buttonName = str;
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m5800b() {
        return $ENTRIES;
    }

    public static ToolbarButtonEnum valueOf(String str) {
        return (ToolbarButtonEnum) Enum.valueOf(ToolbarButtonEnum.class, str);
    }

    public static ToolbarButtonEnum[] values() {
        return (ToolbarButtonEnum[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getButtonName() {
        return this.buttonName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getPosition() {
        return this.position;
    }
}
