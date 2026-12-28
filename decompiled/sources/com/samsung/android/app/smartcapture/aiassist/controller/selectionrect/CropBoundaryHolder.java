package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import android.graphics.RectF;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropBoundaryHolder;", "", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class CropBoundaryHolder {

    /* JADX INFO: renamed from: c */
    public static final Companion f11650c = new Companion(0);

    /* JADX INFO: renamed from: d */
    public static volatile CropBoundaryHolder f11651d;

    /* JADX INFO: renamed from: a */
    public RectF f11652a;

    /* JADX INFO: renamed from: b */
    public RectF f11653b;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropBoundaryHolder$Companion;", "", "<init>", "()V", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropBoundaryHolder;", "instance", "Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/CropBoundaryHolder;", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final CropBoundaryHolder m5889a() {
            CropBoundaryHolder cropBoundaryHolder;
            CropBoundaryHolder cropBoundaryHolder2 = CropBoundaryHolder.f11651d;
            if (cropBoundaryHolder2 != null) {
                return cropBoundaryHolder2;
            }
            synchronized (this) {
                cropBoundaryHolder = CropBoundaryHolder.f11651d;
                if (cropBoundaryHolder == null) {
                    cropBoundaryHolder = new CropBoundaryHolder(0);
                    CropBoundaryHolder.f11651d = cropBoundaryHolder;
                }
            }
            return cropBoundaryHolder;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CropBoundaryHolder(int i11) {
        this();
    }

    private CropBoundaryHolder() {
        this.f11652a = new RectF();
        this.f11653b = new RectF();
    }
}
