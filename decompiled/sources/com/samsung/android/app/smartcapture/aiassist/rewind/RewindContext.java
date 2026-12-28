package com.samsung.android.app.smartcapture.aiassist.rewind;

import com.samsung.android.app.smartcapture.aiassist.controller.AiAssistSmartSelectActivity;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.databinding.AiSelectMainLayoutBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/rewind/RewindContext;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class RewindContext {

    /* JADX INFO: renamed from: a */
    public final AiAssistSmartSelectActivity f12161a;

    /* JADX INFO: renamed from: b */
    public final AiSelectMainLayoutBinding f12162b;

    /* JADX INFO: renamed from: c */
    public final List f12163c;

    /* JADX INFO: renamed from: d */
    public final ScreenCaptureViewModel f12164d;

    /* JADX INFO: renamed from: e */
    public final ScreenAiViewModel f12165e;

    public RewindContext(AiAssistSmartSelectActivity aiAssistSmartSelectActivity, AiSelectMainLayoutBinding binding, List list, ScreenCaptureViewModel screenCaptureViewModel, ScreenAiViewModel screenAiViewModel) {
        AbstractC6405j.m14278f(binding, "binding");
        AbstractC6405j.m14278f(screenCaptureViewModel, "screenCaptureViewModel");
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        this.f12161a = aiAssistSmartSelectActivity;
        this.f12162b = binding;
        this.f12163c = list;
        this.f12164d = screenCaptureViewModel;
        this.f12165e = screenAiViewModel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewindContext)) {
            return false;
        }
        RewindContext rewindContext = (RewindContext) obj;
        return this.f12161a.equals(rewindContext.f12161a) && AbstractC6405j.m14274b(this.f12162b, rewindContext.f12162b) && this.f12163c.equals(rewindContext.f12163c) && AbstractC6405j.m14274b(this.f12164d, rewindContext.f12164d) && AbstractC6405j.m14274b(this.f12165e, rewindContext.f12165e);
    }

    public final int hashCode() {
        return this.f12165e.hashCode() + ((this.f12164d.hashCode() + AbstractC8471a.m17541b((this.f12162b.hashCode() + (this.f12161a.hashCode() * 31)) * 31, 31, this.f12163c)) * 31);
    }

    public final String toString() {
        return "RewindContext(context=" + this.f12161a + ", binding=" + this.f12162b + ", imageList=" + this.f12163c + ", screenCaptureViewModel=" + this.f12164d + ", screenAiViewModel=" + this.f12165e + ")";
    }
}
