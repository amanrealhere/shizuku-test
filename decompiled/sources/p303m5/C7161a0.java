package p303m5;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.preference.SwitchPreference;
import com.samsung.android.sivs.p073ai.sdkcommon.asr.SpeechRecognitionConst;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: m5.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7161a0 {

    /* JADX INFO: renamed from: e */
    public static final Class[] f30447e = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: f */
    public static final HashMap f30448f = new HashMap();

    /* JADX INFO: renamed from: a */
    public final Context f30449a;

    /* JADX INFO: renamed from: c */
    public final C7165c0 f30451c;

    /* JADX INFO: renamed from: b */
    public final Object[] f30450b = new Object[2];

    /* JADX INFO: renamed from: d */
    public final String[] f30452d = {Preference.class.getPackage().getName() + ".", SwitchPreference.class.getPackage().getName() + "."};

    public C7161a0(Context context, C7165c0 c7165c0) {
        this.f30449a = context;
        this.f30451c = c7165c0;
    }

    /* JADX INFO: renamed from: a */
    public final Preference m15499a(String str, String[] strArr, AttributeSet attributeSet) throws ClassNotFoundException {
        Class<?> cls;
        HashMap map = f30448f;
        Constructor<?> constructor = (Constructor) map.get(str);
        if (constructor == null) {
            try {
                try {
                    ClassLoader classLoader = this.f30449a.getClassLoader();
                    if (strArr == null || strArr.length == 0) {
                        cls = Class.forName(str, false, classLoader);
                    } else {
                        cls = null;
                        ClassNotFoundException e2 = null;
                        for (String str2 : strArr) {
                            try {
                                cls = Class.forName(str2 + str, false, classLoader);
                                break;
                            } catch (ClassNotFoundException e11) {
                                e2 = e11;
                            }
                        }
                        if (cls == null) {
                            if (e2 != null) {
                                throw e2;
                            }
                            throw new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                        }
                    }
                    constructor = cls.getConstructor(f30447e);
                    constructor.setAccessible(true);
                    map.put(str, constructor);
                } catch (ClassNotFoundException e12) {
                    throw e12;
                }
            } catch (Exception e13) {
                InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
                inflateException.initCause(e13);
                throw inflateException;
            }
        }
        Object[] objArr = this.f30450b;
        objArr[1] = attributeSet;
        return (Preference) constructor.newInstance(objArr);
    }

    /* JADX INFO: renamed from: b */
    public final Preference m15500b(String str, AttributeSet attributeSet) {
        try {
            return -1 == str.indexOf(46) ? m15499a(str, this.f30452d, attributeSet) : m15499a(str, null, attributeSet);
        } catch (InflateException e2) {
            throw e2;
        } catch (ClassNotFoundException e11) {
            InflateException inflateException = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class (not found)" + str);
            inflateException.initCause(e11);
            throw inflateException;
        } catch (Exception e12) {
            InflateException inflateException2 = new InflateException(attributeSet.getPositionDescription() + ": Error inflating class " + str);
            inflateException2.initCause(e12);
            throw inflateException2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final PreferenceGroup m15501c(XmlResourceParser xmlResourceParser, PreferenceScreen preferenceScreen) {
        int next;
        PreferenceGroup preferenceGroup;
        synchronized (this.f30450b) {
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
            this.f30450b[0] = this.f30449a;
            do {
                try {
                    try {
                        try {
                            next = xmlResourceParser.next();
                            if (next == 2) {
                                break;
                            }
                        } catch (IOException e2) {
                            InflateException inflateException = new InflateException(xmlResourceParser.getPositionDescription() + ": " + e2.getMessage());
                            inflateException.initCause(e2);
                            throw inflateException;
                        }
                    } catch (InflateException e11) {
                        throw e11;
                    }
                } catch (XmlPullParserException e12) {
                    InflateException inflateException2 = new InflateException(e12.getMessage());
                    inflateException2.initCause(e12);
                    throw inflateException2;
                }
            } while (next != 1);
            if (next != 2) {
                throw new InflateException(xmlResourceParser.getPositionDescription() + ": No start tag found!");
            }
            PreferenceGroup preferenceGroup2 = (PreferenceGroup) m15500b(xmlResourceParser.getName(), attributeSetAsAttributeSet);
            preferenceGroup = preferenceScreen;
            if (preferenceScreen == null) {
                preferenceGroup2.m1653n(this.f30451c);
                preferenceGroup = preferenceGroup2;
            }
            m15502d(xmlResourceParser, preferenceGroup, attributeSetAsAttributeSet);
        }
        return preferenceGroup;
    }

    /* JADX INFO: renamed from: d */
    public final void m15502d(XmlPullParser xmlPullParser, Preference preference, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                boolean zEquals = "intent".equals(name);
                Context context = this.f30449a;
                if (zEquals) {
                    try {
                        preference.f2564Z = Intent.parseIntent(context.getResources(), xmlPullParser, attributeSet);
                    } catch (IOException e2) {
                        XmlPullParserException xmlPullParserException = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException.initCause(e2);
                        throw xmlPullParserException;
                    }
                } else if (SpeechRecognitionConst.Key.EXTRA_RESULT.equals(name)) {
                    Resources resources = context.getResources();
                    if (preference.f2571h2 == null) {
                        preference.f2571h2 = new Bundle();
                    }
                    resources.parseBundleExtra(SpeechRecognitionConst.Key.EXTRA_RESULT, attributeSet, preference.f2571h2);
                    try {
                        int depth2 = xmlPullParser.getDepth();
                        while (true) {
                            int next2 = xmlPullParser.next();
                            if (next2 == 1 || (next2 == 3 && xmlPullParser.getDepth() <= depth2)) {
                                break;
                            }
                        }
                    } catch (IOException e11) {
                        XmlPullParserException xmlPullParserException2 = new XmlPullParserException("Error parsing preference");
                        xmlPullParserException2.initCause(e11);
                        throw xmlPullParserException2;
                    }
                } else {
                    Preference preferenceM15500b = m15500b(name, attributeSet);
                    ((PreferenceGroup) preference).m1658G(preferenceM15500b);
                    m15502d(xmlPullParser, preferenceM15500b, attributeSet);
                }
            }
        }
    }
}
