package com.samsung.android.app.sdk.deepsky.barcode.action.contact;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.provider.ContactsContract;
import com.samsung.android.app.sdk.deepsky.barcode.R$string;
import com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import ee.C4234d;
import ee.C4236e;
import ee.C4238f;
import ee.C4245l;
import ee.C4250q;
import ee.EnumC4244k;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ'\u0010\u0014\u001a\u00020\f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ'\u0010\u0015\u001a\u00020\f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u0019\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u0019\u0010\u001c\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ'\u0010\u001d\u001a\u00020\f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u001d\u0010\u000eJ'\u0010\u001e\u001a\u00020\f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u001e\u0010\u000eJ'\u0010\u001f\u001a\u00020\f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b\u001f\u0010\u000eJ'\u0010 \u001a\u00020\f2\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\nH\u0002¢\u0006\u0004\b \u0010\u000eJ\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0018H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*¨\u0006+"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/action/contact/AddToContactAction;", "Lcom/samsung/android/app/sdk/deepsky/barcode/action/abstraction/Action;", "Landroid/content/Context;", "context", "Lee/d;", "addressBookParsedResult", "<init>", "(Landroid/content/Context;Lee/d;)V", "Ljava/util/ArrayList;", "Landroid/content/ContentValues;", "Lkotlin/collections/ArrayList;", StateHandler.VALUES, "", "updateContactNickName", "(Ljava/util/ArrayList;)V", "Landroid/content/Intent;", "intent", "updateContactName", "(Landroid/content/Intent;Ljava/util/ArrayList;)V", "updateContactNumber", "updateContactOrigination", "updateContactEmail", "", "type", "", "getEmailType", "(Ljava/lang/String;)I", "updateContactAddress", "getAddressType", "updateContactUrl", "updateContactNote", "updateContactBirthday", "updateContactEvent", "Lee/k;", "getEventType", "(Lee/k;)I", "getTitleId", "()I", "getActionId", "()Ljava/lang/String;", "getIntent", "()Landroid/content/Intent;", "Lee/d;", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class AddToContactAction extends Action {
    private final C4234d addressBookParsedResult;

    @Metadata(m14257k = 3, m14258mv = {2, 1, 0}, m14260xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EnumC4244k.values().length];
            try {
                iArr[EnumC4244k.ANNIVERSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4244k.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddToContactAction(Context context, C4234d addressBookParsedResult) {
        super(context);
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(addressBookParsedResult, "addressBookParsedResult");
        this.addressBookParsedResult = addressBookParsedResult;
    }

    private final int getAddressType(String type) {
        if (type == null) {
            return 3;
        }
        if (type.equals("HOME")) {
            return 1;
        }
        return type.equals("WORk") ? 2 : 0;
    }

    private final int getEmailType(String type) {
        if (type == null) {
            return 3;
        }
        if (type.equals("WORK") || AbstractC12165o.m21672s(type, "WORK", false)) {
            return 2;
        }
        if (type.equals("HOME") || AbstractC12165o.m21672s(type, "HOME", false)) {
            return 1;
        }
        return (type.equals("MOBILE") || AbstractC12165o.m21672s(type, "MOBILE", false)) ? 4 : 0;
    }

    private final int getEventType(EnumC4244k type) {
        int i11 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i11 != 1) {
            return i11 != 2 ? 2 : 0;
        }
        return 1;
    }

    private final void updateContactAddress(Intent intent, ArrayList<ContentValues> values) {
        Unit unit;
        C4236e[] c4236eArr = this.addressBookParsedResult.f21403u;
        if (c4236eArr != null) {
            for (C4236e c4236e : c4236eArr) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/postal-address_v2");
                contentValues.put("data4", c4236e.f21414d);
                contentValues.put("data5", c4236e.f21412b);
                contentValues.put("data8", c4236e.f21416f);
                contentValues.put("data7", c4236e.f21415e);
                contentValues.put("data9", c4236e.f21417g);
                contentValues.put("data10", c4236e.f21418h);
                contentValues.put("data6", c4236e.f21413c);
                int addressType = getAddressType(c4236e.f21411a);
                contentValues.put("data2", Integer.valueOf(addressType));
                if (addressType == 0) {
                    contentValues.put("data3", c4236e.f21411a);
                }
                values.add(contentValues);
            }
            String[] strArr = this.addressBookParsedResult.f21395m;
            if (strArr != null) {
                int length = strArr.length;
                int i11 = 0;
                int i12 = 0;
                while (i11 < length) {
                    String str = strArr[i11];
                    int i13 = i12 + 1;
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("mimetype", "vnd.android.cursor.item/postal-address_v2");
                    contentValues2.put("data1", str);
                    String[] strArr2 = this.addressBookParsedResult.f21396n;
                    contentValues2.put("data2", Integer.valueOf(getAddressType(strArr2 != null ? strArr2[i12] : null)));
                    values.add(contentValues2);
                    i11++;
                    i12 = i13;
                }
                unit = Unit.f28134a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        String[] strArr3 = this.addressBookParsedResult.f21395m;
        if (strArr3 != null) {
            if (strArr3.length == 0) {
                strArr3 = null;
            }
            if (strArr3 != null) {
                intent.putExtra("postal", strArr3[0]);
            }
        }
        String[] strArr4 = this.addressBookParsedResult.f21396n;
        if (strArr4 != null) {
            String[] strArr5 = strArr4.length == 0 ? null : strArr4;
            if (strArr5 != null) {
                intent.putExtra("postal_type", getAddressType(strArr5[0]));
            }
        }
    }

    private final void updateContactBirthday(ArrayList<ContentValues> values) {
        C4238f c4238f = this.addressBookParsedResult.f21399q;
        if (c4238f != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("mimetype", "vnd.android.cursor.item/contact_event");
            contentValues.put("data1", c4238f.f21425d);
            contentValues.put("data2", (Integer) 3);
            contentValues.put("data15", (String) c4238f.f19914b);
            contentValues.put("data14", (String) c4238f.f19915c);
            values.add(contentValues);
        }
    }

    private final void updateContactEmail(ArrayList<ContentValues> values) {
        String[] strArr = this.addressBookParsedResult.f21391i;
        if (strArr != null) {
            int length = strArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                String str = strArr[i11];
                int i13 = i12 + 1;
                ContentValues contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/email_v2");
                contentValues.put("data1", str);
                String[] strArr2 = this.addressBookParsedResult.f21392j;
                if (strArr2 != null) {
                    int emailType = getEmailType(strArr2[i12]);
                    contentValues.put("data2", Integer.valueOf(emailType));
                    if (emailType == 0) {
                        contentValues.put("data3", strArr2[i12]);
                    }
                }
                values.add(contentValues);
                i11++;
                i12 = i13;
            }
        }
    }

    private final void updateContactEvent(ArrayList<ContentValues> values) {
        C4245l[] c4245lArr = this.addressBookParsedResult.f21404v;
        if (c4245lArr != null) {
            ArrayList arrayListM15704u = AbstractC7329l.m15704u(c4245lArr);
            ArrayList<C4245l> arrayList = new ArrayList();
            for (Object obj : arrayListM15704u) {
                if (((C4245l) obj).f21447f == EnumC4244k.ANNIVERSARY) {
                    arrayList.add(obj);
                }
            }
            for (C4245l c4245l : arrayList) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/contact_event");
                contentValues.put("data1", c4245l.f21445d);
                contentValues.put("data15", (String) c4245l.f19914b);
                contentValues.put("data14", (String) c4245l.f19915c);
                EnumC4244k type = c4245l.f21447f;
                AbstractC6405j.m14277e(type, "type");
                contentValues.put("data2", Integer.valueOf(getEventType(type)));
                String str = c4245l.f21446e;
                if (str != null) {
                    if (str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        contentValues.put("data3", str);
                    }
                }
                values.add(contentValues);
            }
        }
    }

    private final void updateContactName(Intent intent, ArrayList<ContentValues> values) {
        C4250q[] c4250qArr = this.addressBookParsedResult.f21385c;
        if (c4250qArr != null) {
            for (C4250q c4250q : c4250qArr) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/name");
                contentValues.put("data3", c4250q.f21469a);
                contentValues.put("data2", c4250q.f21470b);
                contentValues.put("data5", c4250q.f21471c);
                contentValues.put("data4", c4250q.f21472d);
                contentValues.put("data6", c4250q.f21473e);
                contentValues.put("data9", c4250q.f21474f);
                contentValues.put("data7", c4250q.f21475g);
                contentValues.put("data8", c4250q.f21476h);
                values.add(contentValues);
            }
        }
        C4234d c4234d = this.addressBookParsedResult;
        String[] strArr = c4234d.f21384b;
        if (strArr != null) {
            if (strArr.length == 0) {
                strArr = null;
            }
            if (strArr != null) {
                intent.putExtra("name", strArr[0]);
                return;
            }
        }
        String[] strArr2 = c4234d.f21386d;
        if (strArr2 != null) {
            String[] strArr3 = strArr2.length == 0 ? null : strArr2;
            if (strArr3 != null) {
                intent.putExtra("name", strArr3[0]);
            }
        }
    }

    private final void updateContactNickName(ArrayList<ContentValues> values) {
        String[] strArr = this.addressBookParsedResult.f21387e;
        if (strArr != null) {
            for (String str : strArr) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/nickname");
                contentValues.put("data1", str);
                values.add(contentValues);
            }
        }
    }

    private final void updateContactNote(ArrayList<ContentValues> values) {
        String str = this.addressBookParsedResult.f21394l;
        if (str != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("mimetype", "vnd.android.cursor.item/note");
            contentValues.put("data1", str);
            values.add(contentValues);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a4  */
    private final void updateContactNumber(ArrayList<ContentValues> values) {
        Integer numValueOf;
        String[] strArr = this.addressBookParsedResult.f21389g;
        if (strArr != null) {
            int length = strArr.length;
            int i11 = 0;
            int i12 = 0;
            while (i11 < length) {
                String str = strArr[i11];
                int i13 = i12 + 1;
                ContentValues contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                contentValues.put("data1", str);
                String[] strArr2 = this.addressBookParsedResult.f21390h;
                if (strArr2 != null) {
                    String str2 = strArr2[i12];
                    if (str2 != null) {
                        int i14 = 1;
                        if (AbstractC12165o.m21672s(str2, "X-", true)) {
                            i14 = 0;
                        } else if (AbstractC12165o.m21672s(str2, "CELL", true) || AbstractC12165o.m21672s(str2, "MOBILE", true)) {
                            i14 = 2;
                        } else if (AbstractC12165o.m21672s(str2, "WORK", true) && AbstractC12165o.m21672s(str2, "VOICE", true)) {
                            i14 = 17;
                        } else if (!AbstractC12165o.m21672s(str2, "HOME", true) || !AbstractC12165o.m21672s(str2, "VOICE", true)) {
                            if (AbstractC12165o.m21672s(str2, "WORK", true)) {
                                i14 = 3;
                            } else if (AbstractC12165o.m21672s(str2, "FAX", true)) {
                                i14 = AbstractC12165o.m21672s(str2, "HOME", true) ? 5 : 4;
                            } else if (AbstractC12165o.m21672s(str2, "PAGER", true)) {
                                i14 = 6;
                            } else if (AbstractC12165o.m21672s(str2, "MAIN", true)) {
                                i14 = 12;
                            } else if (AbstractC12165o.m21672s(str2, "OTHER", true)) {
                                i14 = 7;
                            } else {
                                i14 = 2;
                            }
                        }
                        numValueOf = Integer.valueOf(i14);
                    } else {
                        numValueOf = null;
                    }
                    contentValues.put("data2", numValueOf);
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        contentValues.put("data3", numValueOf);
                    }
                }
                values.add(contentValues);
                i11++;
                i12 = i13;
            }
        }
    }

    private final void updateContactOrigination(ArrayList<ContentValues> values) {
        String str = this.addressBookParsedResult.f21397o;
        if (str != null) {
            String str2 = (String) AbstractC7332o.m15723K(0, AbstractC12165o.m21661P(str, new String[]{"\n"}, 6));
            String str3 = (String) AbstractC7332o.m15723K(1, AbstractC12165o.m21661P(str, new String[]{"\n"}, 6));
            ContentValues contentValues = new ContentValues();
            contentValues.put("mimetype", "vnd.android.cursor.item/organization");
            contentValues.put("data4", this.addressBookParsedResult.f21400r);
            if (str2 != null) {
                contentValues.put("data1", str2);
            }
            if (str3 != null) {
                contentValues.put("data5", str3);
            }
            values.add(contentValues);
        }
    }

    private final void updateContactUrl(ArrayList<ContentValues> values) {
        String[] strArr = this.addressBookParsedResult.f21401s;
        if (strArr != null) {
            for (String str : strArr) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("mimetype", "vnd.android.cursor.item/website");
                contentValues.put("data1", str);
                values.add(contentValues);
            }
        }
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public String getActionId() {
        return "AddToContacts";
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public Intent getIntent() {
        Intent intent = new Intent("android.intent.action.INSERT");
        intent.setData(ContactsContract.Contacts.CONTENT_URI);
        ArrayList<ContentValues> arrayList = new ArrayList<>();
        updateContactName(intent, arrayList);
        updateContactNumber(arrayList);
        updateContactOrigination(arrayList);
        updateContactEmail(arrayList);
        updateContactAddress(intent, arrayList);
        updateContactUrl(arrayList);
        updateContactNote(arrayList);
        updateContactNickName(arrayList);
        updateContactBirthday(arrayList);
        updateContactEvent(arrayList);
        if ((!arrayList.isEmpty() ? arrayList : null) != null) {
            intent.putExtra("data", arrayList);
        }
        intent.addFlags(335544320);
        return intent;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.action.abstraction.Action
    public int getTitleId() {
        return R$string.barcode_dialog_action_add_to_contact;
    }
}
