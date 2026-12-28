package com.samsung.android.app.smartcapture.aiassist.controller.state;

import com.samsung.android.app.smartcapture.baseutil.content.SmartClipDataExtractor;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState;", "", "<init>", "()V", "Loading", "Success", "Error", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState$Error;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState$Loading;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState$Success;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class WebDataState {

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState$Error;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Error extends WebDataState {

        /* JADX INFO: renamed from: a */
        public final Exception f11831a;

        public Error(Exception exc) {
            super(0);
            this.f11831a = exc;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && AbstractC6405j.m14274b(this.f11831a, ((Error) obj).f11831a);
        }

        public final int hashCode() {
            return this.f11831a.hashCode();
        }

        public final String toString() {
            return "Error(exception=" + this.f11831a + ")";
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState$Loading;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState;", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Loading extends WebDataState {

        /* JADX INFO: renamed from: a */
        public static final Loading f11832a = new Loading();

        private Loading() {
            super(0);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public final int hashCode() {
            return 2014419479;
        }

        public final String toString() {
            return "Loading";
        }
    }

    @Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState$Success;", "Lcom/samsung/android/app/smartcapture/aiassist/controller/state/WebDataState;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* data */ class Success extends WebDataState {

        /* JADX INFO: renamed from: a */
        public final SmartClipDataExtractor.WebData f11833a;

        public Success(SmartClipDataExtractor.WebData webData) {
            super(0);
            this.f11833a = webData;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && AbstractC6405j.m14274b(this.f11833a, ((Success) obj).f11833a);
        }

        public final int hashCode() {
            return this.f11833a.hashCode();
        }

        public final String toString() {
            return "Success(webData=" + this.f11833a + ")";
        }
    }

    public /* synthetic */ WebDataState(int i11) {
        this();
    }

    private WebDataState() {
    }
}
