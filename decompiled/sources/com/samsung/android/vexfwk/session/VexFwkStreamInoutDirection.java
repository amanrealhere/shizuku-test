package com.samsung.android.vexfwk.session;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UNKNOWN", "IN", "OUT", "Companion", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public enum VexFwkStreamInoutDirection {
    UNKNOWN(-1),
    IN(0),
    OUT(1);

    private final int value;
    private static final /* synthetic */ EnumEntries $ENTRIES = AbstractC11664aa.m20951a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection$Companion;", "", "<init>", "()V", "from", "Lcom/samsung/android/vexfwk/session/VexFwkStreamInoutDirection;", "value", "", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0017 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x0018  */
        public final VexFwkStreamInoutDirection from(int value) {
            for (VexFwkStreamInoutDirection vexFwkStreamInoutDirection : VexFwkStreamInoutDirection.values()) {
                if (vexFwkStreamInoutDirection.getValue() == value) {
                    if (vexFwkStreamInoutDirection != null) {
                        return vexFwkStreamInoutDirection;
                    }
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(value, "Unknown stream inout direction "));
                }
            }
            vexFwkStreamInoutDirection = null;
            if (vexFwkStreamInoutDirection != null) {
                return vexFwkStreamInoutDirection;
            }
            throw new IllegalArgumentException(AbstractC8471a.m17545f(value, "Unknown stream inout direction "));
        }

        private Companion() {
        }
    }

    VexFwkStreamInoutDirection(int i11) {
        this.value = i11;
    }

    public static final VexFwkStreamInoutDirection from(int i11) {
        return INSTANCE.from(i11);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
