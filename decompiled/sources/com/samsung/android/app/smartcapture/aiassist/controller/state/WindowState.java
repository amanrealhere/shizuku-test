package com.samsung.android.app.smartcapture.aiassist.controller.state;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p471u6.C10044i;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState;", "", "<init>", "()V", "IsWritingAssistVisible", "IsWritingAssistInVisible", "IsFlexMode", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState$IsFlexMode;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState$IsWritingAssistInVisible;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState$IsWritingAssistVisible;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class WindowState {

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState$IsFlexMode;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class IsFlexMode extends WindowState {

        /* JADX INFO: renamed from: a */
        public final C10044i f11834a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IsFlexMode(C10044i windowLayoutInfo) {
            super(0);
            AbstractC6405j.m14278f(windowLayoutInfo, "windowLayoutInfo");
            this.f11834a = windowLayoutInfo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof IsFlexMode) && AbstractC6405j.m14274b(this.f11834a, ((IsFlexMode) obj).f11834a);
        }

        public final int hashCode() {
            return this.f11834a.f41084a.hashCode();
        }

        public final String toString() {
            return "IsFlexMode(windowLayoutInfo=" + this.f11834a + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState$IsWritingAssistInVisible;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class IsWritingAssistInVisible extends WindowState {

        /* JADX INFO: renamed from: a */
        public static final IsWritingAssistInVisible f11835a = new IsWritingAssistInVisible();

        private IsWritingAssistInVisible() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IsWritingAssistInVisible);
        }

        public final int hashCode() {
            return -603502283;
        }

        public final String toString() {
            return "IsWritingAssistInVisible";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState$IsWritingAssistVisible;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WindowState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class IsWritingAssistVisible extends WindowState {

        /* JADX INFO: renamed from: a */
        public static final IsWritingAssistVisible f11836a = new IsWritingAssistVisible();

        private IsWritingAssistVisible() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof IsWritingAssistVisible);
        }

        public final int hashCode() {
            return -811848678;
        }

        public final String toString() {
            return "IsWritingAssistVisible";
        }
    }

    public /* synthetic */ WindowState(int i11) {
        this();
    }

    private WindowState() {
    }
}
