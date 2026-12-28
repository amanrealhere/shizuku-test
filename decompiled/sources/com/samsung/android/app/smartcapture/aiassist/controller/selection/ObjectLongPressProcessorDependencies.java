package com.samsung.android.app.smartcapture.aiassist.controller.selection;

import android.content.Context;
import androidx.lifecycle.C0561s;
import com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.ScreenAiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.CropBoundaryRectController;
import com.samsung.android.app.smartcapture.aiassist.model.datacollector.DataCollector;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selection/ObjectLongPressProcessorDependencies;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class ObjectLongPressProcessorDependencies {

    /* JADX INFO: renamed from: a */
    public final Context f11606a;

    /* JADX INFO: renamed from: b */
    public final CropBoundaryRectController f11607b;

    /* JADX INFO: renamed from: c */
    public final DataCollector f11608c;

    /* JADX INFO: renamed from: d */
    public final ObjectCaptureViewModel f11609d;

    /* JADX INFO: renamed from: e */
    public final ScreenAiViewModel f11610e;

    /* JADX INFO: renamed from: f */
    public final C0561s f11611f;

    public ObjectLongPressProcessorDependencies(Context context, CropBoundaryRectController cropBoundaryRectController, DataCollector dataCollector, ObjectCaptureViewModel objectCaptureViewModel, ScreenAiViewModel screenAiViewModel, C0561s c0561s) {
        AbstractC6405j.m14278f(cropBoundaryRectController, "cropBoundaryRectController");
        AbstractC6405j.m14278f(objectCaptureViewModel, "objectCaptureViewModel");
        AbstractC6405j.m14278f(screenAiViewModel, "screenAiViewModel");
        this.f11606a = context;
        this.f11607b = cropBoundaryRectController;
        this.f11608c = dataCollector;
        this.f11609d = objectCaptureViewModel;
        this.f11610e = screenAiViewModel;
        this.f11611f = c0561s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObjectLongPressProcessorDependencies)) {
            return false;
        }
        ObjectLongPressProcessorDependencies objectLongPressProcessorDependencies = (ObjectLongPressProcessorDependencies) obj;
        return this.f11606a.equals(objectLongPressProcessorDependencies.f11606a) && AbstractC6405j.m14274b(this.f11607b, objectLongPressProcessorDependencies.f11607b) && this.f11608c.equals(objectLongPressProcessorDependencies.f11608c) && AbstractC6405j.m14274b(this.f11609d, objectLongPressProcessorDependencies.f11609d) && AbstractC6405j.m14274b(this.f11610e, objectLongPressProcessorDependencies.f11610e) && this.f11611f.equals(objectLongPressProcessorDependencies.f11611f);
    }

    public final int hashCode() {
        return this.f11611f.hashCode() + ((this.f11610e.hashCode() + ((this.f11609d.hashCode() + ((this.f11608c.hashCode() + ((this.f11607b.hashCode() + (this.f11606a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ObjectLongPressProcessorDependencies(context=" + this.f11606a + ", cropBoundaryRectController=" + this.f11607b + ", dataCollector=" + this.f11608c + ", objectCaptureViewModel=" + this.f11609d + ", screenAiViewModel=" + this.f11610e + ", coroutineScope=" + this.f11611f + ")";
    }
}
