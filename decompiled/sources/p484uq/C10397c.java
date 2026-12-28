package p484uq;

import android.graphics.Rect;
import android.view.View;
import com.google.gson.JsonElement;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleController;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.CapsuleUiViewModel;
import com.samsung.android.app.smartcapture.aiassist.controller.capsule.MoreCapsuleController;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.Capsule;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleAction;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.CapsuleType;
import com.samsung.android.app.smartcapture.aiassist.model.capsule.EntityCapsule;
import com.samsung.android.app.smartcapture.baseutil.log.Log;
import com.samsung.android.app.smartcapture.solution.solutionadapter.barcode.MlKitBarcodeExtractor;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.sdk.routines.p070v3.template.ConfigTemplateScope;
import com.samsung.android.sdk.routines.p070v3.template.DateTimeRangeScope;
import gs.C5150b;
import gs.C5155g;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import p154fs.AbstractC4857i;
import p154fs.C4851f;
import p154fs.C4858i0;
import p154fs.C4864l0;
import p199hs.C5465j;
import p199hs.C5466k;
import p199hs.EnumC5460e;
import p199hs.InterfaceC5462g;
import p355os.AbstractC7975c0;
import p474u9.AbstractC10177l0;
import p474u9.AbstractC10229q;
import p534wx.InterfaceC11562j;
import p545x9.AbstractC11819n9;
import p546xa.C12000s;
import p578y9.AbstractC12611ra;
import p619zr.C13179e;

/* JADX INFO: renamed from: uq.c */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C10397c implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f41631a;

    public /* synthetic */ C10397c(int i11) {
        this.f41631a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i11 = this.f41631a;
        Unit unit = Unit.f28134a;
        switch (i11) {
            case 0:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b9}, 1));
            case 1:
                int i12 = MlKitBarcodeExtractor.f16973b;
                Log.m6501a("MlKitBarcodeExtractor", "error:: " + ((Throwable) obj).getMessage());
                return unit;
            case 2:
                Byte b11 = (Byte) obj;
                b11.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b11}, 1));
            case 3:
                Byte b12 = (Byte) obj;
                b12.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b12}, 1));
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC6405j.m14275c(entry);
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                AbstractC6405j.m14275c(str);
                String strM22136a = AbstractC12611ra.m22136a(str);
                AbstractC6405j.m14275c(jsonElement);
                return AbstractC10177l0.m19442h(strM22136a, ":", AbstractC12611ra.m22137b(jsonElement));
            case 5:
                JsonElement jsonElement2 = (JsonElement) obj;
                AbstractC6405j.m14275c(jsonElement2);
                return AbstractC12611ra.m22137b(jsonElement2);
            case 6:
                Byte b13 = (Byte) obj;
                b13.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b13}, 1));
            case 7:
                return ConfigTemplateScope.m8670a((DateTimeRangeScope) obj);
            case 8:
                InterfaceC11562j it = (InterfaceC11562j) obj;
                AbstractC6405j.m14278f(it, "it");
                return it.iterator();
            case 9:
                return obj;
            case 10:
                return Boolean.valueOf(obj == null);
            case 11:
                Rect rect = (Rect) obj;
                AbstractC6405j.m14278f(rect, "rect");
                return unit;
            case 12:
                Map.Entry entry2 = (Map.Entry) obj;
                AbstractC6405j.m14278f(entry2, "<destruct>");
                Object key = entry2.getKey();
                AbstractC6405j.m14277e(key, "component1(...)");
                Object value = entry2.getValue();
                AbstractC6405j.m14277e(value, "component2(...)");
                C12000s c12000s = (C12000s) value;
                StringBuilder sbM8500q = AbstractC2834b.m8500q((String) key, "(everRevealed=");
                sbM8500q.append(c12000s.f45685s);
                sbM8500q.append(" alpha=");
                sbM8500q.append(c12000s.f45667a.getAlpha());
                sbM8500q.append(')');
                return sbM8500q.toString();
            case 13:
                StackTraceElement stackTraceElement = (StackTraceElement) obj;
                return stackTraceElement.getMethodName() + ':' + stackTraceElement.getLineNumber();
            case 14:
                View view = (View) obj;
                AbstractC6405j.m14278f(view, "view");
                return String.valueOf(view);
            case 15:
                AbstractC6405j.m14278f((Rect) obj, "it");
                return unit;
            case 16:
                View it2 = (View) obj;
                AbstractC6405j.m14278f(it2, "it");
                return AbstractC11819n9.m21124a(it2);
            case 17:
                C4851f defaultRequest = (C4851f) obj;
                AbstractC6405j.m14278f(defaultRequest, "$this$defaultRequest");
                AbstractC7975c0.m17048b(defaultRequest.f23223b, "https://us-central1-aiplatform.googleapis.com");
                return unit;
            case 18:
                C4858i0 install = (C4858i0) obj;
                AbstractC6405j.m14278f(install, "$this$install");
                C4858i0.m12334a(20000L);
                install.f23240b = 20000L;
                return unit;
            case 19:
                C5150b install2 = (C5150b) obj;
                AbstractC6405j.m14278f(install2, "$this$install");
                AbstractC10229q.m19493a(install2);
                return unit;
            case 20:
                C13179e HttpClient = (C13179e) obj;
                AbstractC6405j.m14278f(HttpClient, "$this$HttpClient");
                HttpClient.m22664a(C5466k.f25193e, new C10397c(21));
                AbstractC4857i.m12333a(HttpClient, new C10397c(22));
                HttpClient.m22664a(C4864l0.f23253d, new C10397c(23));
                HttpClient.m22664a(C5155g.f24133c, new C10397c(24));
                HttpClient.f48417g = true;
                return unit;
            case 21:
                C5465j install3 = (C5465j) obj;
                AbstractC6405j.m14278f(install3, "$this$install");
                install3.f25191c = new InterfaceC5462g() { // from class: com.samsung.android.aidrawing.imagen.vertex.ScribbleControlNetServiceImpl$Companion$create$1$1$1
                    @Override // p199hs.InterfaceC5462g
                    /* JADX INFO: renamed from: m */
                    public final void mo4964m(String message) throws IOException {
                        AbstractC6405j.m14278f(message, "message");
                        ScribbleControlNetServiceImpl.f9376c.m4850a("httpLog : ".concat(message), new Object[0]);
                    }
                };
                EnumC5460e enumC5460e = EnumC5460e.ALL;
                AbstractC6405j.m14278f(enumC5460e, "<set-?>");
                install3.f25192d = enumC5460e;
                return unit;
            case 22:
                C4851f defaultRequest2 = (C4851f) obj;
                AbstractC6405j.m14278f(defaultRequest2, "$this$defaultRequest");
                AbstractC7975c0.m17048b(defaultRequest2.f23223b, "https://us-central1-aiplatform.googleapis.com");
                return unit;
            case 23:
                C4858i0 install4 = (C4858i0) obj;
                AbstractC6405j.m14278f(install4, "$this$install");
                C4858i0.m12334a(20000L);
                install4.f23240b = 20000L;
                return unit;
            case 24:
                C5150b install5 = (C5150b) obj;
                AbstractC6405j.m14278f(install5, "$this$install");
                AbstractC10229q.m19493a(install5);
                return unit;
            case 25:
                Capsule it3 = (Capsule) obj;
                int i13 = CapsuleController.f10768B;
                AbstractC6405j.m14278f(it3, "it");
                return it3.getF12014e();
            case 26:
                CapsuleAction it4 = (CapsuleAction) obj;
                int i14 = CapsuleUiViewModel.f10813V1;
                AbstractC6405j.m14278f(it4, "it");
                return it4.getLoggingDetail();
            case 27:
                Capsule it5 = (Capsule) obj;
                int i15 = CapsuleUiViewModel.f10813V1;
                AbstractC6405j.m14278f(it5, "it");
                return Boolean.valueOf(it5.getF12020f() == CapsuleType.WRITING_ASSIST);
            case 28:
                Capsule it6 = (Capsule) obj;
                int i16 = MoreCapsuleController.f10849e;
                AbstractC6405j.m14278f(it6, "it");
                return Boolean.valueOf(it6 instanceof EntityCapsule);
            default:
                Capsule it7 = (Capsule) obj;
                int i17 = MoreCapsuleController.f10849e;
                AbstractC6405j.m14278f(it7, "it");
                return Boolean.valueOf(it7 instanceof EntityCapsule);
        }
    }
}
