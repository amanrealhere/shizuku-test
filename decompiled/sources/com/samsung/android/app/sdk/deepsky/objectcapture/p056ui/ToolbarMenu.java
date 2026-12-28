package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.R;
import android.content.Context;
import android.util.Log;
import com.samsung.android.app.routine.CaptureRoutineContract;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.sesl.visualeffect.lighteffects.radialgrad.WiggleAnimationConfig;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import mu.AbstractC7336s;
import p545x9.AbstractC11726g0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\u0018\u00002\u00020\u0001:\u0001$B]\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010 \u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0013¨\u0006%"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu;", "", "authForEdit", "", "authForSticker", "toolbarMenuList", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuItem;", "stickerCallBackListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/StickerCallbackListener;", ServiceManagerUtil.PHOTO_EDIT_EXTRA_ORIGINAL_FILE_PATH_KEY, "titleColor", "", "generateStickersEnabled", "", "authForGenerateStickers", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/StickerCallbackListener;Ljava/lang/String;Ljava/lang/Integer;ZLjava/lang/String;)V", "getAuthForEdit", "()Ljava/lang/String;", "getAuthForSticker", "getToolbarMenuList", "()Ljava/util/List;", "getStickerCallBackListener", "()Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/StickerCallbackListener;", "setStickerCallBackListener", "(Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/StickerCallbackListener;)V", "getOriginalFilePath", "getTitleColor", "()Ljava/lang/Integer;", "setTitleColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getGenerateStickersEnabled", "()Z", "getAuthForGenerateStickers", "Builder", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ToolbarMenu {
    private final String authForEdit;
    private final String authForGenerateStickers;
    private final String authForSticker;
    private final boolean generateStickersEnabled;
    private final String originalFilePath;
    private StickerCallbackListener stickerCallBackListener;
    private Integer titleColor;
    private final List<ToolbarMenuItem> toolbarMenuList;

    @Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010J\u0016\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0007J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0007J\u0016\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0013J\u0016\u0010 \u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0013J\u0016\u0010!\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0013J\u001e\u0010\"\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0007J\u0016\u0010#\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0013J*\u0010$\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00072\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\rJ\u0016\u0010&\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0013J&\u0010'\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0013J\u0006\u0010*\u001a\u00020+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu$Builder;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "authForEdit", "", "authForSticker", "toolbarMenuList", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuItem;", "stickerCallBackListener", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/StickerCallbackListener;", ServiceManagerUtil.PHOTO_EDIT_EXTRA_ORIGINAL_FILE_PATH_KEY, "titleColor", "", "Ljava/lang/Integer;", "generateStickersEnabled", "", "authForGenerateStickers", "setTitleColor", "", WiggleAnimationConfig.KEY_COLORINT, "setGenerateStickers", CaptureRoutineContract.Tool.PARAM_ENABLED, "authorities", "setOriginalFilePath", "filePath", "addCopy", "order", "useDefaultOption", "addShare", "addSaveAsImage", "addEdit", "addSelectAll", "addSaveAsSticker", "listener", "addSaveAsGif", "addMenu", "id", "title", "build", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu;", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class Builder {
        private String authForEdit;
        private String authForGenerateStickers;
        private String authForSticker;
        private final Context context;
        private boolean generateStickersEnabled;
        private String originalFilePath;
        private StickerCallbackListener stickerCallBackListener;
        private Integer titleColor;
        private final List<ToolbarMenuItem> toolbarMenuList;

        public Builder(Context context) {
            AbstractC6405j.m14278f(context, "context");
            this.context = context;
            this.authForEdit = "";
            this.authForSticker = "";
            this.toolbarMenuList = new ArrayList();
            this.originalFilePath = "";
            this.authForGenerateStickers = "";
        }

        public static /* synthetic */ Builder addSaveAsSticker$default(Builder builder, int i11, boolean z9, String str, StickerCallbackListener stickerCallbackListener, int i12, Object obj) {
            if ((i12 & 8) != 0) {
                stickerCallbackListener = null;
            }
            return builder.addSaveAsSticker(i11, z9, str, stickerCallbackListener);
        }

        public final Builder addCopy(int order, boolean useDefaultOption) {
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list == null || !list.isEmpty()) {
                for (ToolbarMenuItem toolbarMenuItem : list) {
                    if (toolbarMenuItem.getId() == 0 || toolbarMenuItem.getOrder() == order) {
                        Log.i(ToolbarMenuManager.TAG, "Please check addCopy.");
                        return this;
                    }
                }
            }
            List<ToolbarMenuItem> list2 = this.toolbarMenuList;
            String string = this.context.getString(R.string.copy);
            AbstractC6405j.m14277e(string, "getString(...)");
            list2.add(new ToolbarMenuItem(0, order, string, useDefaultOption, false, 16, null));
            return this;
        }

        public final Builder addEdit(int order, boolean useDefaultOption, String authorities) {
            AbstractC6405j.m14278f(authorities, "authorities");
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list == null || !list.isEmpty()) {
                for (ToolbarMenuItem toolbarMenuItem : list) {
                    if (toolbarMenuItem.getId() == 4 || toolbarMenuItem.getOrder() == order) {
                        Log.i(ToolbarMenuManager.TAG, "Please check addShare.");
                        return this;
                    }
                }
            }
            this.authForEdit = authorities;
            List<ToolbarMenuItem> list2 = this.toolbarMenuList;
            String string = this.context.getString(C2139R.string.object_capture_popup_main_item_edit);
            AbstractC6405j.m14277e(string, "getString(...)");
            list2.add(new ToolbarMenuItem(4, order, string, useDefaultOption, false, 16, null));
            return this;
        }

        public final Builder addMenu(int id2, int order, String title, boolean useDefaultOption) {
            AbstractC6405j.m14278f(title, "title");
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list == null || !list.isEmpty()) {
                for (ToolbarMenuItem toolbarMenuItem : list) {
                    if (toolbarMenuItem.getId() == id2 || toolbarMenuItem.getOrder() == order) {
                        Log.i(ToolbarMenuManager.TAG, "Please check addMenu.");
                        return this;
                    }
                }
            }
            this.toolbarMenuList.add(new ToolbarMenuItem(id2, order, title, useDefaultOption, false, 16, null));
            return this;
        }

        public final Builder addSaveAsGif(int order, boolean useDefaultOption) {
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list == null || !list.isEmpty()) {
                for (ToolbarMenuItem toolbarMenuItem : list) {
                    if (toolbarMenuItem.getId() == 6 || toolbarMenuItem.getOrder() == order) {
                        Log.i(ToolbarMenuManager.TAG, "Please check addSaveAsSticker.");
                        return this;
                    }
                }
            }
            List<ToolbarMenuItem> list2 = this.toolbarMenuList;
            String string = this.context.getString(C2139R.string.object_capture_popup_main_item_save_as_gif);
            AbstractC6405j.m14277e(string, "getString(...)");
            list2.add(new ToolbarMenuItem(6, order, string, useDefaultOption, false, 16, null));
            return this;
        }

        public final Builder addSaveAsImage(int order, boolean useDefaultOption) {
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list == null || !list.isEmpty()) {
                for (ToolbarMenuItem toolbarMenuItem : list) {
                    if (toolbarMenuItem.getId() == 2 || toolbarMenuItem.getOrder() == order) {
                        Log.i(ToolbarMenuManager.TAG, "Please check addSaveAsImage.");
                        return this;
                    }
                }
            }
            List<ToolbarMenuItem> list2 = this.toolbarMenuList;
            String string = this.context.getString(C2139R.string.object_capture_popup_main_item_save_as_image);
            AbstractC6405j.m14277e(string, "getString(...)");
            list2.add(new ToolbarMenuItem(2, order, string, useDefaultOption, false, 16, null));
            return this;
        }

        public final Builder addSaveAsSticker(int order, boolean useDefaultOption, String authorities, StickerCallbackListener listener) {
            AbstractC6405j.m14278f(authorities, "authorities");
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list == null || !list.isEmpty()) {
                for (ToolbarMenuItem toolbarMenuItem : list) {
                    if (toolbarMenuItem.getId() == 3 || toolbarMenuItem.getOrder() == order) {
                        Log.i(ToolbarMenuManager.TAG, "Please check addSaveAsSticker.");
                        return this;
                    }
                }
            }
            this.authForSticker = authorities;
            this.stickerCallBackListener = listener;
            List<ToolbarMenuItem> list2 = this.toolbarMenuList;
            String string = this.context.getString(C2139R.string.object_capture_popup_main_item_Save_as_sticker);
            AbstractC6405j.m14277e(string, "getString(...)");
            list2.add(new ToolbarMenuItem(3, order, string, useDefaultOption, false, 16, null));
            return this;
        }

        public final Builder addSelectAll(int order, boolean useDefaultOption) {
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list == null || !list.isEmpty()) {
                for (ToolbarMenuItem toolbarMenuItem : list) {
                    if (toolbarMenuItem.getId() == 5 || toolbarMenuItem.getOrder() == order) {
                        Log.i(ToolbarMenuManager.TAG, "Please check addSelectAll.");
                        return this;
                    }
                }
            }
            List<ToolbarMenuItem> list2 = this.toolbarMenuList;
            String string = this.context.getString(C2139R.string.object_capture_popup_main_item_select_all);
            AbstractC6405j.m14277e(string, "getString(...)");
            list2.add(new ToolbarMenuItem(5, order, string, useDefaultOption, false, 16, null));
            return this;
        }

        public final Builder addShare(int order, boolean useDefaultOption) {
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list == null || !list.isEmpty()) {
                for (ToolbarMenuItem toolbarMenuItem : list) {
                    if (toolbarMenuItem.getId() == 1 || toolbarMenuItem.getOrder() == order) {
                        Log.i(ToolbarMenuManager.TAG, "Please check addShare.");
                        return this;
                    }
                }
            }
            List<ToolbarMenuItem> list2 = this.toolbarMenuList;
            String string = this.context.getString(C2139R.string.object_capture_popup_main_item_share);
            AbstractC6405j.m14277e(string, "getString(...)");
            list2.add(new ToolbarMenuItem(1, order, string, useDefaultOption, false, 16, null));
            return this;
        }

        public final ToolbarMenu build() {
            List<ToolbarMenuItem> list = this.toolbarMenuList;
            if (list.size() > 1) {
                AbstractC7336s.m15787q(list, new Comparator() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenu$Builder$build$$inlined$sortBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t5, T t8) {
                        return AbstractC11726g0.m21021b(Integer.valueOf(((ToolbarMenuItem) t5).getOrder()), Integer.valueOf(((ToolbarMenuItem) t8).getOrder()));
                    }
                });
            }
            return new ToolbarMenu(this.authForEdit, this.authForSticker, this.toolbarMenuList, this.stickerCallBackListener, this.originalFilePath, this.titleColor, this.generateStickersEnabled, this.authForGenerateStickers, null);
        }

        public final Builder setGenerateStickers(boolean enabled, String authorities) {
            AbstractC6405j.m14278f(authorities, "authorities");
            this.generateStickersEnabled = enabled;
            this.authForGenerateStickers = authorities;
            return this;
        }

        public final Builder setOriginalFilePath(String filePath) {
            AbstractC6405j.m14278f(filePath, "filePath");
            this.originalFilePath = filePath;
            return this;
        }

        public final void setTitleColor(int color) {
            this.titleColor = Integer.valueOf(color);
        }
    }

    public /* synthetic */ ToolbarMenu(String str, String str2, List list, StickerCallbackListener stickerCallbackListener, String str3, Integer num, boolean z9, String str4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, stickerCallbackListener, str3, num, z9, str4);
    }

    public final String getAuthForEdit() {
        return this.authForEdit;
    }

    public final String getAuthForGenerateStickers() {
        return this.authForGenerateStickers;
    }

    public final String getAuthForSticker() {
        return this.authForSticker;
    }

    public final boolean getGenerateStickersEnabled() {
        return this.generateStickersEnabled;
    }

    public final String getOriginalFilePath() {
        return this.originalFilePath;
    }

    public final StickerCallbackListener getStickerCallBackListener() {
        return this.stickerCallBackListener;
    }

    public final Integer getTitleColor() {
        return this.titleColor;
    }

    public final List<ToolbarMenuItem> getToolbarMenuList() {
        return this.toolbarMenuList;
    }

    public final void setStickerCallBackListener(StickerCallbackListener stickerCallbackListener) {
        this.stickerCallBackListener = stickerCallbackListener;
    }

    public final void setTitleColor(Integer num) {
        this.titleColor = num;
    }

    private ToolbarMenu(String str, String str2, List<ToolbarMenuItem> list, StickerCallbackListener stickerCallbackListener, String str3, Integer num, boolean z9, String str4) {
        this.authForEdit = str;
        this.authForSticker = str2;
        this.toolbarMenuList = list;
        this.stickerCallBackListener = stickerCallbackListener;
        this.originalFilePath = str3;
        this.titleColor = num;
        this.generateStickersEnabled = z9;
        this.authForGenerateStickers = str4;
    }

    public /* synthetic */ ToolbarMenu(String str, String str2, List list, StickerCallbackListener stickerCallbackListener, String str3, Integer num, boolean z9, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i11 & 8) != 0 ? null : stickerCallbackListener, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? null : num, (i11 & 64) != 0 ? false : z9, (i11 & 128) != 0 ? "" : str4);
    }
}
