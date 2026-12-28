package p449t;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import com.samsung.android.settings.external.ExternalSettingsProvider;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p179h.AbstractC5200a;
import p464u.ActionProviderVisibilityListenerC9950n;
import p464u.MenuC9947k;
import p491v.AbstractC10518e1;
import p522w9.AbstractC11411yc;

/* JADX INFO: renamed from: t.i */
/* JADX INFO: loaded from: classes.dex */
public final class C9611i extends MenuInflater {

    /* JADX INFO: renamed from: e */
    public static final Class[] f39723e;

    /* JADX INFO: renamed from: f */
    public static final Class[] f39724f;

    /* JADX INFO: renamed from: a */
    public final Object[] f39725a;

    /* JADX INFO: renamed from: b */
    public final Object[] f39726b;

    /* JADX INFO: renamed from: c */
    public final Context f39727c;

    /* JADX INFO: renamed from: d */
    public Object f39728d;

    static {
        Class[] clsArr = {Context.class};
        f39723e = clsArr;
        f39724f = clsArr;
    }

    public C9611i(Context context) {
        super(context);
        this.f39727c = context;
        Object[] objArr = {context};
        this.f39725a = objArr;
        this.f39726b = objArr;
    }

    /* JADX INFO: renamed from: a */
    public static Object m18729a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m18729a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX INFO: renamed from: b */
    public final void m18730b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i11;
        ColorStateList colorStateList;
        int resourceId;
        C9610h c9610h = new C9610h(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i11 = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals(ExternalSettingsProvider.EXTRA_MENU)) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlPullParser.next();
                break;
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z9 = false;
        boolean z11 = false;
        String str = null;
        while (!z9) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = c9610h.f39697a;
            if (eventType == i11) {
                if (!z11) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.f39727c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24272p);
                        c9610h.f39698b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        c9610h.f39699c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        c9610h.f39700d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        c9610h.f39701e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        c9610h.f39702f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        c9610h.f39703g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC5200a.f24273q);
                        c9610h.f39705i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        c9610h.f39706j = (typedArrayObtainStyledAttributes2.getInt(5, c9610h.f39699c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, c9610h.f39700d) & 65535);
                        c9610h.f39707k = typedArrayObtainStyledAttributes2.getText(7);
                        c9610h.f39708l = typedArrayObtainStyledAttributes2.getText(8);
                        c9610h.f39709m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        c9610h.f39710n = string == null ? (char) 0 : string.charAt(0);
                        c9610h.f39711o = typedArrayObtainStyledAttributes2.getInt(16, SpenSettingSelectionInfo.FIND_TYPE_WEB);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        c9610h.f39712p = string2 == null ? (char) 0 : string2.charAt(0);
                        c9610h.f39713q = typedArrayObtainStyledAttributes2.getInt(20, SpenSettingSelectionInfo.FIND_TYPE_WEB);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            c9610h.f39714r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            c9610h.f39714r = c9610h.f39701e;
                        }
                        c9610h.f39715s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        c9610h.f39716t = typedArrayObtainStyledAttributes2.getBoolean(4, c9610h.f39702f);
                        c9610h.f39717u = typedArrayObtainStyledAttributes2.getBoolean(1, c9610h.f39703g);
                        c9610h.f39718v = typedArrayObtainStyledAttributes2.getInt(23, -1);
                        c9610h.f39721y = typedArrayObtainStyledAttributes2.getString(12);
                        c9610h.f39719w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        c9610h.f39720x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z12 = string3 != null;
                        if (z12 && c9610h.f39719w == 0 && c9610h.f39720x == null) {
                            c9610h.f39722z = (ActionProviderVisibilityListenerC9950n) c9610h.m18727a(string3, f39724f, this.f39726b);
                        } else {
                            if (z12) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            c9610h.f39722z = null;
                        }
                        c9610h.f39691A = typedArrayObtainStyledAttributes2.getText(17);
                        c9610h.f39692B = typedArrayObtainStyledAttributes2.getText(24);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            c9610h.f39694D = AbstractC10518e1.m19806b(typedArrayObtainStyledAttributes2.getInt(19, -1), c9610h.f39694D);
                        } else {
                            c9610h.f39694D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC11411yc.m20680a(context, resourceId)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            c9610h.f39693C = colorStateList;
                        } else {
                            c9610h.f39693C = null;
                        }
                        typedArrayObtainStyledAttributes2.getInt(21, 0);
                        c9610h.f39695E = typedArrayObtainStyledAttributes2.getText(22);
                        typedArrayObtainStyledAttributes2.recycle();
                        c9610h.f39704h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals(ExternalSettingsProvider.EXTRA_MENU)) {
                        c9610h.f39704h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(c9610h.f39698b, c9610h.f39705i, c9610h.f39706j, c9610h.f39707k);
                        c9610h.m18728b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        m18730b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z11 = true;
                    }
                }
                z9 = z9;
            } else if (eventType != 3) {
                z9 = z9;
            } else {
                String name3 = xmlPullParser.getName();
                if (z11 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z11 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        c9610h.f39698b = 0;
                        c9610h.f39699c = 0;
                        c9610h.f39700d = 0;
                        c9610h.f39701e = 0;
                        c9610h.f39702f = true;
                        c9610h.f39703g = true;
                    } else if (name3.equals("item")) {
                        if (!c9610h.f39704h) {
                            ActionProviderVisibilityListenerC9950n actionProviderVisibilityListenerC9950n = c9610h.f39722z;
                            if (actionProviderVisibilityListenerC9950n == null || !actionProviderVisibilityListenerC9950n.f40790b.hasSubMenu()) {
                                c9610h.f39704h = true;
                                c9610h.m18728b(menu2.add(c9610h.f39698b, c9610h.f39705i, c9610h.f39706j, c9610h.f39707k));
                            } else {
                                c9610h.f39704h = true;
                                c9610h.m18728b(menu2.addSubMenu(c9610h.f39698b, c9610h.f39705i, c9610h.f39706j, c9610h.f39707k).getItem());
                            }
                        }
                    } else if (name3.equals(ExternalSettingsProvider.EXTRA_MENU)) {
                        z9 = true;
                    }
                    z9 = z9;
                }
            }
            eventType = xmlPullParser.next();
            i11 = 2;
            z9 = z9;
            z11 = z11;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i11, Menu menu) {
        if (!(menu instanceof MenuC9947k)) {
            super.inflate(i11, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z9 = false;
        try {
            try {
                layout = this.f39727c.getResources().getLayout(i11);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof MenuC9947k) {
                    MenuC9947k menuC9947k = (MenuC9947k) menu;
                    if (!menuC9947k.f40747p) {
                        menuC9947k.m19238w();
                        z9 = true;
                    }
                }
                m18730b(layout, attributeSetAsAttributeSet, menu);
                if (z9) {
                    ((MenuC9947k) menu).m19237v();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e11) {
                throw new InflateException("Error inflating menu XML", e11);
            }
        } catch (Throwable th2) {
            if (z9) {
                ((MenuC9947k) menu).m19237v();
            }
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
