package com.samsung.android.aidrawing.view.size;

import com.samsung.android.app.smartcapture.R;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/WaterMarkParams;", "", "<init>", "()V", "FoldWaterMarkParams", "BarTypeWaterMarkParams", "CHNTypeWaterMarkParams", "Lcom/samsung/android/aidrawing/view/size/WaterMarkParams$BarTypeWaterMarkParams;", "Lcom/samsung/android/aidrawing/view/size/WaterMarkParams$CHNTypeWaterMarkParams;", "Lcom/samsung/android/aidrawing/view/size/WaterMarkParams$FoldWaterMarkParams;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public abstract class WaterMarkParams {

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/WaterMarkParams$BarTypeWaterMarkParams;", "Lcom/samsung/android/aidrawing/view/size/WaterMarkParams;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class BarTypeWaterMarkParams extends WaterMarkParams {

        /* JADX INFO: renamed from: a */
        public static final BarTypeWaterMarkParams f9795a = new BarTypeWaterMarkParams();

        private BarTypeWaterMarkParams() {
            super(0);
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: a */
        public final int mo5122a() {
            return R.fraction.ai_drawing_bar_type_watermark_margin;
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: b */
        public final int mo5123b() {
            return R.fraction.ai_drawing_bar_type_watermark_size;
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: c */
        public final int mo5124c() {
            return R.fraction.ai_drawing_bar_type_watermark_text_margin_start;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/WaterMarkParams$CHNTypeWaterMarkParams;", "Lcom/samsung/android/aidrawing/view/size/WaterMarkParams;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class CHNTypeWaterMarkParams extends WaterMarkParams {

        /* JADX INFO: renamed from: a */
        public static final CHNTypeWaterMarkParams f9796a = new CHNTypeWaterMarkParams();

        private CHNTypeWaterMarkParams() {
            super(0);
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: a */
        public final int mo5122a() {
            return R.fraction.ai_drawing_chn_type_watermark_margin;
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: b */
        public final int mo5123b() {
            return R.fraction.ai_drawing_chn_type_watermark_size;
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: c */
        public final int mo5124c() {
            return R.fraction.ai_drawing_chn_type_watermark_text_margin_start;
        }
    }

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/aidrawing/view/size/WaterMarkParams$FoldWaterMarkParams;", "Lcom/samsung/android/aidrawing/view/size/WaterMarkParams;", "<init>", "()V", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class FoldWaterMarkParams extends WaterMarkParams {

        /* JADX INFO: renamed from: a */
        public static final FoldWaterMarkParams f9797a = new FoldWaterMarkParams();

        private FoldWaterMarkParams() {
            super(0);
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: a */
        public final int mo5122a() {
            return R.fraction.ai_drawing_fold_watermark_margin;
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: b */
        public final int mo5123b() {
            return R.fraction.ai_drawing_fold_watermark_size;
        }

        @Override // com.samsung.android.aidrawing.view.size.WaterMarkParams
        /* JADX INFO: renamed from: c */
        public final int mo5124c() {
            return R.fraction.ai_drawing_fold_watermark_text_margin_start;
        }
    }

    public /* synthetic */ WaterMarkParams(int i11) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo5122a();

    /* JADX INFO: renamed from: b */
    public abstract int mo5123b();

    /* JADX INFO: renamed from: c */
    public abstract int mo5124c();

    private WaterMarkParams() {
    }
}
