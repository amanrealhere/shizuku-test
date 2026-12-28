package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.samsung.android.app.smartcapture.baseutil.device.DeviceUtils;
import com.samsung.android.app.smartcapture.baseutil.file.FileUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.pkg.ShareUtils;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m14256d2 = {"<anonymous>", "", "it"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarShareButton$invoke$2$1$1", m18691f = "ToolbarShareButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarShareButton$invoke$2$1$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ ToolbarShareButton f11206e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f11207f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarShareButton$invoke$2$1$1(ToolbarShareButton toolbarShareButton, String str, Continuation continuation) {
        super(2, continuation);
        this.f11206e = toolbarShareButton;
        this.f11207f = str;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarShareButton$invoke$2$1$1(this.f11206e, this.f11207f, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ToolbarShareButton$invoke$2$1$1 toolbarShareButton$invoke$2$1$1 = (ToolbarShareButton$invoke$2$1$1) create((Unit) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        toolbarShareButton$invoke$2$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        ToolbarShareButton toolbarShareButton = this.f11206e;
        Context context = toolbarShareButton.f11191b;
        String str = this.f11207f;
        Uri uriM6435e = MediaUtils.m6435e(context, new File(str));
        if (uriM6435e == null) {
            toolbarShareButton.f11195f.m6514d("PrepareShareAndPostExecute image content uri is null", new Object[0]);
        } else {
            context.grantUriPermission("com.samsung.android.smartsuggestions", uriM6435e, 3);
            ShareUtils.f13322a.getClass();
            Intent intentM6562b = ShareUtils.Companion.m6562b(uriM6435e, "image/png", 134217731);
            if (!DeviceUtils.m6303a0(context)) {
                intentM6562b.putExtra("more_actions_quick_connect", 1);
            }
            Bundle bundle = new Bundle();
            bundle.putString("originalImageFilePath", str);
            context.startActivity(ShareUtils.Companion.m6561a(intentM6562b, null, "smart_select", bundle, FileUtils.m6411m(context, uriM6435e)));
        }
        return Unit.f28134a;
    }
}
