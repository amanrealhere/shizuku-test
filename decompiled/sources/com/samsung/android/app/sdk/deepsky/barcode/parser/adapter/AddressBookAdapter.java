package com.samsung.android.app.sdk.deepsky.barcode.parser.adapter;

import android.content.Context;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.app.sdk.deepsky.barcode.action.common.ActionUtil;
import com.samsung.android.app.sdk.deepsky.barcode.action.contact.AddToContactAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.contact.ContactCallAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.contact.ContactEmailAction;
import com.samsung.android.app.sdk.deepsky.barcode.action.contact.ContactMessageAction;
import com.samsung.android.app.sdk.deepsky.barcode.parser.common.ParserUtil;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import com.samsung.android.settings.external.DynamicActionBar.DynamicActionBarProvider;
import ee.C4234d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\b\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001#B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u0012*\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\u0012*\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J#\u0010\u0016\u001a\u00020\u0012*\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J#\u0010\u0017\u001a\u00020\u0012*\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/AddressBookAdapter;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "Landroid/content/Context;", "context", "Lee/d;", "addressBookParsedResult", "<init>", "(Landroid/content/Context;Lee/d;)V", "", "phoneNumber", "getContactBodyText", "(Ljava/lang/String;)Ljava/lang/String;", "", "hasPhoneNumber", "()Z", "Ljava/util/ArrayList;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Lkotlin/collections/ArrayList;", "", "addAddToContactActionIfPossible", "(Ljava/util/ArrayList;)V", "addContactCallActionIfPossible", "addContactMessageActionIfPossible", "addContactEmailActionIfPossible", DynamicActionBarProvider.METHOD_GET_DATA, "()Ljava/lang/String;", "getBody", "getBodyTts", "", "getActions", "()Ljava/util/List;", "getSnackBarTitle", "Lee/d;", StateHandler.KEY_APP_STATE, "Landroid/content/Context;", "Companion", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class AddressBookAdapter implements BarcodeParsedResult {
    private final C4234d addressBookParsedResult;
    private final Context appContext;

    public AddressBookAdapter(Context context, C4234d addressBookParsedResult) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(addressBookParsedResult, "addressBookParsedResult");
        this.addressBookParsedResult = addressBookParsedResult;
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        this.appContext = applicationContext;
    }

    private final void addAddToContactActionIfPossible(ArrayList<Action> arrayList) {
        AddToContactAction addToContactAction = new AddToContactAction(this.appContext, this.addressBookParsedResult);
        if (!ActionUtil.INSTANCE.isLauncherActivityAvailable(this.appContext, addToContactAction.getIntent())) {
            addToContactAction = null;
        }
        if (addToContactAction != null) {
            arrayList.add(addToContactAction);
        }
    }

    private final void addContactCallActionIfPossible(ArrayList<Action> arrayList) {
        ContactCallAction contactCallAction = new ContactCallAction(this.appContext, this.addressBookParsedResult, null, 4, null);
        if (!ActionUtil.INSTANCE.isLauncherActivityAvailable(this.appContext, contactCallAction.getIntent())) {
            contactCallAction = null;
        }
        if (contactCallAction != null) {
            arrayList.add(contactCallAction);
        }
    }

    private final void addContactEmailActionIfPossible(ArrayList<Action> arrayList) {
        String str;
        String[] strArr = this.addressBookParsedResult.f21391i;
        if (strArr != null) {
            if (strArr.length == 0 || (str = strArr[0]) == null || str.length() <= 0) {
                strArr = null;
            }
            if (strArr != null) {
                ContactEmailAction contactEmailAction = new ContactEmailAction(this.appContext, this.addressBookParsedResult, null, 4, null);
                ContactEmailAction contactEmailAction2 = ActionUtil.INSTANCE.isLauncherActivityAvailable(this.appContext, contactEmailAction.getIntent()) ? contactEmailAction : null;
                if (contactEmailAction2 != null) {
                    arrayList.add(contactEmailAction2);
                }
            }
        }
    }

    private final void addContactMessageActionIfPossible(ArrayList<Action> arrayList) {
        ContactMessageAction contactMessageAction = new ContactMessageAction(this.appContext, this.addressBookParsedResult, null, 4, null);
        if (!ActionUtil.INSTANCE.isLauncherActivityAvailable(this.appContext, contactMessageAction.getIntent())) {
            contactMessageAction = null;
        }
        if (contactMessageAction != null) {
            arrayList.add(contactMessageAction);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0026  */
    /* JADX WARN: Code duplicated, block: B:36:0x0047  */
    private final String getContactBodyText(String phoneNumber) {
        String str;
        String str2;
        String str3;
        String str4;
        String[] strArr = this.addressBookParsedResult.f21384b;
        String[] strArr2 = null;
        if (strArr == null) {
            str = "";
        } else {
            if ((strArr.length == 0) || (str4 = strArr[0]) == null || str4.length() <= 0) {
                strArr = null;
            }
            if (strArr == null || (str = strArr[0]) == null) {
                str = "";
            }
        }
        String[] strArr3 = this.addressBookParsedResult.f21391i;
        if (strArr3 == null) {
            str2 = "";
        } else {
            if (!(strArr3.length == 0) && (str3 = strArr3[0]) != null && str3.length() > 0) {
                strArr2 = strArr3;
            }
            if (strArr2 == null || (str2 = strArr2[0]) == null) {
                str2 = "";
            }
        }
        if (str.length() > 0) {
            if (phoneNumber.length() > 0) {
                return String.format("%1$s (%2$s)", Arrays.copyOf(new Object[]{str, phoneNumber}, 2));
            }
            return str2.length() > 0 ? String.format("%1$s (%2$s)", Arrays.copyOf(new Object[]{str, str2}, 2)) : String.format("%s", Arrays.copyOf(new Object[]{str}, 1));
        }
        if (phoneNumber.length() > 0 && str2.length() > 0) {
            return String.format("%1$s (%2$s)", Arrays.copyOf(new Object[]{phoneNumber, str2}, 2));
        }
        if (phoneNumber.length() > 0) {
            return String.format("%s", Arrays.copyOf(new Object[]{phoneNumber}, 1));
        }
        return str2.length() > 0 ? String.format("%s", Arrays.copyOf(new Object[]{str2}, 1)) : "";
    }

    private final boolean hasPhoneNumber() {
        String str;
        String[] strArr = this.addressBookParsedResult.f21389g;
        if (strArr != null) {
            if (!(strArr.length == 0) && (str = strArr[0]) != null && str.length() > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public List<Action> getActions() {
        ArrayList<Action> arrayList = new ArrayList<>();
        addAddToContactActionIfPossible(arrayList);
        if (hasPhoneNumber()) {
            addContactCallActionIfPossible(arrayList);
            addContactMessageActionIfPossible(arrayList);
        }
        addContactEmailActionIfPossible(arrayList);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0022  */
    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBody() {
        String str;
        String str2;
        String[] strArr = this.addressBookParsedResult.f21389g;
        if (strArr == null) {
            str = "";
        } else {
            if ((strArr.length == 0) || (str2 = strArr[0]) == null || str2.length() <= 0) {
                strArr = null;
            }
            if (strArr == null || (str = strArr[0]) == null) {
                str = "";
            }
        }
        return getContactBodyText(str);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0022  */
    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getBodyTts() {
        String str;
        String str2;
        String[] strArr = this.addressBookParsedResult.f21389g;
        if (strArr == null) {
            str = "";
        } else {
            if ((strArr.length == 0) || (str2 = strArr[0]) == null || str2.length() <= 0) {
                strArr = null;
            }
            if (strArr == null || (str = strArr[0]) == null) {
                str = "";
            }
        }
        return getContactBodyText(ParserUtil.INSTANCE.getTtsOneDigitNumber(str));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getSnackBarTitle() {
        Locale locale = Locale.getDefault();
        String string = this.appContext.getString(R$string.barcode_snackbar_format);
        AbstractC6405j.m14277e(string, "getString(...)");
        return String.format(locale, string, Arrays.copyOf(new Object[]{this.appContext.getString(R$string.barcode_snackbar_title_contact), getBody()}, 2));
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult
    public String getTitle() {
        String string = this.appContext.getString(R$string.barcode_dialog_title_contact);
        AbstractC6405j.m14277e(string, "getString(...)");
        return string;
    }
}
