package com.samsung.android.app.sdk.deepsky.objectcapture.controller;

import af.DialogInterfaceOnClickListenerC0246d;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.app.sdk.deepsky.objectcapture.C2139R;
import com.samsung.android.app.sdk.deepsky.objectcapture.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.objectcapture.popover.DesignStudioPopOverUtil;
import com.samsung.android.app.sdk.deepsky.objectcapture.utils.PackageUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p021ay.AbstractC0878d0;
import p021ay.AbstractC0899k0;
import p203hy.AbstractC5528m;
import p252jy.C6237f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J=\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u001e\u0010\u0016\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017¢\u0006\u0002\u0010\u001aJ$\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\"\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006#"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/objectcapture/controller/DesignStudioLauncher;", "", "<init>", "()V", "TAG", "", "SKETCHBOOK_PACKAGE_NAME", "ACTION_TOOLKIT_GET_CONTENT", "EXTRA_TYPE", "EXTRA_SOURCE_IMAGE", "EXTRA_PACKAGE_INFO", "EXTRA_STUDIO_TYPE", "TYPE_IMAGE", "STUDIO_TYPE_STICKER", "isAvailable", "", "context", "Landroid/content/Context;", "launchDesignStudio", "", "anchorRectOnWindow", "Landroid/graphics/Rect;", "sourceImageProvider", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Landroid/net/Uri;", "(Landroid/content/Context;Landroid/graphics/Rect;Lkotlin/jvm/functions/Function1;)V", "startStickerToolkit", DesignStudioLauncher.EXTRA_SOURCE_IMAGE, "getPopOverOptions", "Landroid/os/Bundle;", "showEnableAppDialog", "getDialogTheme", "", "launchAppDetailsSettings", "deepsky-sdk-objectcapture-9.5.9_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class DesignStudioLauncher {
    private static final String ACTION_TOOLKIT_GET_CONTENT = "com.samsung.android.app.sketchbook.action.GET_CONTENT";
    private static final String EXTRA_PACKAGE_INFO = "packageInfo";
    private static final String EXTRA_SOURCE_IMAGE = "sourceImage";
    private static final String EXTRA_STUDIO_TYPE = "studioType";
    private static final String EXTRA_TYPE = "type";
    public static final DesignStudioLauncher INSTANCE = new DesignStudioLauncher();
    public static final String SKETCHBOOK_PACKAGE_NAME = "com.samsung.android.app.sketchbook";
    private static final String STUDIO_TYPE_STICKER = "sticker";
    private static final String TAG = "DesignStudioLauncher";
    private static final String TYPE_IMAGE = "image";

    /* JADX INFO: renamed from: com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher$launchDesignStudio$1 */
    @Metadata(m14255d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    @InterfaceC9530d(m18690c = "com.samsung.android.app.sdk.deepsky.objectcapture.controller.DesignStudioLauncher$launchDesignStudio$1", m18691f = "DesignStudioLauncher.kt", m18692l = {68}, m18693m = "invokeSuspend")
    public static final class C21401 extends AbstractC9534h implements Function2 {
        final /* synthetic */ Rect $anchorRectOnWindow;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1 $sourceImageProvider;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21401(Function1 function1, Context context, Rect rect, Continuation<? super C21401> continuation) {
            super(2, continuation);
            this.$sourceImageProvider = function1;
            this.$context = context;
            this.$anchorRectOnWindow = rect;
        }

        @Override // su.AbstractC9527a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C21401(this.$sourceImageProvider, this.$context, this.$anchorRectOnWindow, continuation);
        }

        @Override // su.AbstractC9527a
        public final Object invokeSuspend(Object obj) {
            EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                AbstractC11267qe.m20542b(obj);
                Function1 function1 = this.$sourceImageProvider;
                this.label = 1;
                obj = function1.invoke(this);
                if (obj == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
            }
            Uri uri = (Uri) obj;
            Context context = this.$context;
            boolean z9 = context instanceof Activity;
            Unit unit = Unit.f28134a;
            if (z9 && (((Activity) context).isFinishing() || ((Activity) this.$context).isDestroyed())) {
                LibLogger.m5253w(DesignStudioLauncher.TAG, "launchDesignStudio: activity gone");
                return unit;
            }
            DesignStudioLauncher.INSTANCE.startStickerToolkit(this.$context, uri, this.$anchorRectOnWindow);
            return unit;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C21401) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
        }
    }

    private DesignStudioLauncher() {
    }

    private final int getDialogTheme(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32 ? R.style.Theme.DeviceDefault.Dialog.Alert : R.style.Theme.DeviceDefault.Light.Dialog.Alert;
    }

    private final Bundle getPopOverOptions(Context context, Rect anchorRectOnWindow) {
        if (!(context instanceof Activity)) {
            return null;
        }
        try {
            DesignStudioPopOverUtil designStudioPopOverUtil = DesignStudioPopOverUtil.INSTANCE;
            if (designStudioPopOverUtil.canSupportPopOver((Activity) context)) {
                return designStudioPopOverUtil.getPopOverOptions((Activity) context, anchorRectOnWindow);
            }
            return null;
        } catch (Exception e2) {
            LibLogger.m5250e(TAG, "getPopOverOptions error : " + e2.getMessage());
            return null;
        }
    }

    private final void launchAppDetailsSettings(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", SKETCHBOOK_PACKAGE_NAME, null));
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Exception e2) {
            LibLogger.m5250e(TAG, "launchAppDetailsSettings error : " + e2.getMessage());
        }
    }

    private final void showEnableAppDialog(Context context) {
        String string = context.getString(C2139R.string.object_capture_creative_studio_app_name);
        AbstractC6405j.m14277e(string, "getString(...)");
        new AlertDialog.Builder(context, getDialogTheme(context)).setMessage(context.getString(C2139R.string.object_capture_dialog_enable_app_in_settings, string)).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).setPositiveButton(C2139R.string.object_capture_dialog_button_settings, new DialogInterfaceOnClickListenerC0246d(3, context)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnableAppDialog$lambda$1(Context context, DialogInterface dialogInterface, int i11) {
        INSTANCE.launchAppDetailsSettings(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startStickerToolkit(Context context, Uri sourceImage, Rect anchorRectOnWindow) {
        LibLogger.m5252i(TAG, "startStickerToolkit: sourceImage = " + (sourceImage != null));
        Bundle popOverOptions = getPopOverOptions(context, anchorRectOnWindow);
        LibLogger.m5252i(TAG, "startStickerToolkit: popOver = " + (popOverOptions != null));
        Intent intent = new Intent(ACTION_TOOLKIT_GET_CONTENT);
        intent.setPackage(SKETCHBOOK_PACKAGE_NAME);
        intent.addCategory("android.intent.category.DEFAULT");
        if (popOverOptions == null) {
            intent.setFlags(268435456);
        }
        if (sourceImage != null) {
            intent.putExtra("type", TYPE_IMAGE);
            intent.putExtra(EXTRA_SOURCE_IMAGE, sourceImage);
        }
        intent.putExtra(EXTRA_STUDIO_TYPE, STUDIO_TYPE_STICKER);
        intent.putExtra(EXTRA_PACKAGE_INFO, context.getPackageName());
        if (sourceImage != null) {
            try {
                context.grantUriPermission(SKETCHBOOK_PACKAGE_NAME, sourceImage, 1);
            } catch (Exception e2) {
                LibLogger.m5250e(TAG, "startStickerToolkit error : " + e2.getMessage());
                return;
            }
        }
        context.startActivity(intent, popOverOptions);
    }

    public final boolean isAvailable(Context context) {
        AbstractC6405j.m14278f(context, "context");
        return PackageUtil.INSTANCE.isPackageInstalled(context, SKETCHBOOK_PACKAGE_NAME);
    }

    public final void launchDesignStudio(Context context, Rect anchorRectOnWindow, Function1 sourceImageProvider) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(sourceImageProvider, "sourceImageProvider");
        PackageUtil packageUtil = PackageUtil.INSTANCE;
        if (!packageUtil.isPackageInstalled(context, SKETCHBOOK_PACKAGE_NAME)) {
            LibLogger.m5250e(TAG, "launchDesignStudio: package is not installed");
        } else if (!packageUtil.isPackageEnabled(context, SKETCHBOOK_PACKAGE_NAME)) {
            showEnableAppDialog(context);
        } else {
            C6237f c6237f = AbstractC0899k0.f3948a;
            AbstractC0878d0.m2345C(AbstractC0878d0.m2361c(AbstractC5528m.f25392a), null, null, new C21401(sourceImageProvider, context, anchorRectOnWindow, null), 3);
        }
    }
}
