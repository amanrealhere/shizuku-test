package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState;", "", "<init>", "()V", "Init", "ShowCropHandlerView", "HideCropHandlerView", "SetCropBoundaryArea", "None", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$HideCropHandlerView;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$Init;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$None;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$SetCropBoundaryArea;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$ShowCropHandlerView;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class CropHandlerState {

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$HideCropHandlerView;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class HideCropHandlerView extends CropHandlerState {

        /* JADX INFO: renamed from: a */
        public static final HideCropHandlerView f11661a = new HideCropHandlerView();

        private HideCropHandlerView() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HideCropHandlerView);
        }

        public final int hashCode() {
            return 1034091421;
        }

        public final String toString() {
            return "HideCropHandlerView";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$Init;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Init extends CropHandlerState {

        /* JADX INFO: renamed from: a */
        public static final Init f11662a = new Init();

        private Init() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Init);
        }

        public final int hashCode() {
            return -310101968;
        }

        public final String toString() {
            return "Init";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$None;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class None extends CropHandlerState {

        /* JADX INFO: renamed from: a */
        public static final None f11663a = new None();

        private None() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof None);
        }

        public final int hashCode() {
            return -309951912;
        }

        public final String toString() {
            return "None";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$SetCropBoundaryArea;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class SetCropBoundaryArea extends CropHandlerState {

        /* JADX INFO: renamed from: a */
        public final RectF f11664a;

        /* JADX INFO: renamed from: b */
        public final RectF f11665b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SetCropBoundaryArea(RectF drawingBoundaryRect, RectF validBoundaryRect) {
            super(0);
            AbstractC6405j.m14278f(drawingBoundaryRect, "drawingBoundaryRect");
            AbstractC6405j.m14278f(validBoundaryRect, "validBoundaryRect");
            this.f11664a = drawingBoundaryRect;
            this.f11665b = validBoundaryRect;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SetCropBoundaryArea)) {
                return false;
            }
            SetCropBoundaryArea setCropBoundaryArea = (SetCropBoundaryArea) obj;
            return AbstractC6405j.m14274b(this.f11664a, setCropBoundaryArea.f11664a) && AbstractC6405j.m14274b(this.f11665b, setCropBoundaryArea.f11665b);
        }

        public final int hashCode() {
            return this.f11665b.hashCode() + (this.f11664a.hashCode() * 31);
        }

        public final String toString() {
            return "SetCropBoundaryArea(drawingBoundaryRect=" + this.f11664a + ", validBoundaryRect=" + this.f11665b + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState$ShowCropHandlerView;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropHandlerState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ShowCropHandlerView extends CropHandlerState {

        /* JADX INFO: renamed from: a */
        public static final ShowCropHandlerView f11666a = new ShowCropHandlerView();

        private ShowCropHandlerView() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ShowCropHandlerView);
        }

        public final int hashCode() {
            return -1561235326;
        }

        public final String toString() {
            return "ShowCropHandlerView";
        }
    }

    public /* synthetic */ CropHandlerState(int i11) {
        this();
    }

    private CropHandlerState() {
    }
}
