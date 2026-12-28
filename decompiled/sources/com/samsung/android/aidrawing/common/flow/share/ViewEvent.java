package com.samsung.android.aidrawing.common.flow.share;

import com.arcsoft.libarccommon.utils.ArcCommonLog;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent;", "", "<init>", "()V", "SetVisibilityEvent", "UpdateViewContent", "ResetViewEvent", "Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent$ResetViewEvent;", "Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent$SetVisibilityEvent;", "Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent$UpdateViewContent;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ViewEvent {

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent$ResetViewEvent;", "Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ResetViewEvent extends ViewEvent {

        /* JADX INFO: renamed from: a */
        public final Views f8568a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResetViewEvent(Views target) {
            super(0);
            AbstractC6405j.m14278f(target, "target");
            this.f8568a = target;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ResetViewEvent) && AbstractC6405j.m14274b(this.f8568a, ((ResetViewEvent) obj).f8568a);
        }

        public final int hashCode() {
            return this.f8568a.hashCode();
        }

        public final String toString() {
            return "ResetViewEvent(target=" + this.f8568a + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent$SetVisibilityEvent;", "Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class SetVisibilityEvent extends ViewEvent {

        /* JADX INFO: renamed from: a */
        public final Views f8569a;

        /* JADX INFO: renamed from: b */
        public final int f8570b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetVisibilityEvent(Views target, int i11) {
            super(0);
            AbstractC6405j.m14278f(target, "target");
            this.f8569a = target;
            this.f8570b = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SetVisibilityEvent)) {
                return false;
            }
            SetVisibilityEvent setVisibilityEvent = (SetVisibilityEvent) obj;
            return AbstractC6405j.m14274b(this.f8569a, setVisibilityEvent.f8569a) && this.f8570b == setVisibilityEvent.f8570b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f8570b) + (this.f8569a.hashCode() * 31);
        }

        public final String toString() {
            return "SetVisibilityEvent(target=" + this.f8569a + ", visibility=" + this.f8570b + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent$UpdateViewContent;", "Lcom/samsung/android/aidrawing/common/flow/share/ViewEvent;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class UpdateViewContent extends ViewEvent {

        /* JADX INFO: renamed from: a */
        public final Views f8571a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateViewContent(Views target) {
            super(0);
            AbstractC6405j.m14278f(target, "target");
            this.f8571a = target;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UpdateViewContent) && AbstractC6405j.m14274b(this.f8571a, ((UpdateViewContent) obj).f8571a);
        }

        public final int hashCode() {
            return this.f8571a.hashCode();
        }

        public final String toString() {
            return "UpdateViewContent(target=" + this.f8571a + ")";
        }
    }

    public /* synthetic */ ViewEvent(int i11) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static String m4810a(ViewEvent event) {
        AbstractC6405j.m14278f(event, "event");
        if (event instanceof SetVisibilityEvent) {
            SetVisibilityEvent setVisibilityEvent = (SetVisibilityEvent) event;
            return "SetVisibilityEvent : " + setVisibilityEvent.f8569a + ArcCommonLog.TAG_COMMA + setVisibilityEvent.f8570b;
        }
        if (event instanceof UpdateViewContent) {
            return "UpdateViewContent : " + ((UpdateViewContent) event).f8571a;
        }
        if (!(event instanceof ResetViewEvent)) {
            return "else";
        }
        return "ResetViewEvent : " + ((ResetViewEvent) event).f8568a;
    }

    private ViewEvent() {
    }
}
