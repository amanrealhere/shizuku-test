package com.samsung.android.app.smartcapture.aiassist.controller;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0568v0;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectInfo;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.smartcapture.aiassist.controller.objectcapture.ObjectCaptureDataManager;
import com.samsung.android.app.smartcapture.aiassist.controller.state.ObjectCaptureUiState;
import com.samsung.android.app.smartcapture.aiassist.sticker.PhotoEditorServiceManager;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.solution.model.ClippedImageEntity;
import com.samsung.android.app.smartcapture.solution.solutionadapter.vision.deepsky.ObjectCaptureDrawHelperWrapper;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p021ay.AbstractC0878d0;
import p131ey.AbstractC4374e1;
import p131ey.C4410q1;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/ObjectCaptureViewModel;", "Landroidx/lifecycle/b1;", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class ObjectCaptureViewModel extends AbstractC0522b1 {

    /* JADX INFO: renamed from: H */
    public final ObjectCaptureViewModel$onStartDragListener$1 f10521H;

    /* JADX INFO: renamed from: L */
    public final ObjectCaptureViewModel$onMoveDragListener$1 f10522L;

    /* JADX INFO: renamed from: b */
    public final ObjectCaptureDataManager f10523b;

    /* JADX INFO: renamed from: c */
    public long f10524c;

    /* JADX INFO: renamed from: d */
    public boolean f10525d;

    /* JADX INFO: renamed from: e */
    public final C4410q1 f10526e;

    /* JADX INFO: renamed from: f */
    public final C4410q1 f10527f;

    /* JADX INFO: renamed from: s */
    public final PhotoEditorServiceManager f10528s;

    @Metadata(m14255d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/ObjectCaptureViewModel$Companion;", "", "<init>", "()V", "UNSELECTED_INDEX", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel$onMoveDragListener$1] */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel$onStartDragListener$1] */
    public ObjectCaptureViewModel(final Context context, ObjectCaptureDataManager dataManager) {
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(dataManager, "dataManager");
        this.f10523b = dataManager;
        Logger.f13199a.getClass();
        Logger.Companion.m6513b("ObjectCaptureViewModel");
        C4410q1 c4410q1M11836c = AbstractC4374e1.m11836c(ObjectCaptureUiState.Init.f11817a);
        this.f10526e = c4410q1M11836c;
        this.f10527f = c4410q1M11836c;
        if (Rune.f13003G) {
            PhotoEditorServiceManager photoEditorServiceManager = new PhotoEditorServiceManager(context);
            this.f10528s = photoEditorServiceManager;
            if (!photoEditorServiceManager.f12241d) {
                try {
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName(ServiceManagerUtil.PHOTO_EDIT_PACKAGE_NAME, ServiceManagerUtil.PHOTO_EDIT_SERVICE_CLASS_NAME));
                    intent.setFlags(3);
                    context.bindService(intent, photoEditorServiceManager.f12244g, 1);
                    photoEditorServiceManager.f12241d = true;
                    objM20541a = Unit.f28134a;
                } catch (Throwable th2) {
                    objM20541a = AbstractC11267qe.m20541a(th2);
                }
                Throwable thM14262a = Result.m14262a(objM20541a);
                if (thM14262a != null) {
                    photoEditorServiceManager.f12239b.mo6510b("bindService", thM14262a);
                }
            }
        }
        this.f10521H = new ObjectCaptureDrawHelper.OnStartDragListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel$onStartDragListener$1
            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper.OnStartDragListener
            public final ClipData onStarDrag() {
                Context context2 = context;
                return ClipData.newUri(context2.getContentResolver(), context2.getPackageName(), this.f10523b.f11522d);
            }
        };
        this.f10522L = new ObjectCaptureDrawHelper.OnMoveClipListener() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.ObjectCaptureViewModel$onMoveDragListener$1
            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectCaptureDrawHelper.OnMoveClipListener
            public final void onMoveClip() {
                ObjectCaptureViewModel objectCaptureViewModel = this.f10531a;
                AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(objectCaptureViewModel), null, null, new ObjectCaptureViewModel$release$1(objectCaptureViewModel, null), 3);
            }
        };
    }

    /* JADX INFO: renamed from: f */
    public final void m5623f() {
        if (this.f10525d) {
            ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = this.f10523b.f11521c;
            objectCaptureDrawHelperWrapper.f17623a.clearObjectCapture();
            objectCaptureDrawHelperWrapper.f17623a.dismissToolbar();
            this.f10525d = false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5624g() {
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new ObjectCaptureViewModel$hideIndicator$1(this, null), 3);
    }

    /* JADX INFO: renamed from: h */
    public final void m5625h(Bitmap bitmap, RectF rectF, MotionEvent motionEvent) {
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        AbstractC6405j.m14277e(bitmapCopy, "copy(...)");
        ObjectInfo objectInfo = new ObjectInfo(bitmapCopy, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
        ClippedImageEntity clippedImageEntity = new ClippedImageEntity(AbstractC10177l0.m19436b(rectF), new ObjectResult(true, objectInfo, objectInfo, AbstractC7333p.m15779i(objectInfo), 0, null, 48, null));
        bitmap.recycle();
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new ObjectCaptureViewModel$showClipResult$1(this, rectF, motionEvent, clippedImageEntity, null), 3);
    }

    /* JADX INFO: renamed from: i */
    public final void m5626i(Bitmap bitmap, RectF cropRect, MotionEvent motionEvent, ClippedImageEntity clippedImageEntity) {
        AbstractC6405j.m14278f(cropRect, "cropRect");
        if (clippedImageEntity == null) {
            m5625h(bitmap, cropRect, motionEvent);
            return;
        }
        ObjectResult objectResult = clippedImageEntity.f16665b;
        ObjectCaptureDataManager objectCaptureDataManager = this.f10523b;
        objectCaptureDataManager.getClass();
        ObjectCaptureDrawHelperWrapper objectCaptureDrawHelperWrapper = objectCaptureDataManager.f11521c;
        objectCaptureDataManager.m5874a(objectCaptureDataManager.f11519a, objectResult.getOutput().getObjBitmap());
        RectF rectF = new RectF(0.0f, 0.0f, cropRect.width(), cropRect.height());
        ObjectCaptureDrawHelper objectCaptureDrawHelper = objectCaptureDrawHelperWrapper.f17623a;
        ObjectCaptureDrawHelper objectCaptureDrawHelper2 = objectCaptureDrawHelperWrapper.f17623a;
        objectCaptureDrawHelper.setBitmapRect(rectF);
        objectCaptureDrawHelper2.setBitmap(bitmap);
        objectCaptureDrawHelper2.setBitmapRect(cropRect);
        objectCaptureDrawHelper2.setObjectResult(objectResult);
        int iFindObjectIndexByPosition = objectResult.findObjectIndexByPosition((int) (motionEvent.getX() - cropRect.left), (int) (motionEvent.getY() - cropRect.top));
        objectCaptureDataManager.m5875b(objectResult, iFindObjectIndexByPosition);
        clippedImageEntity.f16666c = iFindObjectIndexByPosition;
        if (!objectResult.isCaptured() || iFindObjectIndexByPosition == -1) {
            m5625h(bitmap, cropRect, motionEvent);
        } else {
            bitmap.recycle();
            AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new ObjectCaptureViewModel$showObjectCaptureResult$1(this, cropRect, motionEvent, clippedImageEntity, null), 3);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m5627j(MotionEvent motionEvent) {
        AbstractC0878d0.m2345C(AbstractC0568v0.m1523h(this), null, null, new ObjectCaptureViewModel$showIndicator$1(this, motionEvent, null), 3);
    }
}
