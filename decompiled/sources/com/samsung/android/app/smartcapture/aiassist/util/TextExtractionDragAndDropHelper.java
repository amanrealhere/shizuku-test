package com.samsung.android.app.smartcapture.aiassist.util;

import android.content.Context;
import android.view.View;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.controller.selectionrect.TextDragAndDropListener;
import com.samsung.android.app.smartcapture.aiassist.p061vi.util.DimensionUtilsKt;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/TextExtractionDragAndDropHelper;", "", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class TextExtractionDragAndDropHelper {

    /* JADX INFO: renamed from: a */
    public final Context f12463a;

    /* JADX INFO: renamed from: b */
    public final View f12464b;

    /* JADX INFO: renamed from: c */
    public final int f12465c;

    /* JADX INFO: renamed from: d */
    public final int f12466d;

    /* JADX INFO: renamed from: e */
    public final LoggerBase f12467e;

    /* JADX INFO: renamed from: f */
    public final boolean f12468f;

    /* JADX INFO: renamed from: g */
    public TextDragAndDropListener f12469g;

    @Metadata(m14255d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/TextExtractionDragAndDropHelper$Companion;", "", "<init>", "()V", "CLIP_DATA_LABEL", "", "MAX_LINES", "", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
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

    public TextExtractionDragAndDropHelper(Context context, View view) {
        AbstractC6405j.m14278f(context, "context");
        this.f12463a = context;
        this.f12464b = view;
        this.f12465c = (int) DimensionUtilsKt.m6136a(context.getResources().getDimension(R.dimen.drag_and_drop_shadow_max_width));
        this.f12466d = (int) DimensionUtilsKt.m6136a(context.getResources().getDimension(R.dimen.drag_and_drop_shadow_max_height));
        Logger.f13199a.getClass();
        this.f12467e = Logger.Companion.m6513b("TextExtractionDragAndDropHelper");
        this.f12468f = true;
    }
}
