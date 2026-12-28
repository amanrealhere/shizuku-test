package p265kk;

import android.graphics.PointF;
import com.samsung.android.app.smartcapture.smartselect.preview.SegmentImageView;
import com.samsung.android.app.smartcapture.smartselect.preview.ShapePreviewActivity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.utils.ObjectCaptureFeature;

/* JADX INFO: renamed from: kk.e */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC6369e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28082a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ShapePreviewActivity f28083b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f28084c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ float f28085d;

    public /* synthetic */ RunnableC6369e(ShapePreviewActivity shapePreviewActivity, float f11, float f12) {
        this.f28083b = shapePreviewActivity;
        this.f28084c = f11;
        this.f28085d = f12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28082a) {
            case 0:
                ShapePreviewActivity shapePreviewActivity = this.f28083b;
                shapePreviewActivity.f16047e3.setX(this.f28084c);
                SegmentImageView segmentImageView = shapePreviewActivity.f16047e3;
                float f11 = this.f28085d;
                segmentImageView.setY(f11);
                if (ObjectCaptureFeature.m8288a(shapePreviewActivity.f15934a)) {
                    shapePreviewActivity.f15921R2.m8336n(new PointF(shapePreviewActivity.f16047e3.getX(), shapePreviewActivity.f16047e3.getY()), 1.0f);
                }
                if (shapePreviewActivity.f15917O2) {
                    shapePreviewActivity.m7724M(false, false);
                }
                if (shapePreviewActivity.f16064v3.f15852b.getVisibility() != 0) {
                    shapePreviewActivity.f16063u3.m7705f(f11);
                    break;
                }
                break;
            default:
                ShapePreviewActivity shapePreviewActivity2 = this.f28083b;
                if (!shapePreviewActivity2.f16033I3) {
                    shapePreviewActivity2.f16047e3.setImageBitmap(shapePreviewActivity2.f16025A3);
                }
                shapePreviewActivity2.f16047e3.setX(this.f28084c);
                shapePreviewActivity2.f16047e3.setY(this.f28085d);
                if (ObjectCaptureFeature.m8288a(shapePreviewActivity2.f15934a)) {
                    shapePreviewActivity2.f15921R2.m8336n(new PointF(shapePreviewActivity2.f16047e3.getX(), shapePreviewActivity2.f16047e3.getY()), 1.0f);
                }
                break;
        }
    }

    public /* synthetic */ RunnableC6369e(ShapePreviewActivity shapePreviewActivity, float f11, float f12, int i11) {
        this.f28083b = shapePreviewActivity;
        this.f28084c = f11;
        this.f28085d = f12;
    }
}
