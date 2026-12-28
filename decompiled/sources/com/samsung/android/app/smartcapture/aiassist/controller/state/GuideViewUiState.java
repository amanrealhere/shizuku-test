package com.samsung.android.app.smartcapture.aiassist.controller.state;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p004a3.AbstractC0073a;
import p257k3.AbstractC6317a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState;", "", "<init>", "()V", "UpdateText", "UpdateIcon", "HideAll", "UpdateTextCoordination", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState$HideAll;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState$UpdateIcon;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState$UpdateText;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState$UpdateTextCoordination;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class GuideViewUiState {

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState$HideAll;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class HideAll extends GuideViewUiState {

        /* JADX INFO: renamed from: a */
        public final int f11809a;

        /* JADX INFO: renamed from: b */
        public final boolean f11810b;

        public HideAll(boolean z9) {
            super(0);
            this.f11809a = 8;
            this.f11810b = z9;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HideAll)) {
                return false;
            }
            HideAll hideAll = (HideAll) obj;
            return this.f11809a == hideAll.f11809a && Float.compare(0.0f, 0.0f) == 0 && this.f11810b == hideAll.f11810b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f11810b) + AbstractC0073a.m149a(0.0f, Integer.hashCode(this.f11809a) * 31, 31);
        }

        public final String toString() {
            return "HideAll(visibility=" + this.f11809a + ", alpha=0.0, hideCloseButton=" + this.f11810b + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState$UpdateIcon;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class UpdateIcon extends GuideViewUiState {

        /* JADX INFO: renamed from: a */
        public final int f11811a;

        /* JADX INFO: renamed from: b */
        public final boolean f11812b;

        public UpdateIcon(int i11, boolean z9) {
            super(0);
            this.f11811a = i11;
            this.f11812b = z9;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateIcon)) {
                return false;
            }
            UpdateIcon updateIcon = (UpdateIcon) obj;
            return this.f11811a == updateIcon.f11811a && Float.compare(0.0f, 0.0f) == 0 && this.f11812b == updateIcon.f11812b;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f11812b) + AbstractC0073a.m149a(0.0f, Integer.hashCode(this.f11811a) * 31, 31);
        }

        public final String toString() {
            return "UpdateIcon(visibility=" + this.f11811a + ", alpha=0.0, holdUntilGuideText=" + this.f11812b + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState$UpdateText;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class UpdateText extends GuideViewUiState {

        /* JADX INFO: renamed from: a */
        public final String f11813a;

        /* JADX INFO: renamed from: b */
        public final int f11814b;

        public UpdateText(String str, int i11) {
            super(0);
            this.f11813a = str;
            this.f11814b = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateText)) {
                return false;
            }
            UpdateText updateText = (UpdateText) obj;
            return Float.compare(0.0f, 0.0f) == 0 && AbstractC6405j.m14274b(this.f11813a, updateText.f11813a) && this.f11814b == updateText.f11814b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f11814b) + AbstractC6317a.m14159c(AbstractC0073a.m149a(0.0f, Integer.hashCode(0) * 31, 31), 31, this.f11813a);
        }

        public final String toString() {
            return "UpdateText(visibility=0, alpha=0.0, text=" + this.f11813a + ", margin=" + this.f11814b + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState$UpdateTextCoordination;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/GuideViewUiState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class UpdateTextCoordination extends GuideViewUiState {

        /* JADX INFO: renamed from: a */
        public final boolean f11815a;

        public UpdateTextCoordination(boolean z9) {
            super(0);
            this.f11815a = z9;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof UpdateTextCoordination) && this.f11815a == ((UpdateTextCoordination) obj).f11815a;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f11815a);
        }

        public final String toString() {
            return "UpdateTextCoordination(needToUpdate=" + this.f11815a + ")";
        }
    }

    public /* synthetic */ GuideViewUiState(int i11) {
        this();
    }

    private GuideViewUiState() {
    }
}
