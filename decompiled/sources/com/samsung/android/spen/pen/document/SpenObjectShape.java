package com.samsung.android.spen.pen.document;

import android.content.pm.PackageManager;
import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.shapeeffect.SpenFillColorEffect;
import com.samsung.android.spen.pen.document.shapeeffect.SpenLineColorEffect;
import com.samsung.android.spen.pen.document.shapeeffect.SpenLineStyleEffect;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenObjectShape;", "Lcom/samsung/android/spen/pen/document/SpenObjectBase;", "coreShape", "Lcom/samsung/android/spen/pen/document/ISpenObjectShape;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenObjectShape;)V", "type", "", "hasStroke", "", "(IZ)V", "getCoreShape", "()Lcom/samsung/android/spen/pen/document/ISpenObjectShape;", "setPath", "", "path", "Lcom/samsung/android/spen/pen/document/SpenPath;", "setLineStyleEffect", "effect", "Lcom/samsung/android/spen/pen/document/shapeeffect/SpenLineStyleEffect;", "setFillEffect", "Lcom/samsung/android/spen/pen/document/shapeeffect/SpenFillColorEffect;", "setLineColorEffect", "Lcom/samsung/android/spen/pen/document/shapeeffect/SpenLineColorEffect;", "Companion", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenObjectShape extends SpenObjectBase {
    public static final int TYPE_POLYGON = 2;
    private final ISpenObjectShape coreShape;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpenObjectShape(ISpenObjectShape coreShape) {
        super(coreShape);
        AbstractC6405j.m14278f(coreShape, "coreShape");
        this.coreShape = coreShape;
    }

    public final ISpenObjectShape getCoreShape() {
        return this.coreShape;
    }

    public final void setFillEffect(SpenFillColorEffect effect) {
        AbstractC6405j.m14278f(effect, "effect");
        this.coreShape.setFillEffect(effect.getCoreImpl());
    }

    public final void setLineColorEffect(SpenLineColorEffect effect) {
        AbstractC6405j.m14278f(effect, "effect");
        this.coreShape.setLineColorEffect(effect.getCoreImpl());
    }

    public final void setLineStyleEffect(SpenLineStyleEffect effect) {
        AbstractC6405j.m14278f(effect, "effect");
        this.coreShape.setLineStyleEffect(effect.getCoreImpl());
    }

    public final void setPath(SpenPath path) {
        if (path != null) {
            this.coreShape.setPath(path.getCoreImpl());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenObjectShape(int i11, boolean z9) throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenObjectShape iSpenObjectShapeCreateSpenObjectShape = SpenLoader.INSTANCE.createSpenObjectShape(i11, z9);
        AbstractC6405j.m14275c(iSpenObjectShapeCreateSpenObjectShape);
        this(iSpenObjectShapeCreateSpenObjectShape);
    }
}
