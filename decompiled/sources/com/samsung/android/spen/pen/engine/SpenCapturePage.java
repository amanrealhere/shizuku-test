package com.samsung.android.spen.pen.engine;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\r\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0017R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/spen/pen/engine/SpenCapturePage;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "coreImpl", "Lcom/samsung/android/spen/pen/engine/ICoreSpenCapturePage;", "setPageDoc", "", "pageDoc", "Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "capturePage", "Landroid/graphics/Bitmap;", "ratio", "", IParameterKey.SRC_WIDTH, "", IParameterKey.SRC_HEIGHT, "captureRect", ImageConst.KEY_RECT, "Landroid/graphics/RectF;", ExtensionConst.VALUE_SCS_OP_CLOSE, "()Lkotlin/Unit;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenCapturePage {
    private final ICoreSpenCapturePage coreImpl;

    public SpenCapturePage(Context context) {
        this.coreImpl = context != null ? SpenLoader.INSTANCE.createSpenCapturePage(context) : null;
    }

    public final Bitmap capturePage(float ratio) {
        ICoreSpenCapturePage iCoreSpenCapturePage = this.coreImpl;
        if (iCoreSpenCapturePage != null) {
            return iCoreSpenCapturePage.capturePage(ratio);
        }
        return null;
    }

    public final Bitmap captureRect(RectF rect) {
        ICoreSpenCapturePage iCoreSpenCapturePage = this.coreImpl;
        if (iCoreSpenCapturePage != null) {
            return iCoreSpenCapturePage.captureRect(rect);
        }
        return null;
    }

    public final Unit close() {
        ICoreSpenCapturePage iCoreSpenCapturePage = this.coreImpl;
        if (iCoreSpenCapturePage == null) {
            return null;
        }
        iCoreSpenCapturePage.close();
        return Unit.f28134a;
    }

    public final void setPageDoc(SpenPageDoc pageDoc) {
        ICoreSpenCapturePage iCoreSpenCapturePage = this.coreImpl;
        if (iCoreSpenCapturePage != null) {
            iCoreSpenCapturePage.setPageDoc(pageDoc != null ? pageDoc.getCoreImpl() : null);
        }
    }

    public final Bitmap capturePage(int width, int height) {
        ICoreSpenCapturePage iCoreSpenCapturePage = this.coreImpl;
        if (iCoreSpenCapturePage != null) {
            return iCoreSpenCapturePage.capturePage(width, height);
        }
        return null;
    }
}
