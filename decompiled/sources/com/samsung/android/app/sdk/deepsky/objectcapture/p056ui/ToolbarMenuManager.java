package com.samsung.android.app.sdk.deepsky.objectcapture.p056ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.PhotoEditorServiceManager;
import com.samsung.android.app.sdk.deepsky.objectcapture.controller.StickerCenterServiceManager;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.popover.DeviceType;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.C2paEmbedder;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.ServiceManagerUtil;
import com.samsung.android.app.sdk.deepsky.objectcapture.video.VideoClipper;
import com.samsung.android.lib.episode.EternalContract;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import com.samsung.android.settings.external.ExternalSettingsProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p522w9.AbstractC11267qe;
import q00.AbstractC8471a;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 >2\u00020\u0001:\u0001>B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\nJ\r\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0014J\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020#J\u0006\u0010%\u001a\u00020\u0012J\u0016\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020#J\u0006\u0010)\u001a\u00020*J\u0012\u0010+\u001a\u00020\u001b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\fJ\b\u0010-\u001a\u00020\u001bH\u0002J\b\u0010.\u001a\u00020\u001bH\u0002J\u0012\u0010/\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010\fH\u0002J\b\u00100\u001a\u00020\u001bH\u0002J\u0006\u00101\u001a\u00020\u001bJ\u0018\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0006J\u0016\u00106\u001a\u00020\u001b2\u0006\u00103\u001a\u0002042\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u00020\u001b2\u0006\u00103\u001a\u000204J\u0006\u0010:\u001a\u00020\u001bJ\u0006\u0010;\u001a\u00020\u0012J\u0014\u0010<\u001a\u00020\u001b2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuManager;", "", "context", "Landroid/content/Context;", "sourceUriForC2pa", "Lkotlin/Function0;", "Landroid/net/Uri;", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "toolbarMenu", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu;", "videoClipper", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/video/VideoClipper;", "photoEditorServiceManager", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/controller/PhotoEditorServiceManager;", "stickerCenterServiceManager", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/controller/StickerCenterServiceManager;", "stickerID", "", EternalContract.EXTRA_DEVICE_TYPE, "Lcom/samsung/android/app/sdk/deepsky/objectcapture/popover/DeviceType;", "insertJob", "Lkotlinx/coroutines/Job;", "getToolbarMenuList", "", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenuItem;", "setToolbarMenu", "", ExternalSettingsProvider.EXTRA_MENU, "getTitleColor", "", "()Ljava/lang/Integer;", "setDeviceType", "type", "hasToolbarMenu", "", "isGenerateStickersEnabled", "getFileProviderAuthority", "updateToolbarMenu", "id", "isEnabled", "createToolbarMenuBuilder", "Lcom/samsung/android/app/sdk/deepsky/objectcapture/ui/ToolbarMenu$Builder;", "init", "vc", "initPhotoEditor", "initStickerCenter", "initVideoClipper", "bindPhotoEditor", "unbindPhotoEditor", "writeClippedImage", "bitmap", "Landroid/graphics/Bitmap;", "sourceUri", "insertClippedImage", ImageConst.KEY_RECT, "Landroid/graphics/Rect;", "editClipperFilePath", "clearStickerId", "getStickerID", "selectAll", "select", "Companion", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class ToolbarMenuManager {
    public static final String TAG = "ToolbarMenuManager";
    private final Context context;
    private DeviceType deviceType;
    private Job insertJob;
    private PhotoEditorServiceManager photoEditorServiceManager;
    private final Function0 sourceUriForC2pa;
    private StickerCenterServiceManager stickerCenterServiceManager;
    private String stickerID;
    private ToolbarMenu toolbarMenu;
    private VideoClipper videoClipper;

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenuManager$clearStickerId$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenuManager$clearStickerId$1", m18691f = "ToolbarMenuManager.kt", m18692l = {180}, m18693m = "invokeSuspend")
    public static final class C21501 extends AbstractC9534h implements Function2 {
        int label;

        public C21501(Continuation<? super C21501> continuation) {
            super(2, continuation);
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ToolbarMenuManager.this.new C21501(continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Job job = ToolbarMenuManager.this.insertJob;
                if (job != null) {
                    this.label = 1;
                    if (job.mo2426l(this) == enumC9174a) {
                        return enumC9174a;
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            ToolbarMenuManager.this.insertJob = null;
            ToolbarMenuManager.this.stickerID = "";
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21501) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenuManager$insertClippedImage$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenuManager$insertClippedImage$1", m18691f = "ToolbarMenuManager.kt", m18692l = {}, m18693m = "invokeSuspend")
    public static final class C21521 extends AbstractC9534h implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Rect $rect;
        final /* synthetic */ Uri $sourceUri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21521(Bitmap bitmap, Uri uri, Rect rect, Continuation<? super C21521> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$sourceUri = uri;
            this.$rect = rect;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ToolbarMenuManager.this.new C21521(this.$bitmap, this.$sourceUri, this.$rect, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            String strWriteClippedImage = ToolbarMenuManager.this.writeClippedImage(this.$bitmap, this.$sourceUri);
            StickerCenterServiceManager stickerCenterServiceManager = ToolbarMenuManager.this.stickerCenterServiceManager;
            if (stickerCenterServiceManager == null || !stickerCenterServiceManager.isClippedStickerEnabled()) {
                PhotoEditorServiceManager photoEditorServiceManager = ToolbarMenuManager.this.photoEditorServiceManager;
                if (photoEditorServiceManager != null) {
                    photoEditorServiceManager.insertClippedImageToDB(strWriteClippedImage);
                }
            } else {
                StickerCenterServiceManager stickerCenterServiceManager2 = ToolbarMenuManager.this.stickerCenterServiceManager;
                if (stickerCenterServiceManager2 != null) {
                    DeviceType deviceType = ToolbarMenuManager.this.deviceType;
                    Rect rect = this.$rect;
                    String str = ToolbarMenuManager.this.stickerID;
                    VideoClipper videoClipper = ToolbarMenuManager.this.videoClipper;
                    stickerCenterServiceManager2.sendImageToStickerCenter(strWriteClippedImage, deviceType, rect, str, videoClipper != null ? videoClipper.getIsSupportedPoint() : false);
                }
            }
            return Unit.f28134a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21521) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    public ToolbarMenuManager(Context context, Function0 sourceUriForC2pa) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(sourceUriForC2pa, "sourceUriForC2pa");
        this.context = context;
        this.sourceUriForC2pa = sourceUriForC2pa;
        this.stickerID = "";
        this.deviceType = DeviceType.NORMAL_TYPE;
    }

    private final void bindPhotoEditor() {
        PhotoEditorServiceManager photoEditorServiceManager = this.photoEditorServiceManager;
        if (photoEditorServiceManager != null) {
            LibLogger.m5252i(TAG, "bind photoEditorServiceManager.");
            photoEditorServiceManager.bindService();
            ToolbarMenu toolbarMenu = this.toolbarMenu;
            photoEditorServiceManager.setPhotoEditorCallbackListener(toolbarMenu != null ? toolbarMenu.getStickerCallBackListener() : null);
        }
    }

    public static /* synthetic */ void init$default(ToolbarMenuManager toolbarMenuManager, VideoClipper videoClipper, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            videoClipper = null;
        }
        toolbarMenuManager.init(videoClipper);
    }

    private final void initPhotoEditor() {
        PhotoEditorServiceManager photoEditorServiceManager = new PhotoEditorServiceManager(this.context);
        this.photoEditorServiceManager = photoEditorServiceManager;
        ToolbarMenu toolbarMenu = this.toolbarMenu;
        String authForEdit = toolbarMenu != null ? toolbarMenu.getAuthForEdit() : null;
        ToolbarMenu toolbarMenu2 = this.toolbarMenu;
        photoEditorServiceManager.setAuthorities(authForEdit, toolbarMenu2 != null ? toolbarMenu2.getAuthForSticker() : null);
    }

    private final void initStickerCenter() {
        String authForSticker;
        Context context = this.context;
        ToolbarMenu toolbarMenu = this.toolbarMenu;
        if (toolbarMenu == null || (authForSticker = toolbarMenu.getAuthForSticker()) == null) {
            authForSticker = "";
        }
        StickerCenterServiceManager stickerCenterServiceManager = new StickerCenterServiceManager(context, authForSticker);
        stickerCenterServiceManager.init();
        if (!stickerCenterServiceManager.isClippedStickerEnabled()) {
            bindPhotoEditor();
        }
        this.stickerCenterServiceManager = stickerCenterServiceManager;
    }

    private final void initVideoClipper(VideoClipper vc2) {
        if (this.videoClipper != null || vc2 == null) {
            return;
        }
        this.videoClipper = vc2;
    }

    public final void clearStickerId() {
        LibLogger.m5249d(TAG, "clearStickerId : stickerId(before) = " + this.stickerID);
        AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new C21501(null), 3);
    }

    public final ToolbarMenu.Builder createToolbarMenuBuilder() {
        return new ToolbarMenu.Builder(this.context);
    }

    public final void editClipperFilePath(Bitmap bitmap) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        PhotoEditorServiceManager photoEditorServiceManager = this.photoEditorServiceManager;
        if (photoEditorServiceManager != null) {
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new ToolbarMenuManager$editClipperFilePath$1$1(this, bitmap, (Uri) this.sourceUriForC2pa.invoke(), photoEditorServiceManager, null), 3);
        }
    }

    public final String getFileProviderAuthority() {
        ToolbarMenu toolbarMenu = this.toolbarMenu;
        if (toolbarMenu == null) {
            return "";
        }
        String authForGenerateStickers = toolbarMenu.getAuthForGenerateStickers();
        if (authForGenerateStickers.length() == 0) {
            authForGenerateStickers = toolbarMenu.getAuthForSticker();
            if (authForGenerateStickers.length() == 0) {
                return toolbarMenu.getAuthForEdit();
            }
        }
        return authForGenerateStickers;
    }

    public final String getStickerID() {
        return this.stickerID;
    }

    public final Integer getTitleColor() {
        ToolbarMenu toolbarMenu = this.toolbarMenu;
        if (toolbarMenu != null) {
            return toolbarMenu.getTitleColor();
        }
        return null;
    }

    public final List<ToolbarMenuItem> getToolbarMenuList() {
        List<ToolbarMenuItem> toolbarMenuList;
        ToolbarMenu toolbarMenu = this.toolbarMenu;
        return (toolbarMenu == null || (toolbarMenuList = toolbarMenu.getToolbarMenuList()) == null) ? new ArrayList() : toolbarMenuList;
    }

    public final boolean hasToolbarMenu() {
        return this.toolbarMenu != null;
    }

    public final void init(VideoClipper vc2) {
        initVideoClipper(vc2);
        initPhotoEditor();
        initStickerCenter();
    }

    public final void insertClippedImage(Bitmap bitmap, Rect rect) {
        AbstractC6405j.m14278f(bitmap, "bitmap");
        AbstractC6405j.m14278f(rect, "rect");
        String strM17547h = AbstractC8471a.m17547h(System.currentTimeMillis(), "MySticker_");
        this.stickerID = strM17547h;
        LibLogger.m5249d(TAG, "insertClippedImage : stickerId(after) = " + strM17547h);
        this.insertJob = AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC0899k0.f3948a), null, null, new C21521(bitmap, (Uri) this.sourceUriForC2pa.invoke(), rect, null), 3);
    }

    public final boolean isGenerateStickersEnabled() {
        ToolbarMenu toolbarMenu = this.toolbarMenu;
        if (toolbarMenu != null) {
            return toolbarMenu.getGenerateStickersEnabled();
        }
        return false;
    }

    public final void selectAll(Function0 select) {
        AbstractC6405j.m14278f(select, "select");
        select.invoke();
    }

    public final void setDeviceType(DeviceType type) {
        AbstractC6405j.m14278f(type, "type");
        this.deviceType = type;
    }

    public final void setToolbarMenu(ToolbarMenu menu) {
        AbstractC6405j.m14278f(menu, "menu");
        this.toolbarMenu = menu;
    }

    public final void unbindPhotoEditor() {
        PhotoEditorServiceManager photoEditorServiceManager = this.photoEditorServiceManager;
        if (photoEditorServiceManager != null) {
            LibLogger.m5252i(TAG, "unbind photoEditorServiceManager.");
            photoEditorServiceManager.unbindService();
        }
        this.photoEditorServiceManager = null;
    }

    public final void updateToolbarMenu(int id2, boolean isEnabled) {
        Object next;
        ToolbarMenu toolbarMenu = this.toolbarMenu;
        if (toolbarMenu != null) {
            Iterator<T> it = toolbarMenu.getToolbarMenuList().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ToolbarMenuItem) next).getId() != id2);
            ToolbarMenuItem toolbarMenuItem = (ToolbarMenuItem) next;
            if (toolbarMenuItem != null) {
                toolbarMenuItem.setEnabled(isEnabled);
            }
        }
    }

    public final String writeClippedImage(Bitmap bitmap, Uri sourceUri) {
        Object objM20541a;
        AbstractC6405j.m14278f(bitmap, "bitmap");
        String imageClipperFilePath = ServiceManagerUtil.INSTANCE.getImageClipperFilePath(bitmap, this.context);
        if (imageClipperFilePath.length() > 0) {
            try {
                C2paEmbedder.INSTANCE.embed(this.context, imageClipperFilePath, sourceUri);
                objM20541a = Unit.f28134a;
            } catch (Throwable th2) {
                objM20541a = AbstractC11267qe.m20541a(th2);
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                LibLogger.m5251e(TAG, "writeClippedImage: C2PA embed error", thM14262a);
            }
        }
        return imageClipperFilePath;
    }

    public /* synthetic */ ToolbarMenuManager(Context context, Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? new Function0() { // from class: com.samsung.android.app.sdk.deepsky.objectcapture.ui.ToolbarMenuManager.1
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function0);
    }
}
