package com.samsung.android.app.smartcapture.aiassist.controller.gesture;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "", "<init>", "()V", "InitializeState", "IdleState", "IgnoreDrawingEventByTextAndTranslateSelectionState", "LazyTextExtractionPreparingState", "MovingSelectionAreaState", "NotEnoughStorageState", "ResizedWithHandlerState", "ResizedWithLineState", "SelectedState", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$IdleState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$IgnoreDrawingEventByTextAndTranslateSelectionState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$InitializeState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$LazyTextExtractionPreparingState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$MovingSelectionAreaState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$NotEnoughStorageState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$ResizedWithHandlerState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$ResizedWithLineState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$SelectedState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class GestureState {

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$IdleState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class IdleState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final IdleState f11331a = new IdleState();

        private IdleState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IdleState);
        }

        public final int hashCode() {
            return 1399194037;
        }

        public final String toString() {
            return "IdleState";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$IgnoreDrawingEventByTextAndTranslateSelectionState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class IgnoreDrawingEventByTextAndTranslateSelectionState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final IgnoreDrawingEventByTextAndTranslateSelectionState f11332a = new IgnoreDrawingEventByTextAndTranslateSelectionState();

        private IgnoreDrawingEventByTextAndTranslateSelectionState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IgnoreDrawingEventByTextAndTranslateSelectionState);
        }

        public final int hashCode() {
            return 421712726;
        }

        public final String toString() {
            return "IgnoreDrawingEventByTextAndTranslateSelectionState";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$InitializeState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class InitializeState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final InitializeState f11333a = new InitializeState();

        private InitializeState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof InitializeState);
        }

        public final int hashCode() {
            return 284072313;
        }

        public final String toString() {
            return "InitializeState";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$LazyTextExtractionPreparingState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class LazyTextExtractionPreparingState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final LazyTextExtractionPreparingState f11334a = new LazyTextExtractionPreparingState();

        private LazyTextExtractionPreparingState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LazyTextExtractionPreparingState);
        }

        public final int hashCode() {
            return 383045373;
        }

        public final String toString() {
            return "LazyTextExtractionPreparingState";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$MovingSelectionAreaState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class MovingSelectionAreaState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final MovingSelectionAreaState f11335a = new MovingSelectionAreaState();

        private MovingSelectionAreaState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof MovingSelectionAreaState);
        }

        public final int hashCode() {
            return 36389166;
        }

        public final String toString() {
            return "MovingSelectionAreaState";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$NotEnoughStorageState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class NotEnoughStorageState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final NotEnoughStorageState f11336a = new NotEnoughStorageState();

        private NotEnoughStorageState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof NotEnoughStorageState);
        }

        public final int hashCode() {
            return 1328765233;
        }

        public final String toString() {
            return "NotEnoughStorageState";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$ResizedWithHandlerState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ResizedWithHandlerState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final ResizedWithHandlerState f11337a = new ResizedWithHandlerState();

        private ResizedWithHandlerState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ResizedWithHandlerState);
        }

        public final int hashCode() {
            return -1350491083;
        }

        public final String toString() {
            return "ResizedWithHandlerState";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$ResizedWithLineState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class ResizedWithLineState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final ResizedWithLineState f11338a = new ResizedWithLineState();

        private ResizedWithLineState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ResizedWithLineState);
        }

        public final int hashCode() {
            return 36746991;
        }

        public final String toString() {
            return "ResizedWithLineState";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState$SelectedState;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/gesture/GestureState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class SelectedState extends GestureState {

        /* JADX INFO: renamed from: a */
        public static final SelectedState f11339a = new SelectedState();

        private SelectedState() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SelectedState);
        }

        public final int hashCode() {
            return -1659967666;
        }

        public final String toString() {
            return "SelectedState";
        }
    }

    public /* synthetic */ GestureState(int i11) {
        this();
    }

    private GestureState() {
    }
}
