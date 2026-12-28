package com.samsung.android.sdk.routines.p070v3.data.parameter.type;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p545x9.AbstractC11664aa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.sdk.routines.v3.data.parameter.type.MatchType[], still in use, count: 1, list:
  (r0v1 com.samsung.android.sdk.routines.v3.data.parameter.type.MatchType[]) from 0x001a: INVOKE (r0v1 com.samsung.android.sdk.routines.v3.data.parameter.type.MatchType[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/MatchType;", "", "Companion", ParameterTypeConst.TYPE_ANY, "ALL", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class MatchType {
    ANY,
    ALL;


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ EnumEntries f17993b;

    @Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/data/parameter/type/MatchType$Companion;", "", "", "name", "Lcom/samsung/android/sdk/routines/v3/data/parameter/type/MatchType;", "from", "(Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/data/parameter/type/MatchType;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final MatchType from(String name) {
            Object next;
            AbstractC6405j.m14278f(name, "name");
            Iterator<E> it = MatchType.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (AbstractC6405j.m14274b(((MatchType) next).name(), name)) {
                    return (MatchType) next;
                }
            }
            next = null;
            return (MatchType) next;
        }
    }

    static {
        f17993b = AbstractC11664aa.m20951a(new MatchType[]{r0, r1});
    }

    public MatchType() {
        super(str, i);
    }

    public static EnumEntries getEntries() {
        return f17993b;
    }

    public static MatchType valueOf(String str) {
        return (MatchType) Enum.valueOf(MatchType.class, str);
    }

    public static MatchType[] values() {
        return (MatchType[]) f17992a.clone();
    }
}
