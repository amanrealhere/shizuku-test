package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import af.C0244b;
import android.graphics.Rect;
import android.util.Log;
import com.samsung.android.app.sdk.deepsky.objectcapture.base.ObjectResult;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarActionManager;", "", "toolbarMenuManager", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuManager;", "selectAll", "Lkotlin/Function0;", "", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuManager;Lkotlin/jvm/functions/Function0;)V", "objectResult", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/base/ObjectResult;", "setObjectResult", "result", "getToolbarActionListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarActionListener;", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ToolbarActionManager {
    public static final String TAG = "ToolbarActionManager";
    private ObjectResult objectResult;
    private final Function0 selectAll;
    private final ToolbarMenuManager toolbarMenuManager;

    public ToolbarActionManager(ToolbarMenuManager toolbarMenuManager, Function0 selectAll) {
        AbstractC6405j.m14278f(toolbarMenuManager, "toolbarMenuManager");
        AbstractC6405j.m14278f(selectAll, "selectAll");
        this.toolbarMenuManager = toolbarMenuManager;
        this.selectAll = selectAll;
    }

    public final ToolbarActionListener getToolbarActionListener(final Rect rect) {
        AbstractC6405j.m14278f(rect, "rect");
        return new ToolbarActionListener() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarActionManager.getToolbarActionListener.1
            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarActionListener
            public void copy() {
                Log.d(ToolbarActionManager.TAG, "copy");
            }

            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarActionListener
            public void edit() {
                Log.d(ToolbarActionManager.TAG, "edit");
                ObjectResult objectResult = ToolbarActionManager.this.objectResult;
                if (objectResult != null) {
                    ToolbarActionManager.this.toolbarMenuManager.editClipperFilePath(objectResult.getOutput().getObjBitmap());
                }
            }

            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarActionListener
            public void saveAsGif() {
                Log.d(ToolbarActionManager.TAG, "saveAsGif");
            }

            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarActionListener
            public void saveAsImage() {
                Log.d(ToolbarActionManager.TAG, "saveAsImage");
            }

            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarActionListener
            public void saveAsSticker() {
                Log.d(ToolbarActionManager.TAG, "saveAsSticker");
                ObjectResult objectResult = ToolbarActionManager.this.objectResult;
                if (objectResult != null) {
                    ToolbarActionManager toolbarActionManager = ToolbarActionManager.this;
                    toolbarActionManager.toolbarMenuManager.insertClippedImage(objectResult.getOutput().getObjBitmap(), rect);
                }
            }

            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarActionListener
            public void selectAll() {
                Log.d(ToolbarActionManager.TAG, "selectAll");
                ToolbarActionManager.this.toolbarMenuManager.selectAll(ToolbarActionManager.this.selectAll);
            }

            @Override // com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.ToolbarActionListener
            public void share() {
                Log.d(ToolbarActionManager.TAG, "share");
            }
        };
    }

    public final void setObjectResult(ObjectResult result) {
        AbstractC6405j.m14278f(result, "result");
        this.objectResult = result;
    }

    public /* synthetic */ ToolbarActionManager(ToolbarMenuManager toolbarMenuManager, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(toolbarMenuManager, (i11 & 2) != 0 ? new C0244b(7) : function0);
    }
}
