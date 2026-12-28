package com.samsung.android.spen.pen.document;

import android.content.pm.PackageManager;
import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.spen.SpenLoader;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ&\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fJ6\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fJ\u0006\u0010\u0017\u001a\u00020\nJ\u0006\u0010\u0018\u001a\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, m14256d2 = {"Lcom/samsung/android/spen/pen/document/SpenPath;", "", "coreImpl", "Lcom/samsung/android/spen/pen/document/ISpenPath;", "<init>", "(Lcom/samsung/android/spen/pen/document/ISpenPath;)V", "()V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/document/ISpenPath;", "moveTo", "", "x", "", "y", "lineTo", "quadTo", "x1", "y1", "x2", "y2", "cubicTo", "x3", "y3", ExtensionConst.VALUE_SCS_OP_CLOSE, "unwrap", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenPath {
    private final ISpenPath coreImpl;

    public SpenPath(ISpenPath coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final void close() {
        this.coreImpl.close();
    }

    public final void cubicTo(float x2, float y6, float x5, float y11, float x11, float y12) {
        this.coreImpl.cubicTo(x2, y6, x5, y11, x11, y12);
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ISpenPath getCoreImpl() {
        return this.coreImpl;
    }

    public final void lineTo(float x2, float y6) {
        this.coreImpl.lineTo(x2, y6);
    }

    public final void moveTo(float x2, float y6) {
        this.coreImpl.moveTo(x2, y6);
    }

    public final void quadTo(float x2, float y6, float x5, float y11) {
        this.coreImpl.quadTo(x2, y6, x5, y11);
    }

    public final Object unwrap() {
        return this.coreImpl.getRawObject();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SpenPath() throws NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        ISpenPath iSpenPathCreateSpenPath = SpenLoader.INSTANCE.createSpenPath();
        AbstractC6405j.m14275c(iSpenPathCreateSpenPath);
        this(iSpenPathCreateSpenPath);
    }
}
