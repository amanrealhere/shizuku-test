package com.samsung.android.app.smartcapture.aiassist.controller.selectionrect;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import p526wg.C11450b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/selectionrect/TextHandlerTouchListenerContext;", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final /* data */ class TextHandlerTouchListenerContext {

    /* JADX INFO: renamed from: a */
    public final CropBoundaryHolder f11727a;

    /* JADX INFO: renamed from: b */
    public final TextHandlerState f11728b;

    /* JADX INFO: renamed from: c */
    public final C11450b f11729c;

    public TextHandlerTouchListenerContext(CropBoundaryHolder cropBoundaryHolder, TextHandlerState textHandlerState, C11450b c11450b) {
        AbstractC6405j.m14278f(cropBoundaryHolder, "cropBoundaryHolder");
        this.f11727a = cropBoundaryHolder;
        this.f11728b = textHandlerState;
        this.f11729c = c11450b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextHandlerTouchListenerContext)) {
            return false;
        }
        TextHandlerTouchListenerContext textHandlerTouchListenerContext = (TextHandlerTouchListenerContext) obj;
        return AbstractC6405j.m14274b(this.f11727a, textHandlerTouchListenerContext.f11727a) && this.f11728b.equals(textHandlerTouchListenerContext.f11728b) && this.f11729c.equals(textHandlerTouchListenerContext.f11729c);
    }

    public final int hashCode() {
        return this.f11729c.hashCode() + ((this.f11728b.hashCode() + (this.f11727a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TextHandlerTouchListenerContext(cropBoundaryHolder=" + this.f11727a + ", textHandlerState=" + this.f11728b + ", callback=" + this.f11729c + ")";
    }
}
