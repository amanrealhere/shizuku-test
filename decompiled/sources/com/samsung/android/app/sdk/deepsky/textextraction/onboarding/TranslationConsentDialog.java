package com.samsung.android.app.sdk.deepsky.textextraction.onboarding;

import android.R;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.TextView;
import com.samsung.android.app.sdk.deepsky.textextraction.R$string;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.ocr.AbstractC2834b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import mu.AbstractC7337t;
import p005a4.C0099k;
import p021ay.C0904m;
import p228j.C5936f;
import p228j.DialogInterfaceC5952n;
import p545x9.AbstractC11698d8;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\t\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u000bJ \u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/TranslationConsentDialog;", "", "context", "Landroid/content/Context;", "title", "", "clientId", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "show", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDocumentText", "", "resId", "", "documentKeys", "", "startMarker", "key", "endMarker", "DocumentLinkSpan", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class TranslationConsentDialog {
    private final String clientId;
    private final Context context;
    private final String title;
    private static final Set<String> BOLD_DOCUMENT_KEYS = AbstractC7329l.m15683Q(new String[]{"TERMS", "PRIVACY"});

    @Metadata(m14255d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/onboarding/TranslationConsentDialog$DocumentLinkSpan;", "Landroid/text/style/ClickableSpan;", "url", "", "<init>", "(Ljava/lang/String;)V", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
    public static final class DocumentLinkSpan extends ClickableSpan {
        private final String url;

        public DocumentLinkSpan(String url) {
            AbstractC6405j.m14278f(url, "url");
            this.url = url;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            AbstractC6405j.m14278f(widget, "widget");
            try {
                Context context = widget.getContext();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.url));
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                context.startActivity(intent);
            } catch (ActivityNotFoundException e2) {
                LibLogger.m5342e("TranslationConsentDialog", "no activity to open the consent document: " + e2);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            AbstractC6405j.m14278f(ds2, "ds");
        }
    }

    public TranslationConsentDialog(Context context, String title, String clientId) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(title, "title");
        AbstractC6405j.m14278f(clientId, "clientId");
        this.context = context;
        this.title = title;
        this.clientId = clientId;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CharSequence createDocumentText(int resId, List<String> documentKeys) {
        ArrayList arrayList = new ArrayList();
        for (String str : documentKeys) {
            AbstractC7337t.m15788r(arrayList, AbstractC7333p.m15780j(startMarker(str), endMarker(str)));
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.context.getString(resId, Arrays.copyOf(strArr, strArr.length)));
        Map<String, String> mapByKey = ConsentDocumentUrls.INSTANCE.byKey(this.clientId);
        for (String str2 : documentKeys) {
            int iM21646A = AbstractC12165o.m21646A(spannableStringBuilder, startMarker(str2), 0, false, 6);
            spannableStringBuilder.delete(iM21646A, startMarker(str2).length() + iM21646A);
            int iM21646A2 = AbstractC12165o.m21646A(spannableStringBuilder, endMarker(str2), 0, false, 6);
            spannableStringBuilder.delete(iM21646A2, endMarker(str2).length() + iM21646A2);
            spannableStringBuilder.setSpan(new UnderlineSpan(), iM21646A, iM21646A2, 33);
            if (BOLD_DOCUMENT_KEYS.contains(str2)) {
                spannableStringBuilder.setSpan(new StyleSpan(1), iM21646A, iM21646A2, 33);
            }
            String str3 = mapByKey.get(str2);
            if (str3 != null) {
                if (str3.length() <= 0) {
                    str3 = null;
                }
                if (str3 != null) {
                    spannableStringBuilder.setSpan(new DocumentLinkSpan(str3), iM21646A, iM21646A2, 33);
                }
            }
        }
        return spannableStringBuilder;
    }

    private final String endMarker(String key) {
        return AbstractC2834b.m8493j("\u0001E:", key, "\u0002");
    }

    private final String startMarker(String key) {
        return AbstractC2834b.m8493j("\u0001S:", key, "\u0002");
    }

    public final Object show(Continuation<? super Boolean> continuation) {
        final C0904m c0904m = new C0904m(1, AbstractC11698d8.m20977b(continuation));
        c0904m.m2459p();
        C0099k c0099k = new C0099k(this.context);
        String str = this.title;
        C5936f c5936f = (C5936f) c0099k.f268c;
        c5936f.f26597d = str;
        c5936f.f26599f = TextUtils.concat(createDocumentText(R$string.translation_onboarding_consent_body, AbstractC7333p.m15780j("TERMS", "PRIVACY")), "\n\n", createDocumentText(R$string.translation_onboarding_consent_guardian, AbstractC7333p.m15779i("CHILDREN")));
        int i11 = R$string.lang_select_cancel;
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationConsentDialog$show$2$dialog$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i12) {
                c0904m.resumeWith(Boolean.FALSE);
            }
        };
        c5936f.f26602i = c5936f.f26594a.getText(i11);
        c5936f.f26603j = onClickListener;
        c0099k.m329z(R$string.translation_onboarding_consent_agree, new DialogInterface.OnClickListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationConsentDialog$show$2$dialog$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i12) {
                c0904m.resumeWith(Boolean.TRUE);
            }
        });
        c5936f.f26604k = new DialogInterface.OnCancelListener() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationConsentDialog$show$2$dialog$3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                c0904m.resumeWith(Boolean.FALSE);
            }
        };
        final DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k.m322s();
        c0904m.m2461s(new Function1() { // from class: com.samsung.android.app.sdk.deepsky.textextraction.onboarding.TranslationConsentDialog$show$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f28134a;
            }

            public final void invoke(Throwable th2) {
                dialogInterfaceC5952nM322s.dismiss();
            }
        });
        dialogInterfaceC5952nM322s.show();
        TextView textView = (TextView) dialogInterfaceC5952nM322s.findViewById(R.id.message);
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        Object objM2458o = c0904m.m2458o();
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        return objM2458o;
    }
}
