package com.samsung.android.app.smartcapture.aiassist.controller.state;

import android.graphics.Bitmap;
import com.samsung.android.ocr.AbstractC2834b;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState;", "", "<init>", "()V", "Initialized", "OnSuccess", "OnUpdate", "OnFailed", "OnEntered", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$Initialized;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$OnEntered;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$OnFailed;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$OnSuccess;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$OnUpdate;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ScreenCaptureState {

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$Initialized;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Initialized extends ScreenCaptureState {

        /* JADX INFO: renamed from: a */
        public static final Initialized f11826a = new Initialized();

        private Initialized() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Initialized);
        }

        public final int hashCode() {
            return 496899347;
        }

        public final String toString() {
            return "Initialized";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$OnEntered;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class OnEntered extends ScreenCaptureState {

        /* JADX INFO: renamed from: a */
        public static final OnEntered f11827a = new OnEntered();

        private OnEntered() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof OnEntered);
        }

        public final int hashCode() {
            return 306688151;
        }

        public final String toString() {
            return "OnEntered";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$OnFailed;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class OnFailed extends ScreenCaptureState {

        /* JADX INFO: renamed from: a */
        public final String f11828a;

        public OnFailed(String str) {
            super(0);
            this.f11828a = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnFailed) && AbstractC6405j.m14274b(this.f11828a, ((OnFailed) obj).f11828a);
        }

        public final int hashCode() {
            return this.f11828a.hashCode();
        }

        public final String toString() {
            return AbstractC2834b.m8493j("OnFailed(message=", this.f11828a, ")");
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$OnSuccess;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class OnSuccess extends ScreenCaptureState {

        /* JADX INFO: renamed from: a */
        public final Bitmap f11829a;

        public OnSuccess(Bitmap bitmap) {
            super(0);
            this.f11829a = bitmap;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnSuccess) && AbstractC6405j.m14274b(this.f11829a, ((OnSuccess) obj).f11829a);
        }

        public final int hashCode() {
            return this.f11829a.hashCode();
        }

        public final String toString() {
            return "OnSuccess(screenshot=" + this.f11829a + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState$OnUpdate;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ScreenCaptureState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class OnUpdate extends ScreenCaptureState {

        /* JADX INFO: renamed from: a */
        public final Bitmap f11830a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OnUpdate(Bitmap screenshot) {
            super(0);
            AbstractC6405j.m14278f(screenshot, "screenshot");
            this.f11830a = screenshot;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof OnUpdate) && AbstractC6405j.m14274b(this.f11830a, ((OnUpdate) obj).f11830a);
        }

        public final int hashCode() {
            return this.f11830a.hashCode();
        }

        public final String toString() {
            return "OnUpdate(screenshot=" + this.f11830a + ")";
        }
    }

    public /* synthetic */ ScreenCaptureState(int i11) {
        this();
    }

    private ScreenCaptureState() {
    }
}
