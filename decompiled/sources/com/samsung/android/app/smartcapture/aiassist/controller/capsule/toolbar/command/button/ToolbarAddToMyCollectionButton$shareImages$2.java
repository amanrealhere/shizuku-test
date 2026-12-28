package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import com.samsung.android.app.smartcapture.aiassist.repository.image.Response;
import com.samsung.android.app.smartcapture.baseutil.feature.FeatureUtils;
import com.samsung.android.app.smartcapture.baseutil.file.MediaUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003H\n"}, m14256d2 = {"<anonymous>", "", "savedFiles", "", "Lkotlin/Pair;", "Ljava/io/File;", "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/Response;"}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarAddToMyCollectionButton$shareImages$2", m18691f = "ToolbarAddToMyCollectionButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarAddToMyCollectionButton$shareImages$2 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ Object f11116e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarAddToMyCollectionButton f11117f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Function0 f11118s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarAddToMyCollectionButton$shareImages$2(ToolbarAddToMyCollectionButton toolbarAddToMyCollectionButton, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f11117f = toolbarAddToMyCollectionButton;
        this.f11118s = function0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        ToolbarAddToMyCollectionButton$shareImages$2 toolbarAddToMyCollectionButton$shareImages$2 = new ToolbarAddToMyCollectionButton$shareImages$2(this.f11117f, this.f11118s, continuation);
        toolbarAddToMyCollectionButton$shareImages$2.f11116e = obj;
        return toolbarAddToMyCollectionButton$shareImages$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ToolbarAddToMyCollectionButton$shareImages$2 toolbarAddToMyCollectionButton$shareImages$2 = (ToolbarAddToMyCollectionButton$shareImages$2) create((List) obj, (Continuation) obj2);
        Unit unit = Unit.f28134a;
        toolbarAddToMyCollectionButton$shareImages$2.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Intent intent;
        Function0 function0;
        List list = (List) this.f11116e;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        Unit unit = Unit.f28134a;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!((Response) ((Pair) it.next()).f28132b).f12159a) {
                    Log.m6502b("ToolbarAddToMyCollectionButton", "Failed to save Add to My Collection images");
                    return unit;
                }
            }
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        String str = FeatureUtils.m6379c() ? "com.samsung.android.onetouch" : "com.samsung.android.app.memory";
        Iterator it2 = list.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            ToolbarAddToMyCollectionButton toolbarAddToMyCollectionButton = this.f11117f;
            if (!zHasNext) {
                if (arrayList.size() == 1) {
                    intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", (Parcelable) AbstractC7332o.m15720H(arrayList));
                    intent.addFlags(1);
                    ToolbarAddToMyCollectionButton.m5791i(intent);
                } else {
                    intent = new Intent("android.intent.action.SEND_MULTIPLE");
                    intent.setType("image/*");
                    intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                    intent.addFlags(1);
                    ToolbarAddToMyCollectionButton.m5791i(intent);
                }
                if (toolbarAddToMyCollectionButton.m5792j(intent) && (function0 = this.f11118s) != null) {
                }
                return unit;
            }
            Uri uriM6436f = MediaUtils.m6436f(toolbarAddToMyCollectionButton.f11104b, (File) ((Pair) it2.next()).f28131a, AbstractC7333p.m15779i(str));
            if (uriM6436f == null) {
                Log.m6502b("ToolbarAddToMyCollectionButton", "Failed to create Add to My Collection image URI");
                return unit;
            }
            arrayList.add(uriM6436f);
        }
    }
}
