package com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button;

import android.content.Context;
import android.graphics.Bitmap;
import ck.C1706a;
import com.samsung.android.app.smartcapture.aiassist.repository.image.ImageFileRepositoryImpl;
import com.samsung.android.app.smartcapture.aiassist.repository.image.Response;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.image.C2paProvenance;
import com.samsung.android.app.smartcapture.baseutil.image.ImageUtils;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;
import su.InterfaceC9530d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, m14256d2 = {"<anonymous>", "", "Lkotlin/Pair;", "Ljava/io/File;", "Lcom/samsung/android/app/smartcapture/aiassist/repository/image/Response;", "it", ""}, m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
@InterfaceC9530d(m18690c = "com.samsung.android.app.smartcapture.aiassist.controller.capsule.toolbar.command.button.ToolbarAddToMyCollectionButton$shareImages$1", m18691f = "ToolbarAddToMyCollectionButton.kt", m18692l = {}, m18693m = "invokeSuspend", m18694v = 1)
final class ToolbarAddToMyCollectionButton$shareImages$1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ ImageFileRepositoryImpl f11112H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List f11113e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ ToolbarAddToMyCollectionButton f11114f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ boolean f11115s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarAddToMyCollectionButton$shareImages$1(List list, ToolbarAddToMyCollectionButton toolbarAddToMyCollectionButton, boolean z9, ImageFileRepositoryImpl imageFileRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.f11113e = list;
        this.f11114f = toolbarAddToMyCollectionButton;
        this.f11115s = z9;
        this.f11112H = imageFileRepositoryImpl;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ToolbarAddToMyCollectionButton$shareImages$1(this.f11113e, this.f11114f, this.f11115s, this.f11112H, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToolbarAddToMyCollectionButton$shareImages$1) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d0 A[Catch: Exception -> 0x00d5, TryCatch #0 {Exception -> 0x00d5, blocks: (B:30:0x00b7, B:32:0x00bd, B:35:0x00c4, B:37:0x00d0, B:41:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00ef, B:47:0x0108, B:40:0x00d7, B:49:0x0122), top: B:53:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7 A[Catch: Exception -> 0x00d5, TryCatch #0 {Exception -> 0x00d5, blocks: (B:30:0x00b7, B:32:0x00bd, B:35:0x00c4, B:37:0x00d0, B:41:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00ef, B:47:0x0108, B:40:0x00d7, B:49:0x0122), top: B:53:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3 A[Catch: Exception -> 0x00d5, TryCatch #0 {Exception -> 0x00d5, blocks: (B:30:0x00b7, B:32:0x00bd, B:35:0x00c4, B:37:0x00d0, B:41:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00ef, B:47:0x0108, B:40:0x00d7, B:49:0x0122), top: B:53:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ef A[SYNTHETIC] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        File file;
        File[] fileArrListFiles;
        Iterable<File> iterableM15681O;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        List listM15755q0 = AbstractC7332o.m15755q0(this.f11113e, 10);
        Context context = this.f11114f.f11104b;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(listM15755q0, 10));
        int i11 = 0;
        for (Object obj2 : listM15755q0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                AbstractC7333p.m15785o();
                throw null;
            }
            Bitmap bitmap = (Bitmap) obj2;
            String strM6726k = CaptureUtils.m6726k(context);
            String str = (ImageUtils.m6478o(context) || this.f11115s) ? "png" : "jpg";
            String str2 = strM6726k + File.separator + "ai_select_for_memory_" + i11 + "." + str;
            Response responseM6016d = this.f11112H.m6016d(bitmap, str2);
            if (responseM6016d.f12159a) {
                C2paEmbedder.m6448c(context, str2, C2paProvenance.AI_SELECT);
            }
            arrayList.add(new Pair(new File(str2), responseM6016d));
            i11 = i12;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((Response) ((Pair) it.next()).f28132b).f12159a) {
                }
            }
            ToolbarAddToMyCollectionButton.Companion companion = ToolbarAddToMyCollectionButton.f11103g;
            file = new File(CaptureUtils.m6726k(context));
            if (file.exists()) {
                fileArrListFiles = file.listFiles(new C1706a(2));
                if (fileArrListFiles != null) {
                    iterableM15681O = AbstractC7329l.m15681O(fileArrListFiles);
                } else {
                    iterableM15681O = C7339v.f30921a;
                }
                for (File file2 : iterableM15681O) {
                    if (file2.delete()) {
                        Log.m6501a("ToolbarAddToMyCollectionButton", "Deleted old Add to My Collection file: " + file2.getName());
                    } else {
                        Log.m6507g("ToolbarAddToMyCollectionButton", "Failed to delete old Add to My Collection file: " + file2.getName());
                    }
                }
            }
            Log.m6501a("ToolbarAddToMyCollectionButton", "Directory does not exist or is not a directory: " + file.getPath());
            return arrayList;
        }
        ToolbarAddToMyCollectionButton.Companion companion2 = ToolbarAddToMyCollectionButton.f11103g;
        file = new File(CaptureUtils.m6726k(context));
        try {
            if (file.exists() && file.isDirectory()) {
                fileArrListFiles = file.listFiles(new C1706a(2));
                if (fileArrListFiles != null) {
                    iterableM15681O = AbstractC7329l.m15681O(fileArrListFiles);
                } else {
                    iterableM15681O = C7339v.f30921a;
                }
                while (r10.hasNext()) {
                    if (file2.delete()) {
                        Log.m6501a("ToolbarAddToMyCollectionButton", "Deleted old Add to My Collection file: " + file2.getName());
                    } else {
                        Log.m6507g("ToolbarAddToMyCollectionButton", "Failed to delete old Add to My Collection file: " + file2.getName());
                    }
                }
            }
            Log.m6501a("ToolbarAddToMyCollectionButton", "Directory does not exist or is not a directory: " + file.getPath());
            return arrayList;
        } catch (Exception e2) {
            AbstractC6317a.m14175s(e2, "Error cleaning up Add to My Collection files: ", "ToolbarAddToMyCollectionButton");
            return arrayList;
        }
        return arrayList;
    }
}
