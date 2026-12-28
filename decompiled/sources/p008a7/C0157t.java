package p008a7;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.sqlite.p018db.InterfaceC0690a;
import androidx.sqlite.p018db.SupportSQLiteOpenHelper;
import com.samsung.android.app.smartcapture.aiassist.util.CommonUtil;
import com.samsung.android.app.smartcapture.baseutil.image.BitmapEncoder;
import com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager;
import com.samsung.android.app.smartcapture.baseutil.view.CaptureUtils;
import com.samsung.android.security.keystore.AttestationUtils;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.AbstractC3915v0;
import p169g6.C5086i;
import p324nn.InterfaceC7565c;
import p556xn.AbstractC12036b;

/* JADX INFO: renamed from: a7.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0157t implements InterfaceC0690a, ImageFileManager.PrepareListener, InterfaceC7565c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f454a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f455b;

    public /* synthetic */ C0157t(Context context, int i11) {
        this.f454a = i11;
        this.f455b = context;
    }

    @Override // androidx.sqlite.p018db.InterfaceC0690a
    public SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
        String str = configuration.f3328b;
        AbstractC3915v0 callback = configuration.f3329c;
        AbstractC6405j.m14278f(callback, "callback");
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
        }
        Context context = this.f455b;
        new SupportSQLiteOpenHelper.Configuration(context, str, callback, true, true);
        return new C5086i(context, str, callback, true, true);
    }

    @Override // com.samsung.android.app.smartcapture.baseutil.image.ImageFileManager.PrepareListener
    /* JADX INFO: renamed from: g */
    public void mo388g(BitmapEncoder.Result result, String str, Bitmap bitmap) {
        CommonUtil commonUtil = CommonUtil.f12429a;
        CaptureUtils.m6722g(this.f455b, str, true);
    }

    @Override // p324nn.InterfaceC7565c
    public Object get() {
        switch (this.f454a) {
            case 2:
                try {
                    return AbstractC12036b.m21474a(MessageDigest.getInstance(AttestationUtils.PUBKEY_DIGEST_ALGORITHM).digest(this.f455b.getPackageManager().getPackageInfo("com.samsung.android.scsp.configurator", 64).signatures[0].toByteArray()));
                } catch (NoSuchAlgorithmException e2) {
                    throw new IllegalArgumentException(e2);
                }
            default:
                Object systemService = this.f455b.getSystemService("sem_ssdid");
                for (Method method : systemService.getClass().getDeclaredMethods()) {
                    if (method.getName().equals("getSsdid")) {
                        method.setAccessible(true);
                        return (String) method.invoke(systemService, null);
                    }
                }
                return "";
        }
    }
}
