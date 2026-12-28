package com.samsung.android.aidrawing.imageaction;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.samsung.android.aidrawing.application.DrawingActivity;
import com.samsung.android.aidrawing.base.Component;
import com.samsung.android.aidrawing.common.logging.Logger;
import com.samsung.android.aidrawing.common.logging.LoggerBase;
import com.samsung.android.aidrawing.databinding.AiDrawingBodyLayoutBinding;
import com.samsung.android.aidrawing.imagen.utils.BitmapSaveUtil;
import com.samsung.android.aidrawing.settings.AiDrawingSettingsProvider;
import com.samsung.android.app.smartcapture.baseutil.kotlin.CoroutineSwitcher;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p021ay.C0915p1;
import p195hi.C5422b;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/aidrawing/imageaction/ImageActionComponent;", "Lcom/samsung/android/aidrawing/base/Component;", "capture-aidrawing-0.0.1_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ImageActionComponent extends Component {

    /* JADX INFO: renamed from: d */
    public final AiDrawingBodyLayoutBinding f8970d;

    /* JADX INFO: renamed from: e */
    public C0915p1 f8971e;

    /* JADX INFO: renamed from: f */
    public final LoggerBase f8972f;

    /* JADX INFO: renamed from: g */
    public final AiDrawingSettingsProvider f8973g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageActionComponent(DrawingActivity drawingActivity, AiDrawingBodyLayoutBinding bodyLayout) {
        super(drawingActivity);
        AbstractC6405j.m14278f(bodyLayout, "bodyLayout");
        this.f8970d = bodyLayout;
        Logger.f8663a.getClass();
        this.f8972f = Logger.Companion.m4849a("ImageActionComponent");
        this.f8973g = new AiDrawingSettingsProvider(drawingActivity);
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: a */
    public final void mo4789a() {
        m4935c();
        C0915p1 c0915p1 = this.f8971e;
        if (c0915p1 != null) {
            c0915p1.mo2419e(null);
        } else {
            AbstractC6405j.m14283k("eventJob");
            throw null;
        }
    }

    @Override // com.samsung.android.aidrawing.base.Component
    /* JADX INFO: renamed from: b */
    public final void mo4790b() {
        this.f8971e = CoroutineSwitcher.Chain.m6489e(CoroutineSwitcher.m6487a(CoroutineSwitcher.f13150a).m6492d(new ImageActionComponent$startCollectEventFlow$1(this, null)), null, new C5422b(18, this), 7);
    }

    /* JADX INFO: renamed from: c */
    public final void m4935c() {
        DrawingActivity drawingActivity = this.f8397a;
        File file = new File(drawingActivity.getCacheDir().toString(), "sketch_to_image_maskBitmap.jpg");
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(drawingActivity.getCacheDir().toString(), "sketch_to_image_targetBitmap.jpg");
        if (file2.exists()) {
            file2.delete();
        }
    }

    /* JADX INFO: renamed from: d */
    public final Bitmap m4936d(String str) {
        DrawingActivity drawingActivity = this.f8397a;
        File[] fileArrListFiles = new File(drawingActivity.getCacheDir().toString()).listFiles();
        Bitmap bitmapDecodeFile = null;
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                AbstractC6405j.m14277e(name, "getName(...)");
                if (AbstractC12165o.m21672s(name, str, false)) {
                    bitmapDecodeFile = BitmapFactory.decodeFile(drawingActivity.getCacheDir().toString() + "/" + file.getName());
                }
            }
        }
        return bitmapDecodeFile;
    }

    /* JADX INFO: renamed from: e */
    public final void m4937e(Bitmap bitmap, boolean z9) {
        if (bitmap == null) {
            this.f8972f.m4853d("saveResult bitmap is null", new Object[0]);
        } else {
            BitmapSaveUtil.f9316a.getClass();
            BitmapSaveUtil.m4982b(this.f8397a, bitmap, BitmapSaveUtil.m4981a(false, new String[0]), null, z9);
        }
    }
}
