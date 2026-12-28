package com.samsung.android.app.smartcapture.aiassist.controller.capsule.creator.command;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import com.samsung.android.app.sdk.deepsky.textextraction.result.TextData;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleVisibilityCallback;
import com.samsung.android.app.smartcapture.aiassist.controller.textextraction.TextExtractionViewModel;
import com.samsung.android.app.smartcapture.aiassist.model.selectiontype.SelectedDataType;
import com.samsung.android.scs.p069ai.sdkcommon.image.ImageConst;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/BasicCapsuleCommand;", "", "<init>", "()V", "Builder", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public class BasicCapsuleCommand {

    /* JADX INFO: renamed from: a */
    public SelectedDataType f10989a;

    /* JADX INFO: renamed from: b */
    public TextData f10990b;

    /* JADX INFO: renamed from: c */
    public Context f10991c;

    /* JADX INFO: renamed from: d */
    public TextExtractionViewModel f10992d;

    /* JADX INFO: renamed from: e */
    public Function1 f10993e;

    /* JADX INFO: renamed from: f */
    public CapsuleVisibilityCallback f10994f;

    /* JADX INFO: renamed from: g */
    public Bitmap f10995g;

    /* JADX INFO: renamed from: h */
    public RectF f10996h;

    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/controller/capsule/creator/command/BasicCapsuleCommand$Builder;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        public SelectedDataType f10997a;

        /* JADX INFO: renamed from: b */
        public TextData f10998b;

        /* JADX INFO: renamed from: c */
        public Context f10999c;

        /* JADX INFO: renamed from: d */
        public TextExtractionViewModel f11000d;

        /* JADX INFO: renamed from: e */
        public Function1 f11001e;

        /* JADX INFO: renamed from: f */
        public CapsuleUiViewModel f11002f;

        /* JADX INFO: renamed from: g */
        public Bitmap f11003g;

        /* JADX INFO: renamed from: h */
        public RectF f11004h;

        /* JADX INFO: renamed from: a */
        public final BasicCapsuleCommand m5752a() {
            BasicCapsuleCommand basicCapsuleCommand = new BasicCapsuleCommand();
            SelectedDataType selectedDataType = this.f10997a;
            if (selectedDataType == null) {
                AbstractC6405j.m14283k("selectedDataType");
                throw null;
            }
            basicCapsuleCommand.f10989a = selectedDataType;
            basicCapsuleCommand.f10990b = this.f10998b;
            Context context = this.f10999c;
            if (context == null) {
                AbstractC6405j.m14283k("context");
                throw null;
            }
            basicCapsuleCommand.f10991c = context;
            TextExtractionViewModel textExtractionViewModel = this.f11000d;
            if (textExtractionViewModel == null) {
                AbstractC6405j.m14283k("textExtractionViewModel");
                throw null;
            }
            basicCapsuleCommand.f10992d = textExtractionViewModel;
            Function1 function1 = this.f11001e;
            if (function1 == null) {
                AbstractC6405j.m14283k("appClosingCallback");
                throw null;
            }
            basicCapsuleCommand.f10993e = function1;
            CapsuleUiViewModel capsuleUiViewModel = this.f11002f;
            if (capsuleUiViewModel == null) {
                AbstractC6405j.m14283k("capsuleVisibilityCallback");
                throw null;
            }
            basicCapsuleCommand.f10994f = capsuleUiViewModel;
            Bitmap bitmap = this.f11003g;
            if (bitmap == null) {
                AbstractC6405j.m14283k("screenshot");
                throw null;
            }
            basicCapsuleCommand.f10995g = bitmap;
            RectF rectF = this.f11004h;
            if (rectF != null) {
                basicCapsuleCommand.f10996h = rectF;
                return basicCapsuleCommand;
            }
            AbstractC6405j.m14283k(ImageConst.KEY_BOUNDARY_RECT);
            throw null;
        }
    }

    public BasicCapsuleCommand() {
    }

    /* JADX INFO: renamed from: a */
    public final Function1 m5748a() {
        Function1 function1 = this.f10993e;
        if (function1 != null) {
            return function1;
        }
        AbstractC6405j.m14283k("appClosingCallback");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final RectF m5749b() {
        RectF rectF = this.f10996h;
        if (rectF != null) {
            return rectF;
        }
        AbstractC6405j.m14283k(ImageConst.KEY_BOUNDARY_RECT);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final Context m5750c() {
        Context context = this.f10991c;
        if (context != null) {
            return context;
        }
        AbstractC6405j.m14283k("context");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final TextExtractionViewModel m5751d() {
        TextExtractionViewModel textExtractionViewModel = this.f10992d;
        if (textExtractionViewModel != null) {
            return textExtractionViewModel;
        }
        AbstractC6405j.m14283k("textExtractionViewModel");
        throw null;
    }

    public BasicCapsuleCommand(BasicCapsuleCommand prototype) {
        AbstractC6405j.m14278f(prototype, "prototype");
        SelectedDataType selectedDataType = prototype.f10989a;
        if (selectedDataType == null) {
            AbstractC6405j.m14283k("selectedDataType");
            throw null;
        }
        this.f10989a = selectedDataType;
        this.f10990b = prototype.f10990b;
        this.f10991c = prototype.m5750c();
        this.f10992d = prototype.m5751d();
        this.f10993e = prototype.m5748a();
        CapsuleVisibilityCallback capsuleVisibilityCallback = prototype.f10994f;
        if (capsuleVisibilityCallback == null) {
            AbstractC6405j.m14283k("capsuleVisibilityCallback");
            throw null;
        }
        this.f10994f = capsuleVisibilityCallback;
        Bitmap bitmap = prototype.f10995g;
        if (bitmap == null) {
            AbstractC6405j.m14283k("screenshot");
            throw null;
        }
        this.f10995g = bitmap;
        this.f10996h = prototype.m5749b();
    }
}
