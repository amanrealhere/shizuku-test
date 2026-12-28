package com.samsung.android.app.smartcapture.aiassist.controller.state;

import android.graphics.RectF;
import android.view.MotionEvent;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState;", "", "<init>", "()V", "Init", "ShowIndicator", "ShowObjectCaptureResult", "ShowClipResult", "HideIndicator", "Release", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$HideIndicator;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$Init;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$Release;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$ShowClipResult;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$ShowIndicator;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$ShowObjectCaptureResult;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class ObjectCaptureUiState {

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$HideIndicator;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class HideIndicator extends ObjectCaptureUiState {

        /* JADX INFO: renamed from: a */
        public static final HideIndicator f11816a = new HideIndicator();

        private HideIndicator() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HideIndicator);
        }

        public final int hashCode() {
            return 1247176587;
        }

        public final String toString() {
            return "HideIndicator";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$Init;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Init extends ObjectCaptureUiState {

        /* JADX INFO: renamed from: a */
        public static final Init f11817a = new Init();

        private Init() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Init);
        }

        public final int hashCode() {
            return 1741258418;
        }

        public final String toString() {
            return "Init";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$Release;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Release extends ObjectCaptureUiState {

        /* JADX INFO: renamed from: a */
        public static final Release f11818a = new Release();

        private Release() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Release);
        }

        public final int hashCode() {
            return -1643113691;
        }

        public final String toString() {
            return "Release";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$ShowClipResult;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ShowClipResult extends ObjectCaptureUiState {

        /* JADX INFO: renamed from: a */
        public final RectF f11819a;

        /* JADX INFO: renamed from: b */
        public final MotionEvent f11820b;

        /* JADX INFO: renamed from: c */
        public final ClippedImageEntity f11821c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowClipResult(RectF cropRect, MotionEvent motionEvent, ClippedImageEntity clippedImageEntity) {
            super(0);
            AbstractC6405j.m14278f(cropRect, "cropRect");
            this.f11819a = cropRect;
            this.f11820b = motionEvent;
            this.f11821c = clippedImageEntity;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowClipResult)) {
                return false;
            }
            ShowClipResult showClipResult = (ShowClipResult) obj;
            return AbstractC6405j.m14274b(this.f11819a, showClipResult.f11819a) && AbstractC6405j.m14274b(this.f11820b, showClipResult.f11820b) && AbstractC6405j.m14274b(this.f11821c, showClipResult.f11821c);
        }

        public final int hashCode() {
            return this.f11821c.hashCode() + ((this.f11820b.hashCode() + (this.f11819a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "ShowClipResult(cropRect=" + this.f11819a + ", event=" + this.f11820b + ", entity=" + this.f11821c + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$ShowIndicator;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ShowIndicator extends ObjectCaptureUiState {

        /* JADX INFO: renamed from: a */
        public final MotionEvent f11822a;

        public ShowIndicator(MotionEvent motionEvent) {
            super(0);
            this.f11822a = motionEvent;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ShowIndicator) && AbstractC6405j.m14274b(this.f11822a, ((ShowIndicator) obj).f11822a);
        }

        public final int hashCode() {
            return this.f11822a.hashCode();
        }

        public final String toString() {
            return "ShowIndicator(event=" + this.f11822a + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState$ShowObjectCaptureResult;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/ObjectCaptureUiState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ShowObjectCaptureResult extends ObjectCaptureUiState {

        /* JADX INFO: renamed from: a */
        public final RectF f11823a;

        /* JADX INFO: renamed from: b */
        public final MotionEvent f11824b;

        /* JADX INFO: renamed from: c */
        public final ClippedImageEntity f11825c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowObjectCaptureResult(RectF cropRect, MotionEvent motionEvent, ClippedImageEntity entity) {
            super(0);
            AbstractC6405j.m14278f(cropRect, "cropRect");
            AbstractC6405j.m14278f(entity, "entity");
            this.f11823a = cropRect;
            this.f11824b = motionEvent;
            this.f11825c = entity;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShowObjectCaptureResult)) {
                return false;
            }
            ShowObjectCaptureResult showObjectCaptureResult = (ShowObjectCaptureResult) obj;
            return AbstractC6405j.m14274b(this.f11823a, showObjectCaptureResult.f11823a) && AbstractC6405j.m14274b(this.f11824b, showObjectCaptureResult.f11824b) && AbstractC6405j.m14274b(this.f11825c, showObjectCaptureResult.f11825c);
        }

        public final int hashCode() {
            return this.f11825c.hashCode() + ((this.f11824b.hashCode() + (this.f11823a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "ShowObjectCaptureResult(cropRect=" + this.f11823a + ", event=" + this.f11824b + ", entity=" + this.f11825c + ")";
        }
    }

    public /* synthetic */ ObjectCaptureUiState(int i11) {
        this();
    }

    private ObjectCaptureUiState() {
    }
}
