package p395qg;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.samsung.android.app.settings.developermenu.DeveloperMenuDataExtractor;
import com.samsung.android.app.smartcapture.baseutil.developermenu.ConfigurationRepository;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.solution.util.BitmapUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.zip.ZipOutputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import mu.AbstractC7329l;
import mu.C7339v;
import p133f.C4444a;
import p474u9.AbstractC10177l0;
import p522w9.AbstractC11267qe;
import p563xu.AbstractC12102j;
import p578y9.AbstractC12399fd;
import p578y9.AbstractC12417gd;

/* JADX INFO: renamed from: qg.j */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8581j implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36218a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f36219b;

    public /* synthetic */ C8581j(Context context, int i11) {
        this.f36218a = i11;
        this.f36219b = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws IOException {
        Intent intent;
        Uri data;
        OutputStream outputStreamOpenOutputStream;
        Object objM20541a;
        switch (this.f36218a) {
            case 0:
                C4444a result = (C4444a) obj;
                AbstractC6405j.m14278f(result, "result");
                if (result.f21964a == -1 && (intent = result.f21965b) != null && (data = intent.getData()) != null) {
                    DeveloperMenuDataExtractor.f10074a.getClass();
                    Context context = this.f36219b;
                    AbstractC6405j.m14278f(context, "context");
                    File cacheDir = context.getCacheDir();
                    File file = null;
                    if (cacheDir != null) {
                        File file2 = new File(AbstractC10177l0.m19442h(cacheDir.getAbsolutePath(), File.separator, "temp_data.zip"));
                        try {
                            ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(file2));
                            try {
                                BitmapUtil.f17630a.getClass();
                                File file3 = new File(BitmapUtil.m8291b(context));
                                if (!file3.exists()) {
                                    file3 = null;
                                }
                                if (file3 != null) {
                                    DeveloperMenuDataExtractor.m5532a(zipOutputStream, file3);
                                }
                                File[] fileArrListFiles = ((File) Logger.Companion.m6512a(Logger.f13199a, context, "").f13190h.getValue()).listFiles();
                                Iterator it = (fileArrListFiles != null ? AbstractC7329l.m15681O(fileArrListFiles) : C7339v.f30921a).iterator();
                                while (it.hasNext()) {
                                    DeveloperMenuDataExtractor.m5532a(zipOutputStream, (File) it.next());
                                }
                                File file4 = new File(context.getCacheDir(), "ConfigurationRepository.txt");
                                ConfigurationRepository.f12930a.getClass();
                                String string = ConfigurationRepository.m6266d().toString();
                                AbstractC6405j.m14277e(string, "toString(...)");
                                AbstractC12102j.m21537g(file4, string);
                                if (!file4.exists()) {
                                    file4 = null;
                                }
                                if (file4 != null) {
                                    DeveloperMenuDataExtractor.m5532a(zipOutputStream, file4);
                                }
                                zipOutputStream.close();
                                objM20541a = file2;
                                break;
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    AbstractC12417gd.m21935a(zipOutputStream, th2);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th4) {
                            objM20541a = AbstractC11267qe.m20541a(th4);
                        }
                        file = (File) (objM20541a instanceof C6864m ? null : objM20541a);
                    }
                    if (file != null && (outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(data)) != null) {
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                AbstractC12399fd.m21914a(fileInputStream, outputStreamOpenOutputStream);
                                fileInputStream.close();
                                outputStreamOpenOutputStream.close();
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    AbstractC12417gd.m21935a(fileInputStream, th5);
                                    throw th6;
                                }
                            }
                        } catch (Throwable th7) {
                            try {
                                throw th7;
                            } catch (Throwable th8) {
                                AbstractC12417gd.m21935a(outputStreamOpenOutputStream, th7);
                                throw th8;
                            }
                        }
                    }
                }
                return Unit.f28134a;
            default:
                Uri contentUri = (Uri) obj;
                AbstractC6405j.m14278f(contentUri, "contentUri");
                Intent intent2 = new Intent("android.intent.action.VIEW");
                intent2.setDataAndType(contentUri, "image/*");
                this.f36219b.startActivity(intent2);
                return Unit.f28134a;
        }
    }
}
