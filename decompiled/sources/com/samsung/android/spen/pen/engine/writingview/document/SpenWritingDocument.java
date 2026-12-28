package com.samsung.android.spen.pen.engine.writingview.document;

import com.samsung.android.core.p063ai.sdkcommon.ExtensionConst;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0018"}, m14256d2 = {"Lcom/samsung/android/spen/pen/engine/writingview/document/SpenWritingDocument;", "", "coreImpl", "Lcom/samsung/android/spen/pen/engine/writingview/document/ICoreSpenWritingDocument;", "<init>", "(Lcom/samsung/android/spen/pen/engine/writingview/document/ICoreSpenWritingDocument;)V", "getCoreImpl$SPenApi_release", "()Lcom/samsung/android/spen/pen/engine/writingview/document/ICoreSpenWritingDocument;", "handle", "", "getHandle", "()J", "isValid", "", "()Z", IParameterKey.SRC_WIDTH, "", "getWidth", "()I", IParameterKey.SRC_HEIGHT, "getHeight", ExtensionConst.VALUE_SCS_OP_CLOSE, "", "unwrap", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenWritingDocument {
    private final ICoreSpenWritingDocument coreImpl;

    public SpenWritingDocument(ICoreSpenWritingDocument coreImpl) {
        AbstractC6405j.m14278f(coreImpl, "coreImpl");
        this.coreImpl = coreImpl;
    }

    public final void close() {
        this.coreImpl.close();
    }

    /* JADX INFO: renamed from: getCoreImpl$SPenApi_release, reason: from getter */
    public final ICoreSpenWritingDocument getCoreImpl() {
        return this.coreImpl;
    }

    public final long getHandle() {
        return this.coreImpl.getHandle();
    }

    public final int getHeight() {
        return this.coreImpl.getHeight();
    }

    public final int getWidth() {
        return this.coreImpl.getWidth();
    }

    public final boolean isValid() {
        return this.coreImpl.isValid();
    }

    public final Object unwrap() {
        return this.coreImpl.getRawObject();
    }
}
