package com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.state;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState;", "", "<init>", "()V", "On", "Off", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState$Off;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState$On;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public abstract class ToggleState {

    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState$Off;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class Off extends ToggleState {
        public static final Off INSTANCE = new Off();

        private Off() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Off);
        }

        public int hashCode() {
            return 862561787;
        }

        public String toString() {
            return "Off";
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.textextraction.capsule.model.state.ToggleState$On */
    @Metadata(m14255d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState$On;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/capsule/model/state/ToggleState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final /* data */ class C2170On extends ToggleState {
        public static final C2170On INSTANCE = new C2170On();

        private C2170On() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof C2170On);
        }

        public int hashCode() {
            return 582013907;
        }

        public String toString() {
            return "On";
        }
    }

    public /* synthetic */ ToggleState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ToggleState() {
    }
}
