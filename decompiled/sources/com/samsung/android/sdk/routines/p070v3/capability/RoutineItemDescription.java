package com.samsung.android.sdk.routines.p070v3.capability;

import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2932a;
import com.samsung.android.sdk.routines.p070v3.internal.obfuscated.AbstractC2933b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.KClass;
import lu.EnumC6861j;
import p330ny.C7697b;
import p330ny.C7701f;
import p330ny.InterfaceC7696a;
import p330ny.InterfaceC7702g;
import p409qy.InterfaceC8732b;
import p434ry.AbstractC9310k1;
import p522w9.AbstractC11248pe;
import py.InterfaceC8354g;
import tj.C9808m;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00182\u00020\u0001:\u0003\u0019\u001a\u0018B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012\u0082\u0001\u0002\u001b\u001c¨\u0006\u001d"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription;", "", "", "seen0", "Lry/k1;", "serializationConstructorMarker", "<init>", "(ILry/k1;)V", "self", "Lqy/b;", "output", "Lpy/g;", "serialDesc", "", "write$Self", "(Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription;Lqy/b;Lpy/g;)V", "", "getWhenToUse", "()Ljava/lang/String;", "whenToUse", "getSelectionBoundary", "selectionBoundary", "getNotFor", "notFor", "Companion", "ActionDescription", "ConditionDescription", "Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ActionDescription;", "Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ConditionDescription;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
@InterfaceC7702g
public abstract class RoutineItemDescription {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a */
    public static final Lazy f17932a = AbstractC11248pe.m20528a(EnumC6861j.PUBLICATION, new C9808m(2));

    @Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J8\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010\u0018¨\u00061"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ActionDescription;", "Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription;", "", "whenToUse", "whatItControls", "selectionBoundary", "notFor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lry/k1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lry/k1;)V", "self", "Lqy/b;", "output", "Lpy/g;", "serialDesc", "", "write$Self$routine_plugin_sdk_4_0_27_release", "(Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ActionDescription;Lqy/b;Lpy/g;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ActionDescription;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "getWhenToUse", "c", "getWhatItControls", "d", "getSelectionBoundary", "e", "getNotFor", "Companion", "$serializer", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC7702g
    public static final /* data */ class ActionDescription extends RoutineItemDescription {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String whenToUse;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String whatItControls;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String selectionBoundary;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String notFor;

        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ActionDescription$Companion;", "", "Lny/a;", "Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ActionDescription;", "serializer", "()Lny/a;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Companion {
            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            }

            public final InterfaceC7696a serializer() {
                return RoutineItemDescription$ActionDescription$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ActionDescription(int i11, String str, String str2, String str3, String str4, AbstractC9310k1 abstractC9310k1) {
            super(i11, abstractC9310k1);
            if ((i11 & 1) == 0) {
                throw new C7697b("whenToUse");
            }
            this.whenToUse = str;
            if ((i11 & 2) == 0) {
                throw new C7697b("whatItControls");
            }
            this.whatItControls = str2;
            if ((i11 & 4) == 0) {
                throw new C7697b("selectionBoundary");
            }
            this.selectionBoundary = str3;
            if ((i11 & 8) == 0) {
                throw new C7697b("notFor");
            }
            this.notFor = str4;
        }

        public static /* synthetic */ ActionDescription copy$default(ActionDescription actionDescription, String str, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = actionDescription.whenToUse;
            }
            if ((i11 & 2) != 0) {
                str2 = actionDescription.whatItControls;
            }
            if ((i11 & 4) != 0) {
                str3 = actionDescription.selectionBoundary;
            }
            if ((i11 & 8) != 0) {
                str4 = actionDescription.notFor;
            }
            return actionDescription.copy(str, str2, str3, str4);
        }

        public static final /* synthetic */ void write$Self$routine_plugin_sdk_4_0_27_release(ActionDescription self, InterfaceC8732b output, InterfaceC8354g serialDesc) {
            RoutineItemDescription.write$Self(self, output, serialDesc);
            output.mo17893B(serialDesc, 0, self.getWhenToUse());
            output.mo17893B(serialDesc, 1, self.whatItControls);
            output.mo17893B(serialDesc, 2, self.getSelectionBoundary());
            output.mo17893B(serialDesc, 3, self.getNotFor());
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWhenToUse() {
            return this.whenToUse;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWhatItControls() {
            return this.whatItControls;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSelectionBoundary() {
            return this.selectionBoundary;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNotFor() {
            return this.notFor;
        }

        public final ActionDescription copy(String whenToUse, String whatItControls, String selectionBoundary, String notFor) {
            AbstractC6405j.m14278f(whenToUse, "whenToUse");
            AbstractC6405j.m14278f(whatItControls, "whatItControls");
            AbstractC6405j.m14278f(selectionBoundary, "selectionBoundary");
            AbstractC6405j.m14278f(notFor, "notFor");
            return new ActionDescription(whenToUse, whatItControls, selectionBoundary, notFor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionDescription)) {
                return false;
            }
            ActionDescription actionDescription = (ActionDescription) other;
            return AbstractC6405j.m14274b(this.whenToUse, actionDescription.whenToUse) && AbstractC6405j.m14274b(this.whatItControls, actionDescription.whatItControls) && AbstractC6405j.m14274b(this.selectionBoundary, actionDescription.selectionBoundary) && AbstractC6405j.m14274b(this.notFor, actionDescription.notFor);
        }

        @Override // com.samsung.android.sdk.routines.p070v3.capability.RoutineItemDescription
        public String getNotFor() {
            return this.notFor;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.capability.RoutineItemDescription
        public String getSelectionBoundary() {
            return this.selectionBoundary;
        }

        public final String getWhatItControls() {
            return this.whatItControls;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.capability.RoutineItemDescription
        public String getWhenToUse() {
            return this.whenToUse;
        }

        public int hashCode() {
            return this.notFor.hashCode() + AbstractC2933b.m8661a(this.selectionBoundary, AbstractC2933b.m8661a(this.whatItControls, this.whenToUse.hashCode() * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ActionDescription(whenToUse=");
            sb2.append(this.whenToUse);
            sb2.append(", whatItControls=");
            sb2.append(this.whatItControls);
            sb2.append(", selectionBoundary=");
            sb2.append(this.selectionBoundary);
            sb2.append(", notFor=");
            return AbstractC2932a.m8660a(sb2, this.notFor, ')');
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActionDescription(String whenToUse, String whatItControls, String selectionBoundary, String notFor) {
            super(null);
            AbstractC6405j.m14278f(whenToUse, "whenToUse");
            AbstractC6405j.m14278f(whatItControls, "whatItControls");
            AbstractC6405j.m14278f(selectionBoundary, "selectionBoundary");
            AbstractC6405j.m14278f(notFor, "notFor");
            this.whenToUse = whenToUse;
            this.whatItControls = whatItControls;
            this.selectionBoundary = selectionBoundary;
            this.notFor = notFor;
        }
    }

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$Companion;", "", "Lny/a;", "Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription;", "serializer", "()Lny/a;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final InterfaceC7696a serializer() {
            return (InterfaceC7696a) RoutineItemDescription.f17932a.getValue();
        }
    }

    @Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bBC\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J8\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u0018R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b.\u0010\u0018¨\u00061"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ConditionDescription;", "Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription;", "", "whenToUse", "whatItChecks", "selectionBoundary", "notFor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lry/k1;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lry/k1;)V", "self", "Lqy/b;", "output", "Lpy/g;", "serialDesc", "", "write$Self$routine_plugin_sdk_4_0_27_release", "(Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ConditionDescription;Lqy/b;Lpy/g;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ConditionDescription;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "getWhenToUse", "c", "getWhatItChecks", "d", "getSelectionBoundary", "e", "getNotFor", "Companion", "$serializer", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC7702g
    public static final /* data */ class ConditionDescription extends RoutineItemDescription {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String whenToUse;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String whatItChecks;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String selectionBoundary;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final String notFor;

        @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ConditionDescription$Companion;", "", "Lny/a;", "Lcom/samsung/android/sdk/routines/v3/capability/RoutineItemDescription$ConditionDescription;", "serializer", "()Lny/a;", "routine-plugin-sdk-4.0.27_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
        public static final class Companion {
            public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            }

            public final InterfaceC7696a serializer() {
                return RoutineItemDescription$ConditionDescription$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ ConditionDescription(int i11, String str, String str2, String str3, String str4, AbstractC9310k1 abstractC9310k1) {
            super(i11, abstractC9310k1);
            if ((i11 & 1) == 0) {
                throw new C7697b("whenToUse");
            }
            this.whenToUse = str;
            if ((i11 & 2) == 0) {
                throw new C7697b("whatItChecks");
            }
            this.whatItChecks = str2;
            if ((i11 & 4) == 0) {
                throw new C7697b("selectionBoundary");
            }
            this.selectionBoundary = str3;
            if ((i11 & 8) == 0) {
                throw new C7697b("notFor");
            }
            this.notFor = str4;
        }

        public static /* synthetic */ ConditionDescription copy$default(ConditionDescription conditionDescription, String str, String str2, String str3, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = conditionDescription.whenToUse;
            }
            if ((i11 & 2) != 0) {
                str2 = conditionDescription.whatItChecks;
            }
            if ((i11 & 4) != 0) {
                str3 = conditionDescription.selectionBoundary;
            }
            if ((i11 & 8) != 0) {
                str4 = conditionDescription.notFor;
            }
            return conditionDescription.copy(str, str2, str3, str4);
        }

        public static final /* synthetic */ void write$Self$routine_plugin_sdk_4_0_27_release(ConditionDescription self, InterfaceC8732b output, InterfaceC8354g serialDesc) {
            RoutineItemDescription.write$Self(self, output, serialDesc);
            output.mo17893B(serialDesc, 0, self.getWhenToUse());
            output.mo17893B(serialDesc, 1, self.whatItChecks);
            output.mo17893B(serialDesc, 2, self.getSelectionBoundary());
            output.mo17893B(serialDesc, 3, self.getNotFor());
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getWhenToUse() {
            return this.whenToUse;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWhatItChecks() {
            return this.whatItChecks;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSelectionBoundary() {
            return this.selectionBoundary;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNotFor() {
            return this.notFor;
        }

        public final ConditionDescription copy(String whenToUse, String whatItChecks, String selectionBoundary, String notFor) {
            AbstractC6405j.m14278f(whenToUse, "whenToUse");
            AbstractC6405j.m14278f(whatItChecks, "whatItChecks");
            AbstractC6405j.m14278f(selectionBoundary, "selectionBoundary");
            AbstractC6405j.m14278f(notFor, "notFor");
            return new ConditionDescription(whenToUse, whatItChecks, selectionBoundary, notFor);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConditionDescription)) {
                return false;
            }
            ConditionDescription conditionDescription = (ConditionDescription) other;
            return AbstractC6405j.m14274b(this.whenToUse, conditionDescription.whenToUse) && AbstractC6405j.m14274b(this.whatItChecks, conditionDescription.whatItChecks) && AbstractC6405j.m14274b(this.selectionBoundary, conditionDescription.selectionBoundary) && AbstractC6405j.m14274b(this.notFor, conditionDescription.notFor);
        }

        @Override // com.samsung.android.sdk.routines.p070v3.capability.RoutineItemDescription
        public String getNotFor() {
            return this.notFor;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.capability.RoutineItemDescription
        public String getSelectionBoundary() {
            return this.selectionBoundary;
        }

        public final String getWhatItChecks() {
            return this.whatItChecks;
        }

        @Override // com.samsung.android.sdk.routines.p070v3.capability.RoutineItemDescription
        public String getWhenToUse() {
            return this.whenToUse;
        }

        public int hashCode() {
            return this.notFor.hashCode() + AbstractC2933b.m8661a(this.selectionBoundary, AbstractC2933b.m8661a(this.whatItChecks, this.whenToUse.hashCode() * 31, 31), 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("ConditionDescription(whenToUse=");
            sb2.append(this.whenToUse);
            sb2.append(", whatItChecks=");
            sb2.append(this.whatItChecks);
            sb2.append(", selectionBoundary=");
            sb2.append(this.selectionBoundary);
            sb2.append(", notFor=");
            return AbstractC2932a.m8660a(sb2, this.notFor, ')');
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConditionDescription(String whenToUse, String whatItChecks, String selectionBoundary, String notFor) {
            super(null);
            AbstractC6405j.m14278f(whenToUse, "whenToUse");
            AbstractC6405j.m14278f(whatItChecks, "whatItChecks");
            AbstractC6405j.m14278f(selectionBoundary, "selectionBoundary");
            AbstractC6405j.m14278f(notFor, "notFor");
            this.whenToUse = whenToUse;
            this.whatItChecks = whatItChecks;
            this.selectionBoundary = selectionBoundary;
            this.notFor = notFor;
        }
    }

    public /* synthetic */ RoutineItemDescription(int i11, AbstractC9310k1 abstractC9310k1) {
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7696a m8562a() {
        C6417v c6417v = AbstractC6416u.f28156a;
        return new C7701f("com.samsung.android.sdk.routines.v3.capability.RoutineItemDescription", c6417v.mo14287b(RoutineItemDescription.class), new KClass[]{c6417v.mo14287b(ActionDescription.class), c6417v.mo14287b(ConditionDescription.class)}, new InterfaceC7696a[]{RoutineItemDescription$ActionDescription$$serializer.INSTANCE, RoutineItemDescription$ConditionDescription$$serializer.INSTANCE});
    }

    public static final /* synthetic */ void write$Self(RoutineItemDescription self, InterfaceC8732b output, InterfaceC8354g serialDesc) {
    }

    public abstract String getNotFor();

    public abstract String getSelectionBoundary();

    public abstract String getWhenToUse();

    public RoutineItemDescription(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
