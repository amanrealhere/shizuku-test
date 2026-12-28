package com.samsung.android.app.smartcapture.aiassist.controller.capsule.positionselector;

import com.google.protobuf.EnumC1814f0;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.app.smartcapture.aiassist.controller.capsule.positionselector.CapsulePosition[], still in use, count: 1, list:
  (r0v1 com.samsung.android.app.smartcapture.aiassist.controller.capsule.positionselector.CapsulePosition[]) from 0x003b: INVOKE (r0v1 com.samsung.android.app.smartcapture.aiassist.controller.capsule.positionselector.CapsulePosition[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
@Metadata(m14255d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/positionselector/CapsulePosition;", "", "", WiggleAnimationConfig.KEY_POSITION, "I", "a", "()I", "FIRST", "SECOND", "TOOLBAR", "AVAILABLE", "IGNORE", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CapsulePosition {
    FIRST(0),
    SECOND(1),
    TOOLBAR(2),
    AVAILABLE(3),
    IGNORE(EnumC1814f0.EDITION_MAX_VALUE);

    private static final /* synthetic */ EnumEntries $ENTRIES;
    private final int position;

    static {
        $ENTRIES = AbstractC11664aa.m20951a(capsulePositionArr);
    }

    public CapsulePosition(int i11) {
        super(str, i);
        this.position = i11;
    }

    public static CapsulePosition valueOf(String str) {
        return (CapsulePosition) Enum.valueOf(CapsulePosition.class, str);
    }

    public static CapsulePosition[] values() {
        return (CapsulePosition[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getPosition() {
        return this.position;
    }
}
