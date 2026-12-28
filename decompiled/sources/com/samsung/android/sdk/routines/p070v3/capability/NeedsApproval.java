package com.samsung.android.sdk.routines.p070v3.capability;

import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import lu.EnumC6861j;
import p330ny.C7697b;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p434ry.AbstractC9310k1;
import p522w9.AbstractC11248pe;
import p545x9.AbstractC11664aa;
import tj.C9808m;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0003%&$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0015¨\u0006'"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval;", "", "Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;", "policy", "<init>", "(Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;)V", "", "seen0", "Lry/k1;", "serializationConstructorMarker", "(ILcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;Lry/k1;)V", "self", "Lqy/b;", "output", "Lpy/g;", "serialDesc", "", "write$Self$routine_plugin_sdk_4_0_27_release", "(Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval;Lqy/b;Lpy/g;)V", "write$Self", "component1", "()Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;", "copy", "(Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;)Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;", "getPolicy", "Companion", "Policy", "$serializer", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC7702g
public final /* data */ class NeedsApproval {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Policy policy;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Companion;", "", "Lny/a;", "Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval;", "serializer", "()Lny/a;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final InterfaceC7696a serializer() {
            return NeedsApproval$$serializer.INSTANCE;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.samsung.android.sdk.routines.v3.capability.NeedsApproval$Policy[], still in use, count: 1, list:
      (r0v1 com.samsung.android.sdk.routines.v3.capability.NeedsApproval$Policy[]) from 0x0024: INVOKE (r0v1 com.samsung.android.sdk.routines.v3.capability.NeedsApproval$Policy[]) STATIC call: x9.aa.a(java.lang.Enum[]):tu.a A[MD:(java.lang.Enum[]):tu.a (m), WRAPPED]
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
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u0000 \u00022\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0002\u0003\u0002j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;", "", "Companion", "$serializer", "ALWAYS_ALLOW", "ASK_FIRST_TIME", "ASK_EVERY_TIME", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC7702g
    public static final class Policy {
        ALWAYS_ALLOW,
        ASK_FIRST_TIME,
        ASK_EVERY_TIME;


        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: a */
        public static final Lazy f17928a = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C9808m(1));

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ EnumEntries f17930c;

        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy$Companion;", "", "Lny/a;", "Lcom/samsung/android/sdk/routines/v3/capability/NeedsApproval$Policy;", "serializer", "()Lny/a;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Companion {
            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            }

            public final InterfaceC7696a serializer() {
                return (InterfaceC7696a) Policy.f17928a.getValue();
            }
        }

        static {
            f17930c = AbstractC11664aa.m20951a(new Policy[]{r0, r1, r2});
        }

        public Policy() {
            super(str, i);
        }

        public static EnumEntries getEntries() {
            return f17930c;
        }

        public static Policy valueOf(String str) {
            return (Policy) Enum.valueOf(Policy.class, str);
        }

        public static Policy[] values() {
            return (Policy[]) f17929b.clone();
        }
    }

    public /* synthetic */ NeedsApproval(int i11, Policy policy, AbstractC9310k1 abstractC9310k1) {
        if ((i11 & 1) == 0) {
            throw new C7697b("policy");
        }
        this.policy = policy;
    }

    public static /* synthetic */ NeedsApproval copy$default(NeedsApproval needsApproval, Policy policy, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            policy = needsApproval.policy;
        }
        return needsApproval.copy(policy);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Policy getPolicy() {
        return this.policy;
    }

    public final NeedsApproval copy(Policy policy) {
        AbstractC6405j.m14278f(policy, "policy");
        return new NeedsApproval(policy);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof NeedsApproval) && this.policy == ((NeedsApproval) other).policy;
    }

    public final Policy getPolicy() {
        return this.policy;
    }

    public int hashCode() {
        return this.policy.hashCode();
    }

    public String toString() {
        return "NeedsApproval(policy=" + this.policy + ')';
    }

    public NeedsApproval(Policy policy) {
        AbstractC6405j.m14278f(policy, "policy");
        this.policy = policy;
    }
}
