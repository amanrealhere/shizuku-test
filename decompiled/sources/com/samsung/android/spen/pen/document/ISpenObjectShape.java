package com.samsung.android.spen.pen.document;

import android.graphics.RectF;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0011H&¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/ISpenObjectShape;", "Lcom/samsung/android/spen/pen/document/ISpenObjectBase;", "setPath", "", "path", "Lcom/samsung/android/spen/pen/document/ISpenPath;", "setRect", ImageConst.KEY_RECT, "Landroid/graphics/RectF;", "regionOnly", "", "setLineStyleEffect", "effect", "Lcom/samsung/android/spen/pen/document/ISpenLineStyleEffect;", "setFillEffect", "Lcom/samsung/android/spen/pen/document/ISpenFillColorEffect;", "setLineColorEffect", "Lcom/samsung/android/spen/pen/document/ISpenLineColorEffect;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public interface ISpenObjectShape extends ISpenObjectBase {
    void setFillEffect(ISpenFillColorEffect effect);

    void setLineColorEffect(ISpenLineColorEffect effect);

    void setLineStyleEffect(ISpenLineStyleEffect effect);

    void setPath(ISpenPath path);

    @Override // com.samsung.android.spen.pen.document.ISpenObjectBase
    void setRect(RectF rect, boolean regionOnly);
}
