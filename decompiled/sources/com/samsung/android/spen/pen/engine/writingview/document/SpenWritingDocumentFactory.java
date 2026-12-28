package com.samsung.android.spen.pen.engine.writingview.document;

import com.samsung.android.spen.SpenLoader;
import com.samsung.android.spen.pen.document.SpenPageDoc;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/spen/pen/engine/writingview/document/SpenWritingDocumentFactory;", "", "<init>", "()V", "createDocument", "Lcom/samsung/android/spen/pen/engine/writingview/document/SpenWritingDocument;", "pageDoc", "Lcom/samsung/android/spen/pen/document/SpenPageDoc;", "SPenApi_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class SpenWritingDocumentFactory {
    public static final SpenWritingDocumentFactory INSTANCE = new SpenWritingDocumentFactory();

    private SpenWritingDocumentFactory() {
    }

    public static final SpenWritingDocument createDocument(SpenPageDoc pageDoc) {
        ICoreSpenWritingDocument iCoreSpenWritingDocumentCreateSpenWritingDocument;
        if (pageDoc == null || (iCoreSpenWritingDocumentCreateSpenWritingDocument = SpenLoader.INSTANCE.createSpenWritingDocument(pageDoc)) == null) {
            return null;
        }
        return new SpenWritingDocument(iCoreSpenWritingDocumentCreateSpenWritingDocument);
    }
}
