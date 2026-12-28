package com.samsung.android.app.smartcapture.aiassist.controller.event;

import com.samsung.android.app.smartcapture.solution.model.OnScreenEntity;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent;", "", "<init>", "()V", "FinishAnimation", "StartNewSelection", "ShowDotPreview", "TapEntity", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent$FinishAnimation;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent$ShowDotPreview;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent$StartNewSelection;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent$TapEntity;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ActivityEvent {

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent$FinishAnimation;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class FinishAnimation extends ActivityEvent {

        /* JADX INFO: renamed from: a */
        public final boolean f11296a;

        public FinishAnimation() {
            super(0);
            this.f11296a = true;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof FinishAnimation) && this.f11296a == ((FinishAnimation) obj).f11296a;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f11296a);
        }

        public final String toString() {
            return "FinishAnimation(finish=" + this.f11296a + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent$ShowDotPreview;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ShowDotPreview extends ActivityEvent {

        /* JADX INFO: renamed from: a */
        public static final ShowDotPreview f11297a = new ShowDotPreview();

        private ShowDotPreview() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ShowDotPreview);
        }

        public final int hashCode() {
            return 509180716;
        }

        public final String toString() {
            return "ShowDotPreview";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent$StartNewSelection;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class StartNewSelection extends ActivityEvent {

        /* JADX INFO: renamed from: a */
        public final String f11298a;

        public StartNewSelection() {
            super(0);
            this.f11298a = "";
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof StartNewSelection) && AbstractC6405j.m14274b(this.f11298a, ((StartNewSelection) obj).f11298a);
        }

        public final int hashCode() {
            return this.f11298a.hashCode();
        }

        public final String toString() {
            return AbstractC2834b.m8493j("StartNewSelection(value=", this.f11298a, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent$TapEntity;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/event/ActivityEvent;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class TapEntity extends ActivityEvent {

        /* JADX INFO: renamed from: a */
        public OnScreenEntity f11299a;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TapEntity) && AbstractC6405j.m14274b(this.f11299a, ((TapEntity) obj).f11299a);
        }

        public final int hashCode() {
            return this.f11299a.hashCode();
        }

        public final String toString() {
            return "TapEntity(entity=" + this.f11299a + ")";
        }
    }

    public /* synthetic */ ActivityEvent(int i11) {
        this();
    }

    private ActivityEvent() {
    }
}
