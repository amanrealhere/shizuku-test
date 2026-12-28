package p139f5;

import ac.AbstractC0220f;
import ac.AbstractC0223i;
import ac.C0216b;
import ac.C0218d;
import ac.C0231q;
import ac.C0236v;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseBooleanArray;
import androidx.datastore.preferences.protobuf.C0371k;
import androidx.media3.session.legacy.C0578a;
import androidx.media3.session.legacy.MediaDescriptionCompat;
import androidx.media3.session.legacy.MediaMetadataCompat;
import androidx.media3.session.legacy.MediaSessionCompat$QueueItem;
import androidx.media3.session.legacy.MediaSessionCompat$Token;
import androidx.media3.session.legacy.PlaybackStateCompat;
import co.AbstractC1708a;
import com.google.common.util.concurrent.C1748w;
import com.google.common.util.concurrent.ListenableFuture;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.imagetranslation.common.LttEngineErrors;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import p008a7.RunnableC0129f;
import p010a9.C0179d;
import p027b4.C0998f;
import p028b5.AbstractC1054w0;
import p028b5.C1009c;
import p028b5.C1010c0;
import p028b5.C1011c1;
import p028b5.C1016e0;
import p028b5.C1017e1;
import p028b5.C1019f0;
import p028b5.C1020f1;
import p028b5.C1021g;
import p028b5.C1027j;
import p028b5.C1030k0;
import p028b5.C1032l0;
import p028b5.C1034m0;
import p028b5.C1036n0;
import p028b5.C1041q;
import p028b5.C1045s;
import p028b5.C1051v;
import p028b5.C1053w;
import p028b5.C1057y;
import p045c5.C1552b;
import p084d5.AbstractC3927a;
import p084d5.AbstractC3933g;
import p084d5.C3929c;
import p112e5.C4193a;
import p143f9.C4679l;
import p168g5.C5054a;
import p168g5.C5055b;
import p168g5.C5063j;
import p168g5.C5067n;
import p168g5.C5068o;
import p403qr.C8642l;
import p474u9.AbstractC10155j0;
import q00.AbstractC8471a;
import tm.C9809a;

/* JADX INFO: renamed from: f5.x */
/* JADX INFO: loaded from: classes.dex */
public final class C4614x implements InterfaceC4602r, InterfaceC4616y {

    /* JADX INFO: renamed from: a */
    public final Context f22750a;

    /* JADX INFO: renamed from: b */
    public final C4604s f22751b;

    /* JADX INFO: renamed from: c */
    public final C4619z0 f22752c;

    /* JADX INFO: renamed from: d */
    public final C3929c f22753d;

    /* JADX INFO: renamed from: e */
    public final C4579f0 f22754e;

    /* JADX INFO: renamed from: f */
    public final Bundle f22755f;

    /* JADX INFO: renamed from: g */
    public C4679l f22756g;

    /* JADX INFO: renamed from: h */
    public C0578a f22757h;

    /* JADX INFO: renamed from: i */
    public boolean f22758i;

    /* JADX INFO: renamed from: j */
    public boolean f22759j;

    /* JADX INFO: renamed from: k */
    public C4581g0 f22760k;

    /* JADX INFO: renamed from: l */
    public C4581g0 f22761l;

    /* JADX INFO: renamed from: m */
    public C0179d f22762m;

    /* JADX INFO: renamed from: n */
    public final HashMap f22763n;

    /* JADX INFO: renamed from: o */
    public final C4604s f22764o;

    /* JADX INFO: renamed from: p */
    public C0236v f22765p;

    public C4614x(Context context, C4604s c4604s, C4619z0 c4619z0, Looper looper) {
        Bundle bundle = Bundle.EMPTY;
        this.f22760k = new C4581g0();
        this.f22761l = new C4581g0();
        this.f22762m = new C0179d(3);
        this.f22753d = new C3929c(looper, new C4193a(2));
        this.f22750a = context;
        this.f22751b = c4604s;
        this.f22754e = new C4579f0(this, looper);
        this.f22752c = c4619z0;
        this.f22755f = bundle;
        C0231q c0231q = C0231q.f701e;
        this.f22763n = new HashMap();
        new HashMap();
        this.f22764o = c4604s;
        this.f22765p = C0236v.f713s;
    }

    /* JADX INFO: renamed from: g */
    public static PlaybackStateCompat m12072g(PlaybackStateCompat playbackStateCompat) {
        if (playbackStateCompat == null) {
            return null;
        }
        if (playbackStateCompat.f2273d > 0.0f) {
            return playbackStateCompat;
        }
        AbstractC3927a.m11358i("MCImplLegacy", "Adjusting playback speed to 1.0f because negative playback speed isn't supported.");
        ArrayList arrayList = new ArrayList();
        long j11 = playbackStateCompat.f2272c;
        long j12 = playbackStateCompat.f2274e;
        int i11 = playbackStateCompat.f2275f;
        CharSequence charSequence = playbackStateCompat.f2276s;
        AbstractCollection abstractCollection = playbackStateCompat.f2267L;
        if (abstractCollection != null) {
            arrayList.addAll(abstractCollection);
        }
        return new PlaybackStateCompat(playbackStateCompat.f2270a, playbackStateCompat.f2271b, j11, 1.0f, j12, i11, charSequence, playbackStateCompat.f2266H, arrayList, playbackStateCompat.f2268M, playbackStateCompat.f2269Q);
    }

    /* JADX INFO: renamed from: h */
    public static C1010c0 m12073h(C0578a c0578a) {
        C5063j c5063j = c0578a.f2285a;
        String root = c5063j.f23793b.getRoot();
        C1016e0 c1016e0 = new C1016e0();
        c1016e0.f4362q = Boolean.TRUE;
        c1016e0.f4343G = 20;
        c1016e0.f4363r = Boolean.FALSE;
        c1016e0.f4344H = c5063j.f23793b.getExtras();
        C1019f0 c1019f0 = new C1019f0(c1016e0);
        C1041q c1041q = new C1041q();
        C0216b c0216b = AbstractC0220f.f671b;
        C0231q c0231q = C0231q.f701e;
        List list = Collections.EMPTY_LIST;
        C0231q c0231q2 = C0231q.f701e;
        C1051v c1051v = new C1051v();
        C1057y c1057y = C1057y.f4783d;
        root.getClass();
        return new C1010c0(root, new C1045s(c1041q), null, new C1053w(c1051v), c1019f0, c1057y);
    }

    @Override // p139f5.InterfaceC4616y
    /* JADX INFO: renamed from: a */
    public final boolean mo12064a() {
        return this.f22759j;
    }

    @Override // p139f5.InterfaceC4616y
    /* JADX INFO: renamed from: b */
    public final C4609u0 mo12065b() {
        if (this.f22757h == null) {
            return (C4609u0) this.f22762m.f524c;
        }
        C4609u0 c4609u0 = (C4609u0) this.f22762m.f524c;
        c4609u0.getClass();
        HashSet hashSet = new HashSet(c4609u0.f22693a);
        C0231q c0231q = C4607t0.f22685d;
        for (int i11 = 0; i11 < c0231q.f703d; i11++) {
            hashSet.add(new C4607t0(((Integer) c0231q.get(i11)).intValue()));
        }
        return new C4609u0(hashSet);
    }

    @Override // p139f5.InterfaceC4616y
    /* JADX INFO: renamed from: c */
    public final void mo12066c() {
        C4619z0 c4619z0 = this.f22752c;
        int type = c4619z0.f22775a.getType();
        C4604s c4604s = this.f22764o;
        if (type != 0) {
            c4604s.m12057c(new RunnableC4575d0(this, 1));
            return;
        }
        Object objMo12003d = c4619z0.f22775a.mo12003d();
        if (objMo12003d == null) {
            throw new IllegalStateException();
        }
        c4604s.m12057c(new RunnableC0129f(14, this, (MediaSessionCompat$Token) objMo12003d));
        c4604s.f22676d.post(new RunnableC4575d0(this, 0));
    }

    @Override // p139f5.InterfaceC4616y
    /* JADX INFO: renamed from: d */
    public final Bundle mo12067d() {
        return this.f22755f;
    }

    @Override // p139f5.InterfaceC4602r
    /* JADX INFO: renamed from: e */
    public final ListenableFuture mo12052e(C4593m0 c4593m0) {
        C4604s c4604s = this.f22764o;
        c4604s.getClass();
        if (!(Looper.myLooper() == c4604s.f22676d.getLooper())) {
            throw new IllegalStateException("MediaController method is called from a wrong thread. See javadoc of MediaController for details.");
        }
        InterfaceC4602r interfaceC4602r = c4604s.f22674b;
        if (!(!interfaceC4602r.mo12064a() ? C4609u0.f22691b : interfaceC4602r.mo12065b()).m12061a(SQLiteDatabase.SQLITE_MAX_LIKE_PATTERN_LENGTH)) {
            return AbstractC10155j0.m19408b(C4596o.m12045b(-4));
        }
        C1748w c1748w = new C1748w();
        HashMap map = this.f22763n;
        C0578a c0578a = (C0578a) map.get(c4593m0);
        if (c0578a != null) {
            C1010c0 c1010c0M12073h = m12073h(c0578a);
            C4596o.m12046c(c1010c0M12073h);
            SystemClock.elapsedRealtime();
            c1748w.set(new C4596o(0, c1010c0M12073h));
            return c1748w;
        }
        AbstractC0223i abstractC0223i = AbstractC4594n.f22585a;
        Bundle bundle = c4593m0.f22581a;
        Bundle bundle2 = new Bundle(bundle);
        if (bundle.containsKey("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY")) {
            boolean z9 = bundle.getBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", false);
            bundle2.remove("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY");
            bundle2.putInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", z9 ? 1 : 3);
        }
        bundle2.putBoolean("android.service.media.extra.RECENT", c4593m0.f22582b);
        bundle2.putBoolean("android.service.media.extra.OFFLINE", c4593m0.f22583c);
        bundle2.putBoolean("android.service.media.extra.SUGGESTED", c4593m0.f22584d);
        bundle2.putInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0);
        C0578a c0578a2 = new C0578a(this.f22750a, (this.f22759j ? this.f22752c : null).f22775a.mo12002c(), new C4612w(this, c1748w, c4593m0), bundle2);
        map.put(c4593m0, c0578a2);
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        c0578a2.f2285a.f23793b.connect();
        return c1748w;
    }

    @Override // p139f5.InterfaceC4602r
    /* JADX INFO: renamed from: f */
    public final ListenableFuture mo12053f(String str, C4593m0 c4593m0) {
        C4604s c4604s = this.f22764o;
        c4604s.getClass();
        if (!(Looper.myLooper() == c4604s.f22676d.getLooper())) {
            throw new IllegalStateException("MediaController method is called from a wrong thread. See javadoc of MediaController for details.");
        }
        InterfaceC4602r interfaceC4602r = c4604s.f22674b;
        if (!(!interfaceC4602r.mo12064a() ? C4609u0.f22691b : interfaceC4602r.mo12065b()).m12061a(50006)) {
            return AbstractC10155j0.m19408b(C4596o.m12045b(-4));
        }
        C0578a c0578a = this.f22757h;
        if (c0578a == null) {
            return AbstractC10155j0.m19408b(C4596o.m12045b(-100));
        }
        C1748w c1748w = new C1748w();
        Bundle bundle = new Bundle(c4593m0.f22581a);
        bundle.putInt("android.media.browse.extra.PAGE", 0);
        bundle.putInt("android.media.browse.extra.PAGE_SIZE", 1);
        bundle.putInt("android.media.browse.extra.PAGE", 0);
        bundle.putInt("android.media.browse.extra.PAGE_SIZE", 1);
        c0578a.m1548b(str, bundle, new C9809a(10, c1748w));
        return c1748w;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0210  */
    /* JADX WARN: Code duplicated, block: B:102:0x0212  */
    /* JADX WARN: Code duplicated, block: B:105:0x022b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0236  */
    /* JADX WARN: Code duplicated, block: B:113:0x0240  */
    /* JADX WARN: Code duplicated, block: B:114:0x024f  */
    /* JADX WARN: Code duplicated, block: B:206:0x043a A[PHI: r35
      0x043a: PHI (r35v15 long) = (r35v7 long), (r35v16 long) binds: [B:209:0x0444, B:204:0x0437] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:214:0x0452  */
    /* JADX WARN: Code duplicated, block: B:230:0x049d  */
    /* JADX WARN: Code duplicated, block: B:233:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:236:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:239:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:242:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:245:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:248:0x0500  */
    /* JADX WARN: Code duplicated, block: B:251:0x050b  */
    /* JADX WARN: Code duplicated, block: B:253:0x0514  */
    /* JADX WARN: Code duplicated, block: B:255:0x0517  */
    /* JADX WARN: Code duplicated, block: B:258:0x0535  */
    /* JADX WARN: Code duplicated, block: B:260:0x0542  */
    /* JADX WARN: Code duplicated, block: B:261:0x0546  */
    /* JADX WARN: Code duplicated, block: B:264:0x054e  */
    /* JADX WARN: Code duplicated, block: B:266:0x0557  */
    /* JADX WARN: Code duplicated, block: B:269:0x0563  */
    /* JADX WARN: Code duplicated, block: B:272:0x0587  */
    /* JADX WARN: Code duplicated, block: B:274:0x058e  */
    /* JADX WARN: Code duplicated, block: B:321:0x067f  */
    /* JADX WARN: Code duplicated, block: B:323:0x0683  */
    /* JADX WARN: Code duplicated, block: B:331:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:333:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:335:0x06be  */
    /* JADX WARN: Code duplicated, block: B:337:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:338:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:340:0x06d2 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:342:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:347:0x0704  */
    /* JADX WARN: Code duplicated, block: B:348:0x0707  */
    /* JADX WARN: Code duplicated, block: B:351:0x070d  */
    /* JADX WARN: Code duplicated, block: B:353:0x0711  */
    /* JADX WARN: Code duplicated, block: B:356:0x071a A[Catch: m -> 0x0750, TRY_LEAVE, TryCatch #1 {m -> 0x0750, blocks: (B:354:0x0715, B:355:0x0717, B:356:0x071a), top: B:562:0x0715 }] */
    /* JADX WARN: Code duplicated, block: B:360:0x0730  */
    /* JADX WARN: Code duplicated, block: B:361:0x0734  */
    /* JADX WARN: Code duplicated, block: B:363:0x0738 A[Catch: m -> 0x0752, TryCatch #0 {m -> 0x0752, blocks: (B:358:0x0720, B:359:0x072f, B:363:0x0738, B:366:0x0743), top: B:561:0x0717 }] */
    /* JADX WARN: Code duplicated, block: B:366:0x0743 A[Catch: m -> 0x0752, TRY_LEAVE, TryCatch #0 {m -> 0x0752, blocks: (B:358:0x0720, B:359:0x072f, B:363:0x0738, B:366:0x0743), top: B:561:0x0717 }] */
    /* JADX WARN: Code duplicated, block: B:375:0x077d  */
    /* JADX WARN: Code duplicated, block: B:376:0x0780  */
    /* JADX WARN: Code duplicated, block: B:380:0x0789  */
    /* JADX WARN: Code duplicated, block: B:382:0x078e  */
    /* JADX WARN: Code duplicated, block: B:384:0x0795  */
    /* JADX WARN: Code duplicated, block: B:385:0x0797  */
    /* JADX WARN: Code duplicated, block: B:388:0x07a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:391:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:394:0x07b5  */
    /* JADX WARN: Code duplicated, block: B:395:0x07b8  */
    /* JADX WARN: Code duplicated, block: B:397:0x07be  */
    /* JADX WARN: Code duplicated, block: B:398:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:403:0x07e5  */
    /* JADX WARN: Code duplicated, block: B:404:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:407:0x07f4  */
    /* JADX WARN: Code duplicated, block: B:408:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:410:0x07fb  */
    /* JADX WARN: Code duplicated, block: B:411:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:414:0x08a7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:416:0x08b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:417:0x08b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:420:0x08bf  */
    /* JADX WARN: Code duplicated, block: B:422:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:424:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:427:0x08da  */
    /* JADX WARN: Code duplicated, block: B:430:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:433:0x08f7 A[LOOP:4: B:428:0x08dd->B:433:0x08f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:436:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:437:0x0908  */
    /* JADX WARN: Code duplicated, block: B:439:0x0912  */
    /* JADX WARN: Code duplicated, block: B:441:0x0926  */
    /* JADX WARN: Code duplicated, block: B:444:0x092e  */
    /* JADX WARN: Code duplicated, block: B:446:0x0937  */
    /* JADX WARN: Code duplicated, block: B:448:0x093f  */
    /* JADX WARN: Code duplicated, block: B:450:0x0944  */
    /* JADX WARN: Code duplicated, block: B:453:0x095f  */
    /* JADX WARN: Code duplicated, block: B:456:0x096e  */
    /* JADX WARN: Code duplicated, block: B:458:0x097b  */
    /* JADX WARN: Code duplicated, block: B:460:0x0985  */
    /* JADX WARN: Code duplicated, block: B:461:0x0987  */
    /* JADX WARN: Code duplicated, block: B:463:0x0993  */
    /* JADX WARN: Code duplicated, block: B:465:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:466:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:469:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:471:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:473:0x09d8  */
    /* JADX WARN: Code duplicated, block: B:474:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:477:0x09e9  */
    /* JADX WARN: Code duplicated, block: B:479:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:480:0x09f0  */
    /* JADX WARN: Code duplicated, block: B:483:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:486:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:488:0x09fd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:494:0x0a10 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:498:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:501:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:504:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:507:0x0a52  */
    /* JADX WARN: Code duplicated, block: B:510:0x0a60  */
    /* JADX WARN: Code duplicated, block: B:513:0x0a73  */
    /* JADX WARN: Code duplicated, block: B:516:0x0a81  */
    /* JADX WARN: Code duplicated, block: B:519:0x0a91  */
    /* JADX WARN: Code duplicated, block: B:522:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:525:0x0ab9  */
    /* JADX WARN: Code duplicated, block: B:528:0x0ac9  */
    /* JADX WARN: Code duplicated, block: B:532:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:535:0x0ae9  */
    /* JADX WARN: Code duplicated, block: B:538:0x0aff  */
    /* JADX WARN: Code duplicated, block: B:540:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:541:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:545:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:547:0x0b26  */
    /* JADX WARN: Code duplicated, block: B:548:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:551:0x0b34  */
    /* JADX WARN: Code duplicated, block: B:553:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:554:0x0b40  */
    /* JADX WARN: Code duplicated, block: B:557:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:562:0x0715 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:574:0x08fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:575:0x08f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x018d  */
    /* JADX WARN: Code duplicated, block: B:72:0x018f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f0 A[PHI: r0 r8
      0x01f0: PHI (r0v7 int) = (r0v4 int), (r0v4 int), (r0v15 int) binds: [B:98:0x0208, B:113:0x0240, B:91:0x01d6] A[DONT_GENERATE, DONT_INLINE]
      0x01f0: PHI (r8v15 f5.r0) = (r8v9 f5.r0), (r8v12 f5.r0), (r8v17 f5.r0) binds: [B:98:0x0208, B:113:0x0240, B:91:0x01d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:94:0x01fa A[PHI: r8
      0x01fa: PHI (r8v13 f5.r0) = (r8v8 f5.r0), (r8v16 f5.r0) binds: [B:96:0x0201, B:93:0x01f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:97:0x0203  */
    /* JADX WARN: Code duplicated, block: B:99:0x020a  */
    /* JADX WARN: Type inference failed for: r2v46, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v60, types: [java.util.AbstractCollection, java.util.List] */
    /* JADX INFO: renamed from: i */
    public final void m12074i(boolean z9, C4581g0 c4581g0) {
        MediaController.PlaybackInfo playbackInfo;
        String str;
        C5068o c5068o;
        C4603r0 c4603r0;
        long j11;
        long j12;
        boolean z11;
        int iMo2591g;
        boolean z12;
        C1019f0 c1019f0M12038h;
        AbstractC0220f abstractC0220f;
        C1010c0 c1010c0;
        C1010c0 c1010c0M12037g;
        AbstractC0220f abstractC0220f2;
        int size;
        C4601q0 c4601q0;
        boolean z13;
        int i11;
        C1019f0 c1019f0;
        C1019f0 c1019f1;
        int i12;
        boolean z14;
        int i13;
        C4609u0 c4609u0;
        AbstractC0220f abstractC0220fM520q;
        C5068o c5068o2;
        int i14;
        long j13;
        C4609u0 c4609u1;
        AbstractC0220f abstractC0220f3;
        int i15;
        C1034m0 c1034m0;
        int i16;
        C4614x c4614x;
        C4611v0 c4611v0;
        String string;
        String string2;
        long jM12031a;
        int iMax;
        C1034m0 c1034m1;
        boolean z15;
        C1032l0 c1032l0;
        C5055b c5055b;
        C1009c c1009c;
        C1009c c1009c2;
        boolean z16;
        C1032l0 c1032l1;
        int i17;
        int i18;
        int i19;
        boolean z17;
        int i21;
        boolean z18;
        C1021g c1021gM1056b;
        C1021g c1021g;
        int i22;
        boolean z19;
        int i23;
        C1010c0 c1010c1;
        int i24;
        int i25;
        C4599p0 c4599p0;
        int i26;
        C1032l0 c1032l2;
        boolean z21;
        C0179d c0179d;
        C1034m0 c1034m2;
        C4581g0 c4581g1;
        C0179d c0179d2;
        long j14;
        boolean zM2600h;
        C1010c0 c1010c0M12049c;
        C4601q0 c4601q1;
        boolean z22;
        int i27;
        AbstractC0220f abstractC0220f4;
        C1032l0 c1032l3;
        boolean z23;
        Integer num;
        long jM12033c;
        long jM12033c2;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        C4581g0 c4581g2;
        C0179d c0179d3;
        C4599p0 c4599p1;
        C4611v0 c4611v1;
        boolean zEquals;
        C3929c c3929c;
        int i28;
        boolean z24;
        CharSequence charSequence;
        boolean z25;
        PlaybackStateCompat playbackStateCompat;
        int i29;
        boolean z26;
        boolean z27;
        C1030k0 c1030k0M12040j;
        int i31;
        int i32;
        boolean z28;
        boolean z29;
        boolean z31;
        boolean z32;
        ?? r5;
        C4609u0 c4609u2;
        ?? r11;
        if (this.f22758i || !this.f22759j) {
            return;
        }
        C4581g0 c4581g3 = this.f22760k;
        C0179d c0179d4 = this.f22762m;
        String packageName = ((C5067n) this.f22756g.f22897b).f2286a.getPackageName();
        long flags = ((C5067n) this.f22756g.f22897b).f2286a.getFlags();
        boolean z33 = ((C5067n) this.f22756g.f22897b).f2290e.m1542a() != null;
        int ratingType = ((C5067n) this.f22756g.f22897b).f2286a.getRatingType();
        C4604s c4604s = this.f22764o;
        long j15 = c4604s.f22677e;
        InterfaceC4600q interfaceC4600q = c4604s.f22675c;
        Handler handler = c4604s.f22676d;
        String volumeControlId = (AbstractC3933g.f20530a >= 30 && (playbackInfo = ((C5067n) this.f22756g.f22897b).f2286a.getPlaybackInfo()) != null) ? playbackInfo.getVolumeControlId() : null;
        List list = (List) c4581g3.f22564f;
        PlaybackStateCompat playbackStateCompat2 = (PlaybackStateCompat) c4581g3.f22562d;
        List list2 = (List) c4581g0.f22564f;
        boolean z34 = z33;
        CharSequence charSequence2 = (CharSequence) c4581g0.f22565s;
        PlaybackStateCompat playbackStateCompat3 = (PlaybackStateCompat) c4581g0.f22562d;
        MediaMetadataCompat mediaMetadataCompat = (MediaMetadataCompat) c4581g0.f22563e;
        C5068o c5068o3 = (C5068o) c4581g0.f22561c;
        boolean z35 = list != list2;
        String str2 = "initialCapacity";
        if (z35) {
            C4603r0 c4603r1 = C4603r0.f22669g;
            AbstractC1708a.m3538b(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            int i33 = 0;
            int i34 = 0;
            while (i33 < list2.size()) {
                MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) list2.get(i33);
                AbstractC0223i abstractC0223i = AbstractC4594n.f22585a;
                int i35 = i33;
                MediaDescriptionCompat mediaDescriptionCompat = mediaSessionCompat$QueueItem.f2255a;
                mediaDescriptionCompat.getClass();
                C5068o c5068o4 = c5068o3;
                String str3 = str2;
                C4601q0 c4601q2 = new C4601q0(AbstractC4594n.m12036f(mediaDescriptionCompat, false, true), mediaSessionCompat$QueueItem.f2256b, -9223372036854775807L);
                int i36 = i34 + 1;
                int iM512d = C0218d.m512d(objArrCopyOf.length, i36);
                if (iM512d > objArrCopyOf.length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iM512d);
                }
                objArrCopyOf[i34] = c4601q2;
                i33 = i35 + 1;
                i34 = i36;
                c5068o3 = c5068o4;
                str2 = str3;
            }
            str = str2;
            c5068o = c5068o3;
            c4603r0 = new C4603r0(AbstractC0220f.m520q(i34, objArrCopyOf), null);
        } else {
            str = "initialCapacity";
            c5068o = c5068o3;
            C4603r0 c4603r2 = (C4603r0) ((C4599p0) c0179d4.f523b).f22649j;
            c4603r0 = new C4603r0(c4603r2.f22671e, c4603r2.f22672f);
        }
        boolean z36 = ((MediaMetadataCompat) c4581g3.f22563e) != mediaMetadataCompat || z9;
        if (playbackStateCompat2 == null) {
            j12 = -1;
            j11 = -1;
        } else {
            j11 = -1;
            j12 = playbackStateCompat2.f2268M;
        }
        long j16 = playbackStateCompat3 == null ? j11 : playbackStateCompat3.f2268M;
        boolean z37 = j12 != j16 || z9;
        long jM12034d = AbstractC4594n.m12034d(mediaMetadataCompat);
        String str4 = str;
        if (z36 || z37 || z35) {
            if (list2 == null || j16 == j11) {
                z11 = z36;
            } else {
                z11 = z36;
                iMo2591g = 0;
                while (true) {
                    if (iMo2591g < list2.size()) {
                        long j17 = j16;
                        if (((MediaSessionCompat$QueueItem) list2.get(iMo2591g)).f2256b == j17) {
                            break;
                        }
                        iMo2591g++;
                        j16 = j17;
                    }
                }
                if (mediaMetadataCompat != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12 && z11) {
                    c1019f0M12038h = AbstractC4594n.m12039i(mediaMetadataCompat, ratingType);
                } else if (z12 && z37) {
                    c1019f0M12038h = iMo2591g == -1 ? C1019f0.f4388J : AbstractC4594n.m12038h(((MediaSessionCompat$QueueItem) list2.get(iMo2591g)).f2255a, ratingType, false, true);
                } else {
                    c1019f0M12038h = ((C4599p0) c0179d4.f523b).f22665z;
                }
                abstractC0220f = c4603r0.f22671e;
                if (iMo2591g == -1 || !z11) {
                    if (iMo2591g != -1) {
                        c4603r0 = new C4603r0(abstractC0220f, null);
                        if (z12) {
                            if (iMo2591g >= c4603r0.mo2591g()) {
                                c1010c0 = null;
                            } else {
                                c1010c0 = c4603r0.m12054i(iMo2591g).f22666a;
                            }
                            c1010c0.getClass();
                            c1010c0M12037g = AbstractC4594n.m12037g(c1010c0.f4260a, mediaMetadataCompat, ratingType);
                            abstractC0220f2 = c4603r0.f22671e;
                            size = abstractC0220f2.size();
                            c4601q0 = c4603r0.f22672f;
                            if (iMo2591g >= size || (iMo2591g == abstractC0220f2.size() && c4601q0 != null)) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            AbstractC3927a.m11352c(z13);
                            if (iMo2591g == abstractC0220f2.size()) {
                                c4603r0 = new C4603r0(abstractC0220f2, new C4601q0(c1010c0M12037g, -1L, jM12034d));
                            } else {
                                long j18 = ((C4601q0) abstractC0220f2.get(iMo2591g)).f22667b;
                                C0218d c0218d = new C0218d(0);
                                c0218d.m514b(abstractC0220f2.subList(0, iMo2591g));
                                c0218d.m513a(new C4601q0(c1010c0M12037g, j18, jM12034d));
                                c0218d.m514b(abstractC0220f2.subList(iMo2591g + 1, abstractC0220f2.size()));
                                c0218d.f667c = true;
                                c4603r0 = new C4603r0(AbstractC0220f.m520q(c0218d.f666b, c0218d.f665a), c4601q0);
                            }
                        }
                    } else {
                        iMo2591g = 0;
                    }
                } else if (z12) {
                    AbstractC3927a.m11358i("MCImplLegacy", "Adding a fake MediaItem at the end of the list because there's no QueueItem with the active queue id and current Timeline should have currently playing MediaItem.");
                    CharSequence charSequence3 = mediaMetadataCompat.f2254a.getCharSequence("android.media.metadata.MEDIA_ID");
                    c4603r0 = new C4603r0(abstractC0220f, new C4601q0(AbstractC4594n.m12037g(charSequence3 != null ? charSequence3.toString() : null, mediaMetadataCompat, ratingType), -1L, jM12034d));
                    iMo2591g = c4603r0.mo2591g() - 1;
                } else {
                    c4603r0 = new C4603r0(abstractC0220f, null);
                    iMo2591g = 0;
                }
                i11 = iMo2591g;
                c1019f0 = c1019f0M12038h;
            }
            iMo2591g = -1;
            if (mediaMetadataCompat != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                if (z12) {
                    c1019f0M12038h = ((C4599p0) c0179d4.f523b).f22665z;
                } else {
                    c1019f0M12038h = ((C4599p0) c0179d4.f523b).f22665z;
                }
            } else if (z12) {
                c1019f0M12038h = ((C4599p0) c0179d4.f523b).f22665z;
            } else {
                c1019f0M12038h = ((C4599p0) c0179d4.f523b).f22665z;
            }
            abstractC0220f = c4603r0.f22671e;
            if (iMo2591g == -1) {
                if (iMo2591g != -1) {
                    c4603r0 = new C4603r0(abstractC0220f, null);
                    if (z12) {
                        if (iMo2591g >= c4603r0.mo2591g()) {
                            c1010c0 = null;
                        } else {
                            c1010c0 = c4603r0.m12054i(iMo2591g).f22666a;
                        }
                        c1010c0.getClass();
                        c1010c0M12037g = AbstractC4594n.m12037g(c1010c0.f4260a, mediaMetadataCompat, ratingType);
                        abstractC0220f2 = c4603r0.f22671e;
                        size = abstractC0220f2.size();
                        c4601q0 = c4603r0.f22672f;
                        if (iMo2591g >= size) {
                            z13 = true;
                        } else {
                            z13 = true;
                        }
                        AbstractC3927a.m11352c(z13);
                        if (iMo2591g == abstractC0220f2.size()) {
                            c4603r0 = new C4603r0(abstractC0220f2, new C4601q0(c1010c0M12037g, -1L, jM12034d));
                        } else {
                            long j19 = ((C4601q0) abstractC0220f2.get(iMo2591g)).f22667b;
                            C0218d c0218d2 = new C0218d(0);
                            c0218d2.m514b(abstractC0220f2.subList(0, iMo2591g));
                            c0218d2.m513a(new C4601q0(c1010c0M12037g, j19, jM12034d));
                            c0218d2.m514b(abstractC0220f2.subList(iMo2591g + 1, abstractC0220f2.size()));
                            c0218d2.f667c = true;
                            c4603r0 = new C4603r0(AbstractC0220f.m520q(c0218d2.f666b, c0218d2.f665a), c4601q0);
                        }
                    }
                } else {
                    iMo2591g = 0;
                }
            } else if (iMo2591g != -1) {
                c4603r0 = new C4603r0(abstractC0220f, null);
                if (z12) {
                    if (iMo2591g >= c4603r0.mo2591g()) {
                        c1010c0 = null;
                    } else {
                        c1010c0 = c4603r0.m12054i(iMo2591g).f22666a;
                    }
                    c1010c0.getClass();
                    c1010c0M12037g = AbstractC4594n.m12037g(c1010c0.f4260a, mediaMetadataCompat, ratingType);
                    abstractC0220f2 = c4603r0.f22671e;
                    size = abstractC0220f2.size();
                    c4601q0 = c4603r0.f22672f;
                    if (iMo2591g >= size) {
                        z13 = true;
                    } else {
                        z13 = true;
                    }
                    AbstractC3927a.m11352c(z13);
                    if (iMo2591g == abstractC0220f2.size()) {
                        c4603r0 = new C4603r0(abstractC0220f2, new C4601q0(c1010c0M12037g, -1L, jM12034d));
                    } else {
                        long j110 = ((C4601q0) abstractC0220f2.get(iMo2591g)).f22667b;
                        C0218d c0218d3 = new C0218d(0);
                        c0218d3.m514b(abstractC0220f2.subList(0, iMo2591g));
                        c0218d3.m513a(new C4601q0(c1010c0M12037g, j110, jM12034d));
                        c0218d3.m514b(abstractC0220f2.subList(iMo2591g + 1, abstractC0220f2.size()));
                        c0218d3.f667c = true;
                        c4603r0 = new C4603r0(AbstractC0220f.m520q(c0218d3.f666b, c0218d3.f665a), c4601q0);
                    }
                }
            } else {
                iMo2591g = 0;
            }
            i11 = iMo2591g;
            c1019f0 = c1019f0M12038h;
        } else {
            C4599p0 c4599p2 = (C4599p0) c0179d4.f523b;
            i11 = c4599p2.f22642c.f22740a.f4622a;
            c1019f0 = c4599p2.f22665z;
        }
        if (((CharSequence) c4581g3.f22565s) == charSequence2) {
            c1019f1 = ((C4599p0) c0179d4.f523b).f22652m;
        } else if (charSequence2 == null) {
            c1019f1 = C1019f0.f4388J;
        } else {
            C1016e0 c1016e0 = new C1016e0();
            c1016e0.f4346a = charSequence2;
            c1019f1 = new C1019f0(c1016e0);
        }
        C1019f0 c1019f2 = c1019f1;
        int i37 = c4581g0.f22559a;
        if (i37 == -1 || i37 == 0) {
            i12 = 0;
        } else if (i37 == 1) {
            i12 = 1;
        } else if (i37 == 2 || i37 == 3) {
            i12 = 2;
        } else {
            AbstractC3927a.m11358i("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i37 + " was converted to `Player.REPEAT_MODE_OFF`");
            i12 = 0;
        }
        int i38 = c4581g0.f22560b;
        if (i38 == -1 || i38 == 0) {
            z14 = false;
        } else {
            if (i38 != 1 && i38 != 2) {
                throw new IllegalArgumentException(AbstractC8471a.m17545f(i38, "Unrecognized ShuffleMode: "));
            }
            z14 = true;
        }
        if (playbackStateCompat2 != playbackStateCompat3) {
            HashSet<C4607t0> hashSet = new HashSet();
            C0231q c0231q = C4607t0.f22684c;
            for (int i39 = 0; i39 < c0231q.f703d; i39++) {
                hashSet.add(new C4607t0(((Integer) c0231q.get(i39)).intValue()));
            }
            if (!z34) {
                for (C4607t0 c4607t0 : hashSet) {
                    if (c4607t0.f22689a == 40010) {
                        hashSet.remove(c4607t0);
                        break;
                    }
                }
            }
            if (playbackStateCompat3 != null && (r11 = playbackStateCompat3.f2267L) != 0) {
                for (PlaybackStateCompat.CustomAction customAction : r11) {
                    String str5 = customAction.f2277a;
                    Bundle bundle = customAction.f2280d;
                    if (bundle == null) {
                        bundle = Bundle.EMPTY;
                    }
                    hashSet.add(new C4607t0(bundle, str5));
                }
            }
            C4609u0 c4609u3 = new C4609u0(hashSet);
            if (playbackStateCompat3 == null || (r5 = playbackStateCompat3.f2267L) == 0) {
                C0216b c0216b = AbstractC0220f.f671b;
                abstractC0220fM520q = C0231q.f701e;
                i13 = i12;
                c4609u2 = c4609u3;
            } else {
                AbstractC1708a.m3538b(4, str4);
                Object[] objArrCopyOf2 = new Object[4];
                int i41 = 0;
                for (Iterator it = r5.iterator(); it.hasNext(); it = it) {
                    PlaybackStateCompat.CustomAction customAction2 = (PlaybackStateCompat.CustomAction) it.next();
                    String str6 = customAction2.f2277a;
                    int i42 = i12;
                    Bundle bundle2 = customAction2.f2280d;
                    C4566a c4566a = new C4566a(bundle2 != null ? bundle2.getInt("androidx.media3.session.EXTRAS_KEY_COMMAND_BUTTON_ICON_COMPAT", 0) : 0, customAction2.f2279c);
                    c4566a.m11999c(new C4607t0(bundle2 == null ? Bundle.EMPTY : bundle2, str6));
                    c4566a.f22467f = customAction2.f2278b;
                    c4566a.f22469h = true;
                    C4569b c4569bM11997a = c4566a.m11997a();
                    int i43 = i41 + 1;
                    int iM512d2 = C0218d.m512d(objArrCopyOf2.length, i43);
                    if (iM512d2 > objArrCopyOf2.length) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, iM512d2);
                    }
                    objArrCopyOf2[i41] = c4569bM11997a;
                    i41 = i43;
                    i12 = i42;
                    c4609u3 = c4609u3;
                }
                i13 = i12;
                c4609u2 = c4609u3;
                abstractC0220fM520q = AbstractC0220f.m520q(i41, objArrCopyOf2);
            }
            c4609u0 = c4609u2;
        } else {
            i13 = i12;
            c4609u0 = (C4609u0) c0179d4.f524c;
            abstractC0220fM520q = (AbstractC0220f) c0179d4.f526e;
        }
        if (c5068o != null) {
            c5068o2 = c5068o;
            i14 = c5068o2.f23806c;
        } else {
            c5068o2 = c5068o;
            i14 = 0;
        }
        C8642l c8642l = new C8642l((byte) 0, 4);
        long j21 = playbackStateCompat3 == null ? 0L : playbackStateCompat3.f2274e;
        C4603r0 c4603r3 = c4603r0;
        if (AbstractC4594n.m12043m(j21, 4L)) {
            j13 = 4;
            if (AbstractC4594n.m12043m(j21, 2L)) {
                c8642l.m17790J(1);
            }
            if (AbstractC4594n.m12043m(j21, 16384L)) {
                c8642l.m17790J(2);
            }
            if ((AbstractC4594n.m12043m(j21, 32768L) && AbstractC4594n.m12043m(j21, 1024L)) || ((AbstractC4594n.m12043m(j21, 65536L) && AbstractC4594n.m12043m(j21, 2048L)) || (AbstractC4594n.m12043m(j21, 131072L) && AbstractC4594n.m12043m(j21, 8192L)))) {
                c8642l.m17791K(31, 2);
            }
            if (AbstractC4594n.m12043m(j21, 8L)) {
                c8642l.m17790J(11);
            }
            if (AbstractC4594n.m12043m(j21, 64L)) {
                c8642l.m17790J(12);
            }
            c4609u1 = c4609u0;
            if (AbstractC4594n.m12043m(j21, 256L)) {
                c8642l.m17791K(5, 4);
            }
            if (AbstractC4594n.m12043m(j21, 32L)) {
                c8642l.m17791K(9, 8);
            }
            if (AbstractC4594n.m12043m(j21, 16L)) {
                c8642l.m17791K(7, 6);
            }
            if (AbstractC4594n.m12043m(j21, 4194304L)) {
                c8642l.m17790J(13);
            }
            abstractC0220f3 = abstractC0220fM520q;
            if (AbstractC4594n.m12043m(j21, 1L)) {
                c8642l.m17790J(3);
            }
            if (i14 == 1) {
                c8642l.m17791K(26, 34);
            } else if (i14 == 2) {
                c8642l.m17791K(26, 34, 25, 33);
            }
            c8642l.m17791K(23, 17, 18, 16, 21, 32);
            if ((flags & j13) != 0) {
                c8642l.m17790J(20);
                i15 = i11;
                if (AbstractC4594n.m12043m(j21, 4096L)) {
                    c8642l.m17790J(10);
                }
            } else {
                i15 = i11;
            }
            if (z34) {
                if (AbstractC4594n.m12043m(j21, 262144L)) {
                    c8642l.m17790J(15);
                }
                if (AbstractC4594n.m12043m(j21, 2097152L)) {
                    c8642l.m17790J(14);
                }
            }
            C0998f c0998f = (C0998f) c8642l.f36396b;
            AbstractC3927a.m11354e(!c0998f.f4148b);
            c0998f.f4148b = true;
            c1034m0 = new C1034m0(new C1027j((SparseBooleanArray) c0998f.f4149c));
            C1030k0 c1030k0M12040j2 = AbstractC4594n.m12040j(playbackStateCompat3);
            if (playbackStateCompat3 == null) {
                i16 = playbackStateCompat3.f2270a;
                int i44 = playbackStateCompat3.f2275f;
                CharSequence charSequence4 = playbackStateCompat3.f2276s;
                Bundle bundle3 = playbackStateCompat3.f2269Q;
                if (i16 != 7 || i44 == 0) {
                    c4614x = this;
                    c4611v0 = null;
                } else {
                    int iM12042l = AbstractC4594n.m12042l(i44);
                    if (charSequence4 != null) {
                        string2 = charSequence4.toString();
                        c4614x = this;
                    } else {
                        c4614x = this;
                        Context context = c4614x.f22750a;
                        if (iM12042l == -100) {
                            string = context.getString(R.string.error_message_disconnected);
                        } else if (iM12042l == 1) {
                            string = context.getString(R.string.error_message_info_cancelled);
                        } else if (iM12042l == -6) {
                            string = context.getString(R.string.error_message_not_supported);
                        } else if (iM12042l == -5) {
                            string = context.getString(R.string.error_message_io);
                        } else if (iM12042l == -4) {
                            string = context.getString(R.string.error_message_permission_denied);
                        } else if (iM12042l == -3) {
                            string = context.getString(R.string.error_message_bad_value);
                        } else if (iM12042l != -2) {
                            switch (iM12042l) {
                                case LttEngineErrors.ERROR_INPAINTING_RESOLUTION_NOT_SUPPORTED /* -110 */:
                                    string = context.getString(R.string.error_message_content_already_playing);
                                    break;
                                case LttEngineErrors.ERROR_INPAINTING_INPUT_IMAGE_NULL /* -109 */:
                                    string = context.getString(R.string.error_message_end_of_playlist);
                                    break;
                                case LttEngineErrors.ERROR_INPAINTING_GET_MASK_NATIVE_FAILED /* -108 */:
                                    string = context.getString(R.string.error_message_setup_required);
                                    break;
                                case LttEngineErrors.ERROR_INPAINTING_VEX_MANAGER_NULL /* -107 */:
                                    string = context.getString(R.string.error_message_skip_limit_reached);
                                    break;
                                case LttEngineErrors.ERROR_INPAINTING_IMG_DIM_MISMATCH /* -106 */:
                                    string = context.getString(R.string.error_message_not_available_in_region);
                                    break;
                                case LttEngineErrors.ERROR_INPAINTING_IMG_DECODING_FAILED /* -105 */:
                                    string = context.getString(R.string.error_message_parental_control_restricted);
                                    break;
                                case LttEngineErrors.ERROR_INPAINTING_NOT_SUPPORTED /* -104 */:
                                    string = context.getString(R.string.error_message_concurrent_stream_limit);
                                    break;
                                case LttEngineErrors.ERROR_INPAINTING_PROCESSING_FAILED /* -103 */:
                                    string = context.getString(R.string.error_message_premium_account_required);
                                    break;
                                case LttEngineErrors.ERROR_INPAINTING_INITIALIZATION_FAILED /* -102 */:
                                    string = context.getString(R.string.error_message_authentication_expired);
                                    break;
                                default:
                                    string = context.getString(R.string.error_message_fallback);
                                    break;
                            }
                        } else {
                            string = context.getString(R.string.error_message_invalid_state);
                        }
                        string2 = string;
                    }
                    if (bundle3 == null) {
                        bundle3 = Bundle.EMPTY;
                    }
                    c4611v0 = new C4611v0(iM12042l, string2, bundle3);
                }
                long jM12033c3 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15);
                long jM12031a2 = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15);
                jM12031a = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15);
                long jM12034d2 = AbstractC4594n.m12034d(mediaMetadataCompat);
                if (jM12031a == -9223372036854775807L && jM12034d2 != -9223372036854775807L) {
                    if (jM12034d2 == 0) {
                        iMax = 100;
                    } else {
                        int i45 = AbstractC3933g.f20530a;
                        iMax = Math.max(0, Math.min((int) ((jM12031a * 100) / jM12034d2), 100));
                    }
                }
                long jM12031a3 = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15) - AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15);
                if (mediaMetadataCompat == null) {
                    c1034m1 = c1034m0;
                    z15 = mediaMetadataCompat.m1540b("android.media.metadata.ADVERTISEMENT") != 0;
                    if (playbackStateCompat3 == null) {
                        c1032l0 = C1032l0.f4532c;
                    } else {
                        c1032l0 = new C1032l0(playbackStateCompat3.f2273d);
                    }
                    if (c5068o2 == null || (c5055b = c5068o2.f23805b) == null) {
                        c1009c2 = C1009c.f4242f;
                        c1009c = c1009c2;
                    } else {
                        AudioAttributes audioAttributes = c5055b.f23784a.f23783a;
                        audioAttributes.getClass();
                        int contentType = audioAttributes.getContentType();
                        audioAttributes.getClass();
                        int flags2 = audioAttributes.getFlags();
                        audioAttributes.getClass();
                        c1009c = new C1009c(contentType, flags2, audioAttributes.getUsage(), 1, 0);
                    }
                    if (playbackStateCompat3 != null) {
                        switch (playbackStateCompat3.f2270a) {
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                z16 = true;
                                break;
                            case 7:
                            case 8:
                            default:
                                z16 = false;
                                break;
                        }
                    } else {
                        z16 = false;
                    }
                    if (playbackStateCompat3 == null) {
                        c1032l1 = c1032l0;
                        i17 = 1;
                    } else {
                        try {
                            i18 = playbackStateCompat3.f2270a;
                            try {
                                switch (i18) {
                                    case 0:
                                    case 1:
                                    case 7:
                                    case 8:
                                        c1032l1 = c1032l0;
                                        i17 = 1;
                                        break;
                                    case 2:
                                        c1032l1 = c1032l0;
                                        long jM12034d3 = AbstractC4594n.m12034d(mediaMetadataCompat);
                                        i17 = (jM12034d3 != -9223372036854775807L && AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15) >= jM12034d3) ? 4 : 3;
                                        break;
                                    case 3:
                                        c1032l1 = c1032l0;
                                        break;
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 9:
                                    case 10:
                                    case 11:
                                        c1032l1 = c1032l0;
                                        i17 = 2;
                                        break;
                                    default:
                                        throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                                }
                            } catch (C4592m unused) {
                                AbstractC3927a.m11355f("MCImplLegacy", "Received invalid playback state " + playbackStateCompat3.f2270a + " from package " + packageName + ". Keeping the previous state.");
                                i17 = ((C4599p0) r7.f523b).f22664y;
                            }
                        } catch (C4592m unused2) {
                            c1032l1 = c1032l0;
                        }
                    }
                    i19 = i17;
                    if (playbackStateCompat3 == null && playbackStateCompat3.f2270a == 3) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (c5068o2 == null) {
                        c1021gM1056b = C1021g.f4466e;
                    } else {
                        if (c5068o2.f23804a == 2) {
                            i21 = 1;
                        } else {
                            i21 = 0;
                        }
                        C0371k c0371k = new C0371k(i21);
                        c0371k.f1677d = c5068o2.f23807d;
                        if (i21 == 0 || volumeControlId == null) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        AbstractC3927a.m11352c(z18);
                        c0371k.f1678e = volumeControlId;
                        c1021gM1056b = c0371k.m1056b();
                    }
                    c1021g = c1021gM1056b;
                    if (c5068o2 == null) {
                        i22 = 0;
                    } else {
                        i22 = c5068o2.f23808e;
                    }
                    if (c5068o2 == null && c5068o2.f23808e == 0) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    C4599p0 c4599p3 = (C4599p0) c0179d4.f523b;
                    long j22 = c4599p3.f22635A;
                    long j23 = c4599p3.f22636B;
                    long j24 = c4599p3.f22637C;
                    Bundle bundle4 = (Bundle) c4581g0.f22558H;
                    i23 = i15;
                    if (i23 >= c4603r3.mo2591g()) {
                        c1010c1 = null;
                    } else {
                        c1010c1 = c4603r3.m12054i(i23).f22666a;
                    }
                    if (z15) {
                        i24 = 0;
                    } else {
                        i24 = -1;
                    }
                    if (z15) {
                        i25 = 0;
                    } else {
                        i25 = -1;
                    }
                    C4613w0 c4613w0 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c3, jM12033c3, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a2, iMax, jM12031a3, -9223372036854775807L, jM12034d, jM12031a2);
                    C1036n0 c1036n0 = C4613w0.f22728k;
                    C1032l0 c1032l4 = c1032l1;
                    i26 = i13;
                    c4599p0 = new C4599p0(c1030k0M12040j2, 0, c4613w0, c1036n0, c1036n0, 0, c1032l4, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j22, j23, j24, C1017e1.f4372b, C1011c1.f4266C);
                    c1032l2 = c1032l4;
                    z21 = z17;
                    c1034m2 = c1034m1;
                    c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle4, c4611v0);
                    c4581g1 = c4614x.f22760k;
                    c0179d2 = c4614x.f22762m;
                    j14 = c4604s.f22677e;
                    zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                    boolean zM2600h2 = c4603r3.m2600h();
                    if (zM2600h || !zM2600h2) {
                        if (zM2600h || zM2600h2) {
                            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                            if (c1010c0M12049c == null) {
                                throw new IllegalStateException();
                            }
                            c4601q1 = c4603r3.f22672f;
                            if (c4601q1 == null && c1010c0M12049c.equals(c4601q1.f22666a)) {
                                c1032l3 = c1032l2;
                                z22 = z14;
                            } else {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                                if (!z23) {
                                    num2 = 4;
                                    num = 3;
                                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                                    if (jM12033c2 == 0 || i26 != 1) {
                                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                                            num2 = 5;
                                        } else {
                                            num2 = null;
                                        }
                                        num3 = null;
                                    } else {
                                        num2 = 0;
                                        num3 = null;
                                    }
                                    num = num3;
                                } else {
                                    num = 1;
                                }
                            }
                            z23 = true;
                            if (!z23) {
                                num2 = 4;
                                num = 3;
                            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                                if (jM12033c2 == 0) {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                } else {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                }
                                num = num3;
                            } else {
                                num = 1;
                            }
                        } else {
                            c1032l3 = c1032l2;
                            z22 = z14;
                            num = 3;
                        }
                        num2 = 0;
                    } else {
                        c1032l3 = c1032l2;
                        z22 = z14;
                        num = null;
                        num2 = null;
                    }
                    Pair pairCreate = Pair.create(num2, num);
                    num4 = (Integer) pairCreate.first;
                    num5 = (Integer) pairCreate.second;
                    c4581g2 = c4614x.f22760k;
                    c0179d3 = c4614x.f22762m;
                    if (c4581g2 != c4581g0) {
                        c4614x.f22760k = new C4581g0(c4581g0);
                    }
                    c4614x.f22761l = c4614x.f22760k;
                    c4614x.f22762m = c0179d;
                    if (z9) {
                        c4604s.m12055a();
                        if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                            return;
                        }
                        if (Looper.myLooper() == handler.getLooper()) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        AbstractC3927a.m11354e(z32);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                        return;
                    }
                    c4599p1 = (C4599p0) c0179d3.f523b;
                    AbstractC1054w0 abstractC1054w0 = c4599p1.f22649j;
                    c4611v1 = (C4611v0) c0179d.f527f;
                    zEquals = abstractC1054w0.equals(c4603r3);
                    c3929c = c4614x.f22753d;
                    if (zEquals) {
                        i28 = 3;
                        z24 = false;
                    } else {
                        i28 = 3;
                        z24 = false;
                        c3929c.m11362d(0, new C4193a(i28));
                    }
                    charSequence = (CharSequence) c4581g2.f22565s;
                    int i46 = AbstractC3933g.f20530a;
                    if (!Objects.equals(charSequence, charSequence2)) {
                        c3929c.m11362d(15, new C4193a(i28));
                    }
                    if (num4 != null) {
                        c3929c.m11362d(11, new C4193a(i28));
                    }
                    if (num5 != null) {
                        C4193a c4193a = new C4193a(i28);
                        z25 = true;
                        c3929c.m11362d(1, c4193a);
                    } else {
                        z25 = true;
                    }
                    playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                    if (playbackStateCompat != null) {
                        i29 = 7;
                        if (playbackStateCompat.f2270a == 7) {
                            z26 = z25;
                        }
                        if (playbackStateCompat3 == null && playbackStateCompat3.f2270a == i29) {
                            z27 = z25;
                        } else {
                            z27 = z24;
                        }
                        if (z26 || !z27 ? z26 != z27 : !(playbackStateCompat.f2275f == playbackStateCompat3.f2275f && TextUtils.equals(playbackStateCompat.f2276s, playbackStateCompat3.f2276s))) {
                            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                            i31 = 3;
                            c3929c.m11362d(10, new C4193a(i31));
                            if (c1030k0M12040j != null) {
                                c3929c.m11362d(10, new C4193a(i31));
                            }
                        } else {
                            i31 = 3;
                        }
                        if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                            c3929c.m11362d(14, new C4193a(i31));
                        }
                        if (c4599p1.f22664y != i19) {
                            c3929c.m11362d(4, new C4193a(i31));
                        }
                        if (c4599p1.f22659t != z16) {
                            c3929c.m11362d(5, new C4193a(i31));
                        }
                        if (c4599p1.f22661v != z21) {
                            c3929c.m11362d(7, new C4193a(i31));
                        }
                        if (!c4599p1.f22646g.equals(c1032l3)) {
                            c3929c.m11362d(12, new C4193a(i31));
                        }
                        if (c4599p1.f22647h != i26) {
                            c3929c.m11362d(8, new C4193a(i31));
                        }
                        if (c4599p1.f22648i != z22) {
                            c3929c.m11362d(9, new C4193a(i31));
                        }
                        if (!c4599p1.f22654o.equals(c1009c)) {
                            c3929c.m11362d(20, new C4193a(i31));
                        }
                        if (!c4599p1.f22656q.equals(c1021g)) {
                            c3929c.m11362d(29, new C4193a(i31));
                        }
                        if (c4599p1.f22657r == i22 || c4599p1.f22658s != z19) {
                            i32 = 3;
                            c3929c.m11362d(30, new C4193a(i32));
                        } else {
                            i32 = 3;
                        }
                        if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                            c3929c.m11362d(13, new C4193a(i32));
                        }
                        if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z31 = z25;
                            } else {
                                z31 = z24;
                            }
                            AbstractC3927a.m11354e(z31);
                            interfaceC4600q.getClass();
                        }
                        if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z29 = z25;
                            } else {
                                z29 = z24;
                            }
                            AbstractC3927a.m11354e(z29);
                            interfaceC4600q.getClass();
                            InterfaceC4600q.m12051b();
                        }
                        if (c4611v1 != null) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z28 = z25;
                            } else {
                                z28 = z24;
                            }
                            AbstractC3927a.m11354e(z28);
                            interfaceC4600q.getClass();
                        }
                        c3929c.m11361c();
                    }
                    i29 = 7;
                    z26 = z24;
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                c1034m1 = c1034m0;
                if (playbackStateCompat3 == null) {
                    c1032l0 = C1032l0.f4532c;
                } else {
                    c1032l0 = new C1032l0(playbackStateCompat3.f2273d);
                }
                if (c5068o2 == null) {
                    AudioAttributes audioAttributes2 = c5055b.f23784a.f23783a;
                    audioAttributes2.getClass();
                    int contentType2 = audioAttributes2.getContentType();
                    audioAttributes2.getClass();
                    int flags3 = audioAttributes2.getFlags();
                    audioAttributes2.getClass();
                    c1009c = new C1009c(contentType2, flags3, audioAttributes2.getUsage(), 1, 0);
                    if (playbackStateCompat3 != null) {
                        switch (playbackStateCompat3.f2270a) {
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                z16 = true;
                                break;
                            case 7:
                            case 8:
                            default:
                                z16 = false;
                                break;
                        }
                    } else {
                        z16 = false;
                    }
                    if (playbackStateCompat3 == null) {
                        c1032l1 = c1032l0;
                        i17 = 1;
                    } else {
                        i18 = playbackStateCompat3.f2270a;
                        switch (i18) {
                            case 0:
                            case 1:
                            case 7:
                            case 8:
                                c1032l1 = c1032l0;
                                i17 = 1;
                                break;
                            case 2:
                                c1032l1 = c1032l0;
                                long jM12034d4 = AbstractC4594n.m12034d(mediaMetadataCompat);
                                if (jM12034d4 != -9223372036854775807L) {
                                }
                                break;
                            case 3:
                                c1032l1 = c1032l0;
                                break;
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                c1032l1 = c1032l0;
                                i17 = 2;
                                break;
                            default:
                                throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                        }
                    }
                    i19 = i17;
                    if (playbackStateCompat3 == null) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    if (c5068o2 == null) {
                        c1021gM1056b = C1021g.f4466e;
                    } else {
                        if (c5068o2.f23804a == 2) {
                            i21 = 1;
                        } else {
                            i21 = 0;
                        }
                        C0371k c0371k2 = new C0371k(i21);
                        c0371k2.f1677d = c5068o2.f23807d;
                        if (i21 == 0) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        AbstractC3927a.m11352c(z18);
                        c0371k2.f1678e = volumeControlId;
                        c1021gM1056b = c0371k2.m1056b();
                    }
                    c1021g = c1021gM1056b;
                    if (c5068o2 == null) {
                        i22 = 0;
                    } else {
                        i22 = c5068o2.f23808e;
                    }
                    if (c5068o2 == null) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    C4599p0 c4599p4 = (C4599p0) c0179d4.f523b;
                    long j25 = c4599p4.f22635A;
                    long j26 = c4599p4.f22636B;
                    long j27 = c4599p4.f22637C;
                    Bundle bundle5 = (Bundle) c4581g0.f22558H;
                    i23 = i15;
                    if (i23 >= c4603r3.mo2591g()) {
                        c1010c1 = null;
                    } else {
                        c1010c1 = c4603r3.m12054i(i23).f22666a;
                    }
                    if (z15) {
                        i24 = 0;
                    } else {
                        i24 = -1;
                    }
                    if (z15) {
                        i25 = 0;
                    } else {
                        i25 = -1;
                    }
                    C4613w0 c4613w1 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c3, jM12033c3, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a2, iMax, jM12031a3, -9223372036854775807L, jM12034d, jM12031a2);
                    C1036n0 c1036n1 = C4613w0.f22728k;
                    C1032l0 c1032l5 = c1032l1;
                    i26 = i13;
                    c4599p0 = new C4599p0(c1030k0M12040j2, 0, c4613w1, c1036n1, c1036n1, 0, c1032l5, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j25, j26, j27, C1017e1.f4372b, C1011c1.f4266C);
                    c1032l2 = c1032l5;
                    z21 = z17;
                    c1034m2 = c1034m1;
                    c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle5, c4611v0);
                    c4581g1 = c4614x.f22760k;
                    c0179d2 = c4614x.f22762m;
                    j14 = c4604s.f22677e;
                    zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                    boolean zM2600h3 = c4603r3.m2600h();
                    if (zM2600h) {
                        if (zM2600h) {
                            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                            if (c1010c0M12049c == null) {
                                throw new IllegalStateException();
                            }
                            c4601q1 = c4603r3.f22672f;
                            if (c4601q1 == null) {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    } else {
                                        z23 = true;
                                    }
                                }
                            } else {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            }
                            if (!z23) {
                                num2 = 4;
                                num = 3;
                            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                                if (jM12033c2 == 0) {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                } else {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                }
                                num = num3;
                            } else {
                                num = 1;
                                num2 = 0;
                            }
                        } else {
                            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                            if (c1010c0M12049c == null) {
                                throw new IllegalStateException();
                            }
                            c4601q1 = c4603r3.f22672f;
                            if (c4601q1 == null) {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            } else {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            }
                            if (!z23) {
                                num2 = 4;
                                num = 3;
                            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                                if (jM12033c2 == 0) {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                } else {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                }
                                num = num3;
                            } else {
                                num = 1;
                                num2 = 0;
                            }
                        }
                    } else if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                    Pair pairCreate2 = Pair.create(num2, num);
                    num4 = (Integer) pairCreate2.first;
                    num5 = (Integer) pairCreate2.second;
                    c4581g2 = c4614x.f22760k;
                    c0179d3 = c4614x.f22762m;
                    if (c4581g2 != c4581g0) {
                        c4614x.f22760k = new C4581g0(c4581g0);
                    }
                    c4614x.f22761l = c4614x.f22760k;
                    c4614x.f22762m = c0179d;
                    if (z9) {
                        c4604s.m12055a();
                        if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z32 = true;
                            } else {
                                z32 = false;
                            }
                            AbstractC3927a.m11354e(z32);
                            interfaceC4600q.getClass();
                            InterfaceC4600q.m12051b();
                            return;
                        }
                        return;
                    }
                    c4599p1 = (C4599p0) c0179d3.f523b;
                    AbstractC1054w0 abstractC1054w1 = c4599p1.f22649j;
                    c4611v1 = (C4611v0) c0179d.f527f;
                    zEquals = abstractC1054w1.equals(c4603r3);
                    c3929c = c4614x.f22753d;
                    if (zEquals) {
                        i28 = 3;
                        z24 = false;
                        c3929c.m11362d(0, new C4193a(i28));
                    } else {
                        i28 = 3;
                        z24 = false;
                    }
                    charSequence = (CharSequence) c4581g2.f22565s;
                    int i47 = AbstractC3933g.f20530a;
                    if (!Objects.equals(charSequence, charSequence2)) {
                        c3929c.m11362d(15, new C4193a(i28));
                    }
                    if (num4 != null) {
                        c3929c.m11362d(11, new C4193a(i28));
                    }
                    if (num5 != null) {
                        C4193a c4193a2 = new C4193a(i28);
                        z25 = true;
                        c3929c.m11362d(1, c4193a2);
                    } else {
                        z25 = true;
                    }
                    playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                    if (playbackStateCompat != null) {
                        i29 = 7;
                        if (playbackStateCompat.f2270a == 7) {
                            z26 = z25;
                        }
                        if (playbackStateCompat3 == null) {
                            z27 = z24;
                        } else {
                            z27 = z24;
                        }
                        if (z26) {
                            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                            i31 = 3;
                            c3929c.m11362d(10, new C4193a(i31));
                            if (c1030k0M12040j != null) {
                                c3929c.m11362d(10, new C4193a(i31));
                            }
                        } else {
                            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                            i31 = 3;
                            c3929c.m11362d(10, new C4193a(i31));
                            if (c1030k0M12040j != null) {
                                c3929c.m11362d(10, new C4193a(i31));
                            }
                        }
                        if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                            c3929c.m11362d(14, new C4193a(i31));
                        }
                        if (c4599p1.f22664y != i19) {
                            c3929c.m11362d(4, new C4193a(i31));
                        }
                        if (c4599p1.f22659t != z16) {
                            c3929c.m11362d(5, new C4193a(i31));
                        }
                        if (c4599p1.f22661v != z21) {
                            c3929c.m11362d(7, new C4193a(i31));
                        }
                        if (!c4599p1.f22646g.equals(c1032l3)) {
                            c3929c.m11362d(12, new C4193a(i31));
                        }
                        if (c4599p1.f22647h != i26) {
                            c3929c.m11362d(8, new C4193a(i31));
                        }
                        if (c4599p1.f22648i != z22) {
                            c3929c.m11362d(9, new C4193a(i31));
                        }
                        if (!c4599p1.f22654o.equals(c1009c)) {
                            c3929c.m11362d(20, new C4193a(i31));
                        }
                        if (!c4599p1.f22656q.equals(c1021g)) {
                            c3929c.m11362d(29, new C4193a(i31));
                        }
                        if (c4599p1.f22657r == i22) {
                            i32 = 3;
                            c3929c.m11362d(30, new C4193a(i32));
                        } else {
                            i32 = 3;
                            c3929c.m11362d(30, new C4193a(i32));
                        }
                        if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                            c3929c.m11362d(13, new C4193a(i32));
                        }
                        if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z31 = z25;
                            } else {
                                z31 = z24;
                            }
                            AbstractC3927a.m11354e(z31);
                            interfaceC4600q.getClass();
                        }
                        if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z29 = z25;
                            } else {
                                z29 = z24;
                            }
                            AbstractC3927a.m11354e(z29);
                            interfaceC4600q.getClass();
                            InterfaceC4600q.m12051b();
                        }
                        if (c4611v1 != null) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z28 = z25;
                            } else {
                                z28 = z24;
                            }
                            AbstractC3927a.m11354e(z28);
                            interfaceC4600q.getClass();
                        }
                        c3929c.m11361c();
                    }
                    i29 = 7;
                    z26 = z24;
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                c1009c2 = C1009c.f4242f;
                c1009c = c1009c2;
                if (playbackStateCompat3 != null) {
                    switch (playbackStateCompat3.f2270a) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            z16 = true;
                            break;
                        case 7:
                        case 8:
                        default:
                            z16 = false;
                            break;
                    }
                } else {
                    z16 = false;
                }
                if (playbackStateCompat3 == null) {
                    c1032l1 = c1032l0;
                    i17 = 1;
                } else {
                    i18 = playbackStateCompat3.f2270a;
                    switch (i18) {
                        case 0:
                        case 1:
                        case 7:
                        case 8:
                            c1032l1 = c1032l0;
                            i17 = 1;
                            break;
                        case 2:
                            c1032l1 = c1032l0;
                            long jM12034d5 = AbstractC4594n.m12034d(mediaMetadataCompat);
                            if (jM12034d5 != -9223372036854775807L) {
                            }
                            break;
                        case 3:
                            c1032l1 = c1032l0;
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            c1032l1 = c1032l0;
                            i17 = 2;
                            break;
                        default:
                            throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                    }
                }
                i19 = i17;
                if (playbackStateCompat3 == null) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (c5068o2 == null) {
                    c1021gM1056b = C1021g.f4466e;
                } else {
                    if (c5068o2.f23804a == 2) {
                        i21 = 1;
                    } else {
                        i21 = 0;
                    }
                    C0371k c0371k3 = new C0371k(i21);
                    c0371k3.f1677d = c5068o2.f23807d;
                    if (i21 == 0) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    AbstractC3927a.m11352c(z18);
                    c0371k3.f1678e = volumeControlId;
                    c1021gM1056b = c0371k3.m1056b();
                }
                c1021g = c1021gM1056b;
                if (c5068o2 == null) {
                    i22 = 0;
                } else {
                    i22 = c5068o2.f23808e;
                }
                if (c5068o2 == null) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                C4599p0 c4599p5 = (C4599p0) c0179d4.f523b;
                long j28 = c4599p5.f22635A;
                long j29 = c4599p5.f22636B;
                long j210 = c4599p5.f22637C;
                Bundle bundle6 = (Bundle) c4581g0.f22558H;
                i23 = i15;
                if (i23 >= c4603r3.mo2591g()) {
                    c1010c1 = null;
                } else {
                    c1010c1 = c4603r3.m12054i(i23).f22666a;
                }
                if (z15) {
                    i24 = 0;
                } else {
                    i24 = -1;
                }
                if (z15) {
                    i25 = 0;
                } else {
                    i25 = -1;
                }
                C4613w0 c4613w2 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c3, jM12033c3, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a2, iMax, jM12031a3, -9223372036854775807L, jM12034d, jM12031a2);
                C1036n0 c1036n2 = C4613w0.f22728k;
                C1032l0 c1032l6 = c1032l1;
                i26 = i13;
                c4599p0 = new C4599p0(c1030k0M12040j2, 0, c4613w2, c1036n2, c1036n2, 0, c1032l6, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j28, j29, j210, C1017e1.f4372b, C1011c1.f4266C);
                c1032l2 = c1032l6;
                z21 = z17;
                c1034m2 = c1034m1;
                c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle6, c4611v0);
                c4581g1 = c4614x.f22760k;
                c0179d2 = c4614x.f22762m;
                j14 = c4604s.f22677e;
                zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                boolean zM2600h4 = c4603r3.m2600h();
                if (zM2600h) {
                    if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                } else if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
                Pair pairCreate3 = Pair.create(num2, num);
                num4 = (Integer) pairCreate3.first;
                num5 = (Integer) pairCreate3.second;
                c4581g2 = c4614x.f22760k;
                c0179d3 = c4614x.f22762m;
                if (c4581g2 != c4581g0) {
                    c4614x.f22760k = new C4581g0(c4581g0);
                }
                c4614x.f22761l = c4614x.f22760k;
                c4614x.f22762m = c0179d;
                if (z9) {
                    c4604s.m12055a();
                    if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        AbstractC3927a.m11354e(z32);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                        return;
                    }
                    return;
                }
                c4599p1 = (C4599p0) c0179d3.f523b;
                AbstractC1054w0 abstractC1054w2 = c4599p1.f22649j;
                c4611v1 = (C4611v0) c0179d.f527f;
                zEquals = abstractC1054w2.equals(c4603r3);
                c3929c = c4614x.f22753d;
                if (zEquals) {
                    i28 = 3;
                    z24 = false;
                    c3929c.m11362d(0, new C4193a(i28));
                } else {
                    i28 = 3;
                    z24 = false;
                }
                charSequence = (CharSequence) c4581g2.f22565s;
                int i48 = AbstractC3933g.f20530a;
                if (!Objects.equals(charSequence, charSequence2)) {
                    c3929c.m11362d(15, new C4193a(i28));
                }
                if (num4 != null) {
                    c3929c.m11362d(11, new C4193a(i28));
                }
                if (num5 != null) {
                    C4193a c4193a3 = new C4193a(i28);
                    z25 = true;
                    c3929c.m11362d(1, c4193a3);
                } else {
                    z25 = true;
                }
                playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                if (playbackStateCompat != null) {
                    i29 = 7;
                    if (playbackStateCompat.f2270a == 7) {
                        z26 = z25;
                    }
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                i29 = 7;
                z26 = z24;
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            c4611v0 = null;
            c4614x = this;
            long jM12033c4 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15);
            long jM12031a4 = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15);
            jM12031a = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15);
            long jM12034d6 = AbstractC4594n.m12034d(mediaMetadataCompat);
            iMax = jM12031a == -9223372036854775807L ? 0 : 0;
            long jM12031a5 = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15) - AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15);
            if (mediaMetadataCompat == null) {
                c1034m1 = c1034m0;
                if (mediaMetadataCompat.m1540b("android.media.metadata.ADVERTISEMENT") != 0) {
                }
                if (playbackStateCompat3 == null) {
                    c1032l0 = C1032l0.f4532c;
                } else {
                    c1032l0 = new C1032l0(playbackStateCompat3.f2273d);
                }
                if (c5068o2 == null) {
                    AudioAttributes audioAttributes3 = c5055b.f23784a.f23783a;
                    audioAttributes3.getClass();
                    int contentType3 = audioAttributes3.getContentType();
                    audioAttributes3.getClass();
                    int flags4 = audioAttributes3.getFlags();
                    audioAttributes3.getClass();
                    c1009c = new C1009c(contentType3, flags4, audioAttributes3.getUsage(), 1, 0);
                    if (playbackStateCompat3 != null) {
                        switch (playbackStateCompat3.f2270a) {
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                z16 = true;
                                break;
                            case 7:
                            case 8:
                            default:
                                z16 = false;
                                break;
                        }
                    } else {
                        z16 = false;
                    }
                    if (playbackStateCompat3 == null) {
                        c1032l1 = c1032l0;
                        i17 = 1;
                    } else {
                        i18 = playbackStateCompat3.f2270a;
                        switch (i18) {
                            case 0:
                            case 1:
                            case 7:
                            case 8:
                                c1032l1 = c1032l0;
                                i17 = 1;
                                break;
                            case 2:
                                c1032l1 = c1032l0;
                                long jM12034d7 = AbstractC4594n.m12034d(mediaMetadataCompat);
                                if (jM12034d7 != -9223372036854775807L) {
                                }
                                break;
                            case 3:
                                c1032l1 = c1032l0;
                                break;
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                c1032l1 = c1032l0;
                                i17 = 2;
                                break;
                            default:
                                throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                        }
                    }
                    i19 = i17;
                    if (playbackStateCompat3 == null) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    if (c5068o2 == null) {
                        c1021gM1056b = C1021g.f4466e;
                    } else {
                        if (c5068o2.f23804a == 2) {
                            i21 = 1;
                        } else {
                            i21 = 0;
                        }
                        C0371k c0371k4 = new C0371k(i21);
                        c0371k4.f1677d = c5068o2.f23807d;
                        if (i21 == 0) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        AbstractC3927a.m11352c(z18);
                        c0371k4.f1678e = volumeControlId;
                        c1021gM1056b = c0371k4.m1056b();
                    }
                    c1021g = c1021gM1056b;
                    if (c5068o2 == null) {
                        i22 = 0;
                    } else {
                        i22 = c5068o2.f23808e;
                    }
                    if (c5068o2 == null) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    C4599p0 c4599p6 = (C4599p0) c0179d4.f523b;
                    long j211 = c4599p6.f22635A;
                    long j212 = c4599p6.f22636B;
                    long j213 = c4599p6.f22637C;
                    Bundle bundle7 = (Bundle) c4581g0.f22558H;
                    i23 = i15;
                    if (i23 >= c4603r3.mo2591g()) {
                        c1010c1 = null;
                    } else {
                        c1010c1 = c4603r3.m12054i(i23).f22666a;
                    }
                    if (z15) {
                        i24 = 0;
                    } else {
                        i24 = -1;
                    }
                    if (z15) {
                        i25 = 0;
                    } else {
                        i25 = -1;
                    }
                    C4613w0 c4613w3 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c4, jM12033c4, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a4, iMax, jM12031a5, -9223372036854775807L, jM12034d, jM12031a4);
                    C1036n0 c1036n3 = C4613w0.f22728k;
                    C1032l0 c1032l7 = c1032l1;
                    i26 = i13;
                    c4599p0 = new C4599p0(c1030k0M12040j2, 0, c4613w3, c1036n3, c1036n3, 0, c1032l7, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j211, j212, j213, C1017e1.f4372b, C1011c1.f4266C);
                    c1032l2 = c1032l7;
                    z21 = z17;
                    c1034m2 = c1034m1;
                    c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle7, c4611v0);
                    c4581g1 = c4614x.f22760k;
                    c0179d2 = c4614x.f22762m;
                    j14 = c4604s.f22677e;
                    zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                    boolean zM2600h5 = c4603r3.m2600h();
                    if (zM2600h) {
                        if (zM2600h) {
                            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                            if (c1010c0M12049c == null) {
                                throw new IllegalStateException();
                            }
                            c4601q1 = c4603r3.f22672f;
                            if (c4601q1 == null) {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            } else {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            }
                            if (!z23) {
                                num2 = 4;
                                num = 3;
                            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                                if (jM12033c2 == 0) {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                } else {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                }
                                num = num3;
                            } else {
                                num = 1;
                                num2 = 0;
                            }
                        } else {
                            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                            if (c1010c0M12049c == null) {
                                throw new IllegalStateException();
                            }
                            c4601q1 = c4603r3.f22672f;
                            if (c4601q1 == null) {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            } else {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            }
                            if (!z23) {
                                num2 = 4;
                                num = 3;
                            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                                if (jM12033c2 == 0) {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                } else {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                }
                                num = num3;
                            } else {
                                num = 1;
                                num2 = 0;
                            }
                        }
                    } else if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                    Pair pairCreate4 = Pair.create(num2, num);
                    num4 = (Integer) pairCreate4.first;
                    num5 = (Integer) pairCreate4.second;
                    c4581g2 = c4614x.f22760k;
                    c0179d3 = c4614x.f22762m;
                    if (c4581g2 != c4581g0) {
                        c4614x.f22760k = new C4581g0(c4581g0);
                    }
                    c4614x.f22761l = c4614x.f22760k;
                    c4614x.f22762m = c0179d;
                    if (z9) {
                        c4604s.m12055a();
                        if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z32 = true;
                            } else {
                                z32 = false;
                            }
                            AbstractC3927a.m11354e(z32);
                            interfaceC4600q.getClass();
                            InterfaceC4600q.m12051b();
                            return;
                        }
                        return;
                    }
                    c4599p1 = (C4599p0) c0179d3.f523b;
                    AbstractC1054w0 abstractC1054w3 = c4599p1.f22649j;
                    c4611v1 = (C4611v0) c0179d.f527f;
                    zEquals = abstractC1054w3.equals(c4603r3);
                    c3929c = c4614x.f22753d;
                    if (zEquals) {
                        i28 = 3;
                        z24 = false;
                        c3929c.m11362d(0, new C4193a(i28));
                    } else {
                        i28 = 3;
                        z24 = false;
                    }
                    charSequence = (CharSequence) c4581g2.f22565s;
                    int i49 = AbstractC3933g.f20530a;
                    if (!Objects.equals(charSequence, charSequence2)) {
                        c3929c.m11362d(15, new C4193a(i28));
                    }
                    if (num4 != null) {
                        c3929c.m11362d(11, new C4193a(i28));
                    }
                    if (num5 != null) {
                        C4193a c4193a4 = new C4193a(i28);
                        z25 = true;
                        c3929c.m11362d(1, c4193a4);
                    } else {
                        z25 = true;
                    }
                    playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                    if (playbackStateCompat != null) {
                        i29 = 7;
                        if (playbackStateCompat.f2270a == 7) {
                            z26 = z25;
                        }
                        if (playbackStateCompat3 == null) {
                            z27 = z24;
                        } else {
                            z27 = z24;
                        }
                        if (z26) {
                            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                            i31 = 3;
                            c3929c.m11362d(10, new C4193a(i31));
                            if (c1030k0M12040j != null) {
                                c3929c.m11362d(10, new C4193a(i31));
                            }
                        } else {
                            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                            i31 = 3;
                            c3929c.m11362d(10, new C4193a(i31));
                            if (c1030k0M12040j != null) {
                                c3929c.m11362d(10, new C4193a(i31));
                            }
                        }
                        if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                            c3929c.m11362d(14, new C4193a(i31));
                        }
                        if (c4599p1.f22664y != i19) {
                            c3929c.m11362d(4, new C4193a(i31));
                        }
                        if (c4599p1.f22659t != z16) {
                            c3929c.m11362d(5, new C4193a(i31));
                        }
                        if (c4599p1.f22661v != z21) {
                            c3929c.m11362d(7, new C4193a(i31));
                        }
                        if (!c4599p1.f22646g.equals(c1032l3)) {
                            c3929c.m11362d(12, new C4193a(i31));
                        }
                        if (c4599p1.f22647h != i26) {
                            c3929c.m11362d(8, new C4193a(i31));
                        }
                        if (c4599p1.f22648i != z22) {
                            c3929c.m11362d(9, new C4193a(i31));
                        }
                        if (!c4599p1.f22654o.equals(c1009c)) {
                            c3929c.m11362d(20, new C4193a(i31));
                        }
                        if (!c4599p1.f22656q.equals(c1021g)) {
                            c3929c.m11362d(29, new C4193a(i31));
                        }
                        if (c4599p1.f22657r == i22) {
                            i32 = 3;
                            c3929c.m11362d(30, new C4193a(i32));
                        } else {
                            i32 = 3;
                            c3929c.m11362d(30, new C4193a(i32));
                        }
                        if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                            c3929c.m11362d(13, new C4193a(i32));
                        }
                        if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z31 = z25;
                            } else {
                                z31 = z24;
                            }
                            AbstractC3927a.m11354e(z31);
                            interfaceC4600q.getClass();
                        }
                        if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z29 = z25;
                            } else {
                                z29 = z24;
                            }
                            AbstractC3927a.m11354e(z29);
                            interfaceC4600q.getClass();
                            InterfaceC4600q.m12051b();
                        }
                        if (c4611v1 != null) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z28 = z25;
                            } else {
                                z28 = z24;
                            }
                            AbstractC3927a.m11354e(z28);
                            interfaceC4600q.getClass();
                        }
                        c3929c.m11361c();
                    }
                    i29 = 7;
                    z26 = z24;
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                c1009c2 = C1009c.f4242f;
                c1009c = c1009c2;
                if (playbackStateCompat3 != null) {
                    switch (playbackStateCompat3.f2270a) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            z16 = true;
                            break;
                        case 7:
                        case 8:
                        default:
                            z16 = false;
                            break;
                    }
                } else {
                    z16 = false;
                }
                if (playbackStateCompat3 == null) {
                    c1032l1 = c1032l0;
                    i17 = 1;
                } else {
                    i18 = playbackStateCompat3.f2270a;
                    switch (i18) {
                        case 0:
                        case 1:
                        case 7:
                        case 8:
                            c1032l1 = c1032l0;
                            i17 = 1;
                            break;
                        case 2:
                            c1032l1 = c1032l0;
                            long jM12034d8 = AbstractC4594n.m12034d(mediaMetadataCompat);
                            if (jM12034d8 != -9223372036854775807L) {
                            }
                            break;
                        case 3:
                            c1032l1 = c1032l0;
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            c1032l1 = c1032l0;
                            i17 = 2;
                            break;
                        default:
                            throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                    }
                }
                i19 = i17;
                if (playbackStateCompat3 == null) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (c5068o2 == null) {
                    c1021gM1056b = C1021g.f4466e;
                } else {
                    if (c5068o2.f23804a == 2) {
                        i21 = 1;
                    } else {
                        i21 = 0;
                    }
                    C0371k c0371k5 = new C0371k(i21);
                    c0371k5.f1677d = c5068o2.f23807d;
                    if (i21 == 0) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    AbstractC3927a.m11352c(z18);
                    c0371k5.f1678e = volumeControlId;
                    c1021gM1056b = c0371k5.m1056b();
                }
                c1021g = c1021gM1056b;
                if (c5068o2 == null) {
                    i22 = 0;
                } else {
                    i22 = c5068o2.f23808e;
                }
                if (c5068o2 == null) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                C4599p0 c4599p7 = (C4599p0) c0179d4.f523b;
                long j214 = c4599p7.f22635A;
                long j215 = c4599p7.f22636B;
                long j216 = c4599p7.f22637C;
                Bundle bundle8 = (Bundle) c4581g0.f22558H;
                i23 = i15;
                if (i23 >= c4603r3.mo2591g()) {
                    c1010c1 = null;
                } else {
                    c1010c1 = c4603r3.m12054i(i23).f22666a;
                }
                if (z15) {
                    i24 = 0;
                } else {
                    i24 = -1;
                }
                if (z15) {
                    i25 = 0;
                } else {
                    i25 = -1;
                }
                C4613w0 c4613w4 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c4, jM12033c4, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a4, iMax, jM12031a5, -9223372036854775807L, jM12034d, jM12031a4);
                C1036n0 c1036n4 = C4613w0.f22728k;
                C1032l0 c1032l8 = c1032l1;
                i26 = i13;
                c4599p0 = new C4599p0(c1030k0M12040j2, 0, c4613w4, c1036n4, c1036n4, 0, c1032l8, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j214, j215, j216, C1017e1.f4372b, C1011c1.f4266C);
                c1032l2 = c1032l8;
                z21 = z17;
                c1034m2 = c1034m1;
                c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle8, c4611v0);
                c4581g1 = c4614x.f22760k;
                c0179d2 = c4614x.f22762m;
                j14 = c4604s.f22677e;
                zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                boolean zM2600h6 = c4603r3.m2600h();
                if (zM2600h) {
                    if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                } else if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
                Pair pairCreate5 = Pair.create(num2, num);
                num4 = (Integer) pairCreate5.first;
                num5 = (Integer) pairCreate5.second;
                c4581g2 = c4614x.f22760k;
                c0179d3 = c4614x.f22762m;
                if (c4581g2 != c4581g0) {
                    c4614x.f22760k = new C4581g0(c4581g0);
                }
                c4614x.f22761l = c4614x.f22760k;
                c4614x.f22762m = c0179d;
                if (z9) {
                    c4604s.m12055a();
                    if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        AbstractC3927a.m11354e(z32);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                        return;
                    }
                    return;
                }
                c4599p1 = (C4599p0) c0179d3.f523b;
                AbstractC1054w0 abstractC1054w4 = c4599p1.f22649j;
                c4611v1 = (C4611v0) c0179d.f527f;
                zEquals = abstractC1054w4.equals(c4603r3);
                c3929c = c4614x.f22753d;
                if (zEquals) {
                    i28 = 3;
                    z24 = false;
                    c3929c.m11362d(0, new C4193a(i28));
                } else {
                    i28 = 3;
                    z24 = false;
                }
                charSequence = (CharSequence) c4581g2.f22565s;
                int i410 = AbstractC3933g.f20530a;
                if (!Objects.equals(charSequence, charSequence2)) {
                    c3929c.m11362d(15, new C4193a(i28));
                }
                if (num4 != null) {
                    c3929c.m11362d(11, new C4193a(i28));
                }
                if (num5 != null) {
                    C4193a c4193a5 = new C4193a(i28);
                    z25 = true;
                    c3929c.m11362d(1, c4193a5);
                } else {
                    z25 = true;
                }
                playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                if (playbackStateCompat != null) {
                    i29 = 7;
                    if (playbackStateCompat.f2270a == 7) {
                        z26 = z25;
                    }
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                i29 = 7;
                z26 = z24;
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            c1034m1 = c1034m0;
            if (playbackStateCompat3 == null) {
                c1032l0 = C1032l0.f4532c;
            } else {
                c1032l0 = new C1032l0(playbackStateCompat3.f2273d);
            }
            if (c5068o2 == null) {
                AudioAttributes audioAttributes4 = c5055b.f23784a.f23783a;
                audioAttributes4.getClass();
                int contentType4 = audioAttributes4.getContentType();
                audioAttributes4.getClass();
                int flags5 = audioAttributes4.getFlags();
                audioAttributes4.getClass();
                c1009c = new C1009c(contentType4, flags5, audioAttributes4.getUsage(), 1, 0);
                if (playbackStateCompat3 != null) {
                    switch (playbackStateCompat3.f2270a) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            z16 = true;
                            break;
                        case 7:
                        case 8:
                        default:
                            z16 = false;
                            break;
                    }
                } else {
                    z16 = false;
                }
                if (playbackStateCompat3 == null) {
                    c1032l1 = c1032l0;
                    i17 = 1;
                } else {
                    i18 = playbackStateCompat3.f2270a;
                    switch (i18) {
                        case 0:
                        case 1:
                        case 7:
                        case 8:
                            c1032l1 = c1032l0;
                            i17 = 1;
                            break;
                        case 2:
                            c1032l1 = c1032l0;
                            long jM12034d9 = AbstractC4594n.m12034d(mediaMetadataCompat);
                            if (jM12034d9 != -9223372036854775807L) {
                            }
                            break;
                        case 3:
                            c1032l1 = c1032l0;
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            c1032l1 = c1032l0;
                            i17 = 2;
                            break;
                        default:
                            throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                    }
                }
                i19 = i17;
                if (playbackStateCompat3 == null) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (c5068o2 == null) {
                    c1021gM1056b = C1021g.f4466e;
                } else {
                    if (c5068o2.f23804a == 2) {
                        i21 = 1;
                    } else {
                        i21 = 0;
                    }
                    C0371k c0371k6 = new C0371k(i21);
                    c0371k6.f1677d = c5068o2.f23807d;
                    if (i21 == 0) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    AbstractC3927a.m11352c(z18);
                    c0371k6.f1678e = volumeControlId;
                    c1021gM1056b = c0371k6.m1056b();
                }
                c1021g = c1021gM1056b;
                if (c5068o2 == null) {
                    i22 = 0;
                } else {
                    i22 = c5068o2.f23808e;
                }
                if (c5068o2 == null) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                C4599p0 c4599p8 = (C4599p0) c0179d4.f523b;
                long j217 = c4599p8.f22635A;
                long j218 = c4599p8.f22636B;
                long j219 = c4599p8.f22637C;
                Bundle bundle9 = (Bundle) c4581g0.f22558H;
                i23 = i15;
                if (i23 >= c4603r3.mo2591g()) {
                    c1010c1 = null;
                } else {
                    c1010c1 = c4603r3.m12054i(i23).f22666a;
                }
                if (z15) {
                    i24 = 0;
                } else {
                    i24 = -1;
                }
                if (z15) {
                    i25 = 0;
                } else {
                    i25 = -1;
                }
                C4613w0 c4613w5 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c4, jM12033c4, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a4, iMax, jM12031a5, -9223372036854775807L, jM12034d, jM12031a4);
                C1036n0 c1036n5 = C4613w0.f22728k;
                C1032l0 c1032l9 = c1032l1;
                i26 = i13;
                c4599p0 = new C4599p0(c1030k0M12040j2, 0, c4613w5, c1036n5, c1036n5, 0, c1032l9, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j217, j218, j219, C1017e1.f4372b, C1011c1.f4266C);
                c1032l2 = c1032l9;
                z21 = z17;
                c1034m2 = c1034m1;
                c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle9, c4611v0);
                c4581g1 = c4614x.f22760k;
                c0179d2 = c4614x.f22762m;
                j14 = c4604s.f22677e;
                zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                boolean zM2600h7 = c4603r3.m2600h();
                if (zM2600h) {
                    if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                } else if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
                Pair pairCreate6 = Pair.create(num2, num);
                num4 = (Integer) pairCreate6.first;
                num5 = (Integer) pairCreate6.second;
                c4581g2 = c4614x.f22760k;
                c0179d3 = c4614x.f22762m;
                if (c4581g2 != c4581g0) {
                    c4614x.f22760k = new C4581g0(c4581g0);
                }
                c4614x.f22761l = c4614x.f22760k;
                c4614x.f22762m = c0179d;
                if (z9) {
                    c4604s.m12055a();
                    if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        AbstractC3927a.m11354e(z32);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                        return;
                    }
                    return;
                }
                c4599p1 = (C4599p0) c0179d3.f523b;
                AbstractC1054w0 abstractC1054w5 = c4599p1.f22649j;
                c4611v1 = (C4611v0) c0179d.f527f;
                zEquals = abstractC1054w5.equals(c4603r3);
                c3929c = c4614x.f22753d;
                if (zEquals) {
                    i28 = 3;
                    z24 = false;
                    c3929c.m11362d(0, new C4193a(i28));
                } else {
                    i28 = 3;
                    z24 = false;
                }
                charSequence = (CharSequence) c4581g2.f22565s;
                int i411 = AbstractC3933g.f20530a;
                if (!Objects.equals(charSequence, charSequence2)) {
                    c3929c.m11362d(15, new C4193a(i28));
                }
                if (num4 != null) {
                    c3929c.m11362d(11, new C4193a(i28));
                }
                if (num5 != null) {
                    C4193a c4193a6 = new C4193a(i28);
                    z25 = true;
                    c3929c.m11362d(1, c4193a6);
                } else {
                    z25 = true;
                }
                playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                if (playbackStateCompat != null) {
                    i29 = 7;
                    if (playbackStateCompat.f2270a == 7) {
                        z26 = z25;
                    }
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                i29 = 7;
                z26 = z24;
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            c1009c2 = C1009c.f4242f;
            c1009c = c1009c2;
            if (playbackStateCompat3 != null) {
                switch (playbackStateCompat3.f2270a) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        z16 = true;
                        break;
                    case 7:
                    case 8:
                    default:
                        z16 = false;
                        break;
                }
            } else {
                z16 = false;
            }
            if (playbackStateCompat3 == null) {
                c1032l1 = c1032l0;
                i17 = 1;
            } else {
                i18 = playbackStateCompat3.f2270a;
                switch (i18) {
                    case 0:
                    case 1:
                    case 7:
                    case 8:
                        c1032l1 = c1032l0;
                        i17 = 1;
                        break;
                    case 2:
                        c1032l1 = c1032l0;
                        long jM12034d10 = AbstractC4594n.m12034d(mediaMetadataCompat);
                        if (jM12034d10 != -9223372036854775807L) {
                        }
                        break;
                    case 3:
                        c1032l1 = c1032l0;
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        c1032l1 = c1032l0;
                        i17 = 2;
                        break;
                    default:
                        throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                }
            }
            i19 = i17;
            if (playbackStateCompat3 == null) {
                z17 = false;
            } else {
                z17 = true;
            }
            if (c5068o2 == null) {
                c1021gM1056b = C1021g.f4466e;
            } else {
                if (c5068o2.f23804a == 2) {
                    i21 = 1;
                } else {
                    i21 = 0;
                }
                C0371k c0371k7 = new C0371k(i21);
                c0371k7.f1677d = c5068o2.f23807d;
                if (i21 == 0) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                AbstractC3927a.m11352c(z18);
                c0371k7.f1678e = volumeControlId;
                c1021gM1056b = c0371k7.m1056b();
            }
            c1021g = c1021gM1056b;
            if (c5068o2 == null) {
                i22 = 0;
            } else {
                i22 = c5068o2.f23808e;
            }
            if (c5068o2 == null) {
                z19 = false;
            } else {
                z19 = true;
            }
            C4599p0 c4599p9 = (C4599p0) c0179d4.f523b;
            long j2110 = c4599p9.f22635A;
            long j2111 = c4599p9.f22636B;
            long j2112 = c4599p9.f22637C;
            Bundle bundle10 = (Bundle) c4581g0.f22558H;
            i23 = i15;
            if (i23 >= c4603r3.mo2591g()) {
                c1010c1 = null;
            } else {
                c1010c1 = c4603r3.m12054i(i23).f22666a;
            }
            if (z15) {
                i24 = 0;
            } else {
                i24 = -1;
            }
            if (z15) {
                i25 = 0;
            } else {
                i25 = -1;
            }
            C4613w0 c4613w6 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c4, jM12033c4, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a4, iMax, jM12031a5, -9223372036854775807L, jM12034d, jM12031a4);
            C1036n0 c1036n6 = C4613w0.f22728k;
            C1032l0 c1032l10 = c1032l1;
            i26 = i13;
            c4599p0 = new C4599p0(c1030k0M12040j2, 0, c4613w6, c1036n6, c1036n6, 0, c1032l10, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j2110, j2111, j2112, C1017e1.f4372b, C1011c1.f4266C);
            c1032l2 = c1032l10;
            z21 = z17;
            c1034m2 = c1034m1;
            c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle10, c4611v0);
            c4581g1 = c4614x.f22760k;
            c0179d2 = c4614x.f22762m;
            j14 = c4604s.f22677e;
            zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
            boolean zM2600h8 = c4603r3.m2600h();
            if (zM2600h) {
                if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
            } else if (zM2600h) {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            } else {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            }
            Pair pairCreate7 = Pair.create(num2, num);
            num4 = (Integer) pairCreate7.first;
            num5 = (Integer) pairCreate7.second;
            c4581g2 = c4614x.f22760k;
            c0179d3 = c4614x.f22762m;
            if (c4581g2 != c4581g0) {
                c4614x.f22760k = new C4581g0(c4581g0);
            }
            c4614x.f22761l = c4614x.f22760k;
            c4614x.f22762m = c0179d;
            if (z9) {
                c4604s.m12055a();
                if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z32 = true;
                    } else {
                        z32 = false;
                    }
                    AbstractC3927a.m11354e(z32);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                    return;
                }
                return;
            }
            c4599p1 = (C4599p0) c0179d3.f523b;
            AbstractC1054w0 abstractC1054w6 = c4599p1.f22649j;
            c4611v1 = (C4611v0) c0179d.f527f;
            zEquals = abstractC1054w6.equals(c4603r3);
            c3929c = c4614x.f22753d;
            if (zEquals) {
                i28 = 3;
                z24 = false;
                c3929c.m11362d(0, new C4193a(i28));
            } else {
                i28 = 3;
                z24 = false;
            }
            charSequence = (CharSequence) c4581g2.f22565s;
            int i412 = AbstractC3933g.f20530a;
            if (!Objects.equals(charSequence, charSequence2)) {
                c3929c.m11362d(15, new C4193a(i28));
            }
            if (num4 != null) {
                c3929c.m11362d(11, new C4193a(i28));
            }
            if (num5 != null) {
                C4193a c4193a7 = new C4193a(i28);
                z25 = true;
                c3929c.m11362d(1, c4193a7);
            } else {
                z25 = true;
            }
            playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
            if (playbackStateCompat != null) {
                i29 = 7;
                if (playbackStateCompat.f2270a == 7) {
                    z26 = z25;
                }
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            i29 = 7;
            z26 = z24;
            if (playbackStateCompat3 == null) {
                z27 = z24;
            } else {
                z27 = z24;
            }
            if (z26) {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            } else {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            }
            if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                c3929c.m11362d(14, new C4193a(i31));
            }
            if (c4599p1.f22664y != i19) {
                c3929c.m11362d(4, new C4193a(i31));
            }
            if (c4599p1.f22659t != z16) {
                c3929c.m11362d(5, new C4193a(i31));
            }
            if (c4599p1.f22661v != z21) {
                c3929c.m11362d(7, new C4193a(i31));
            }
            if (!c4599p1.f22646g.equals(c1032l3)) {
                c3929c.m11362d(12, new C4193a(i31));
            }
            if (c4599p1.f22647h != i26) {
                c3929c.m11362d(8, new C4193a(i31));
            }
            if (c4599p1.f22648i != z22) {
                c3929c.m11362d(9, new C4193a(i31));
            }
            if (!c4599p1.f22654o.equals(c1009c)) {
                c3929c.m11362d(20, new C4193a(i31));
            }
            if (!c4599p1.f22656q.equals(c1021g)) {
                c3929c.m11362d(29, new C4193a(i31));
            }
            if (c4599p1.f22657r == i22) {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            } else {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            }
            if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                c3929c.m11362d(13, new C4193a(i32));
            }
            if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z31 = z25;
                } else {
                    z31 = z24;
                }
                AbstractC3927a.m11354e(z31);
                interfaceC4600q.getClass();
            }
            if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z29 = z25;
                } else {
                    z29 = z24;
                }
                AbstractC3927a.m11354e(z29);
                interfaceC4600q.getClass();
                InterfaceC4600q.m12051b();
            }
            if (c4611v1 != null) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z28 = z25;
                } else {
                    z28 = z24;
                }
                AbstractC3927a.m11354e(z28);
                interfaceC4600q.getClass();
            }
            c3929c.m11361c();
        }
        j13 = 4;
        if (AbstractC4594n.m12043m(j21, 512L)) {
            c8642l.m17790J(1);
        }
        if (AbstractC4594n.m12043m(j21, 16384L)) {
            c8642l.m17790J(2);
        }
        if (AbstractC4594n.m12043m(j21, 32768L)) {
            c8642l.m17791K(31, 2);
        } else {
            c8642l.m17791K(31, 2);
        }
        if (AbstractC4594n.m12043m(j21, 8L)) {
            c8642l.m17790J(11);
        }
        if (AbstractC4594n.m12043m(j21, 64L)) {
            c8642l.m17790J(12);
        }
        c4609u1 = c4609u0;
        if (AbstractC4594n.m12043m(j21, 256L)) {
            c8642l.m17791K(5, 4);
        }
        if (AbstractC4594n.m12043m(j21, 32L)) {
            c8642l.m17791K(9, 8);
        }
        if (AbstractC4594n.m12043m(j21, 16L)) {
            c8642l.m17791K(7, 6);
        }
        if (AbstractC4594n.m12043m(j21, 4194304L)) {
            c8642l.m17790J(13);
        }
        abstractC0220f3 = abstractC0220fM520q;
        if (AbstractC4594n.m12043m(j21, 1L)) {
            c8642l.m17790J(3);
        }
        if (i14 == 1) {
            c8642l.m17791K(26, 34);
        } else if (i14 == 2) {
            c8642l.m17791K(26, 34, 25, 33);
        }
        c8642l.m17791K(23, 17, 18, 16, 21, 32);
        if ((flags & j13) != 0) {
            c8642l.m17790J(20);
            i15 = i11;
            if (AbstractC4594n.m12043m(j21, 4096L)) {
                c8642l.m17790J(10);
            }
        } else {
            i15 = i11;
        }
        if (z34) {
            if (AbstractC4594n.m12043m(j21, 262144L)) {
                c8642l.m17790J(15);
            }
            if (AbstractC4594n.m12043m(j21, 2097152L)) {
                c8642l.m17790J(14);
            }
        }
        C0998f c0998f2 = (C0998f) c8642l.f36396b;
        AbstractC3927a.m11354e(!c0998f2.f4148b);
        c0998f2.f4148b = true;
        c1034m0 = new C1034m0(new C1027j((SparseBooleanArray) c0998f2.f4149c));
        C1030k0 c1030k0M12040j3 = AbstractC4594n.m12040j(playbackStateCompat3);
        if (playbackStateCompat3 == null) {
            i16 = playbackStateCompat3.f2270a;
            int i413 = playbackStateCompat3.f2275f;
            CharSequence charSequence5 = playbackStateCompat3.f2276s;
            Bundle bundle11 = playbackStateCompat3.f2269Q;
            if (i16 != 7) {
            }
            c4614x = this;
            c4611v0 = null;
            long jM12033c5 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15);
            long jM12031a6 = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15);
            jM12031a = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15);
            long jM12034d11 = AbstractC4594n.m12034d(mediaMetadataCompat);
            if (jM12031a == -9223372036854775807L) {
            }
            long jM12031a7 = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15) - AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15);
            if (mediaMetadataCompat == null) {
                c1034m1 = c1034m0;
                if (mediaMetadataCompat.m1540b("android.media.metadata.ADVERTISEMENT") != 0) {
                }
                if (playbackStateCompat3 == null) {
                    c1032l0 = C1032l0.f4532c;
                } else {
                    c1032l0 = new C1032l0(playbackStateCompat3.f2273d);
                }
                if (c5068o2 == null) {
                    AudioAttributes audioAttributes5 = c5055b.f23784a.f23783a;
                    audioAttributes5.getClass();
                    int contentType5 = audioAttributes5.getContentType();
                    audioAttributes5.getClass();
                    int flags6 = audioAttributes5.getFlags();
                    audioAttributes5.getClass();
                    c1009c = new C1009c(contentType5, flags6, audioAttributes5.getUsage(), 1, 0);
                    if (playbackStateCompat3 != null) {
                        switch (playbackStateCompat3.f2270a) {
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                z16 = true;
                                break;
                            case 7:
                            case 8:
                            default:
                                z16 = false;
                                break;
                        }
                    } else {
                        z16 = false;
                    }
                    if (playbackStateCompat3 == null) {
                        c1032l1 = c1032l0;
                        i17 = 1;
                    } else {
                        i18 = playbackStateCompat3.f2270a;
                        switch (i18) {
                            case 0:
                            case 1:
                            case 7:
                            case 8:
                                c1032l1 = c1032l0;
                                i17 = 1;
                                break;
                            case 2:
                                c1032l1 = c1032l0;
                                long jM12034d12 = AbstractC4594n.m12034d(mediaMetadataCompat);
                                if (jM12034d12 != -9223372036854775807L) {
                                }
                                break;
                            case 3:
                                c1032l1 = c1032l0;
                                break;
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                            case 10:
                            case 11:
                                c1032l1 = c1032l0;
                                i17 = 2;
                                break;
                            default:
                                throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                        }
                    }
                    i19 = i17;
                    if (playbackStateCompat3 == null) {
                        z17 = false;
                    } else {
                        z17 = true;
                    }
                    if (c5068o2 == null) {
                        c1021gM1056b = C1021g.f4466e;
                    } else {
                        if (c5068o2.f23804a == 2) {
                            i21 = 1;
                        } else {
                            i21 = 0;
                        }
                        C0371k c0371k8 = new C0371k(i21);
                        c0371k8.f1677d = c5068o2.f23807d;
                        if (i21 == 0) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        AbstractC3927a.m11352c(z18);
                        c0371k8.f1678e = volumeControlId;
                        c1021gM1056b = c0371k8.m1056b();
                    }
                    c1021g = c1021gM1056b;
                    if (c5068o2 == null) {
                        i22 = 0;
                    } else {
                        i22 = c5068o2.f23808e;
                    }
                    if (c5068o2 == null) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    C4599p0 c4599p10 = (C4599p0) c0179d4.f523b;
                    long j2113 = c4599p10.f22635A;
                    long j2114 = c4599p10.f22636B;
                    long j2115 = c4599p10.f22637C;
                    Bundle bundle12 = (Bundle) c4581g0.f22558H;
                    i23 = i15;
                    if (i23 >= c4603r3.mo2591g()) {
                        c1010c1 = null;
                    } else {
                        c1010c1 = c4603r3.m12054i(i23).f22666a;
                    }
                    if (z15) {
                        i24 = 0;
                    } else {
                        i24 = -1;
                    }
                    if (z15) {
                        i25 = 0;
                    } else {
                        i25 = -1;
                    }
                    C4613w0 c4613w7 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c5, jM12033c5, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a6, iMax, jM12031a7, -9223372036854775807L, jM12034d, jM12031a6);
                    C1036n0 c1036n7 = C4613w0.f22728k;
                    C1032l0 c1032l11 = c1032l1;
                    i26 = i13;
                    c4599p0 = new C4599p0(c1030k0M12040j3, 0, c4613w7, c1036n7, c1036n7, 0, c1032l11, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j2113, j2114, j2115, C1017e1.f4372b, C1011c1.f4266C);
                    c1032l2 = c1032l11;
                    z21 = z17;
                    c1034m2 = c1034m1;
                    c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle12, c4611v0);
                    c4581g1 = c4614x.f22760k;
                    c0179d2 = c4614x.f22762m;
                    j14 = c4604s.f22677e;
                    zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                    boolean zM2600h9 = c4603r3.m2600h();
                    if (zM2600h) {
                        if (zM2600h) {
                            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                            if (c1010c0M12049c == null) {
                                throw new IllegalStateException();
                            }
                            c4601q1 = c4603r3.f22672f;
                            if (c4601q1 == null) {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            } else {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            }
                            if (!z23) {
                                num2 = 4;
                                num = 3;
                            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                                if (jM12033c2 == 0) {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                } else {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                }
                                num = num3;
                            } else {
                                num = 1;
                                num2 = 0;
                            }
                        } else {
                            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                            if (c1010c0M12049c == null) {
                                throw new IllegalStateException();
                            }
                            c4601q1 = c4603r3.f22672f;
                            if (c4601q1 == null) {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            } else {
                                z22 = z14;
                                i27 = 0;
                                while (true) {
                                    abstractC0220f4 = c4603r3.f22671e;
                                    c1032l3 = c1032l2;
                                    if (i27 >= abstractC0220f4.size()) {
                                        z23 = false;
                                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                        z23 = true;
                                    } else {
                                        i27++;
                                        c1032l2 = c1032l3;
                                    }
                                }
                            }
                            if (!z23) {
                                num2 = 4;
                                num = 3;
                            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                                if (jM12033c2 == 0) {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                } else {
                                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                                        num2 = 5;
                                    } else {
                                        num2 = null;
                                    }
                                    num3 = null;
                                }
                                num = num3;
                            } else {
                                num = 1;
                                num2 = 0;
                            }
                        }
                    } else if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                    Pair pairCreate8 = Pair.create(num2, num);
                    num4 = (Integer) pairCreate8.first;
                    num5 = (Integer) pairCreate8.second;
                    c4581g2 = c4614x.f22760k;
                    c0179d3 = c4614x.f22762m;
                    if (c4581g2 != c4581g0) {
                        c4614x.f22760k = new C4581g0(c4581g0);
                    }
                    c4614x.f22761l = c4614x.f22760k;
                    c4614x.f22762m = c0179d;
                    if (z9) {
                        c4604s.m12055a();
                        if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z32 = true;
                            } else {
                                z32 = false;
                            }
                            AbstractC3927a.m11354e(z32);
                            interfaceC4600q.getClass();
                            InterfaceC4600q.m12051b();
                            return;
                        }
                        return;
                    }
                    c4599p1 = (C4599p0) c0179d3.f523b;
                    AbstractC1054w0 abstractC1054w7 = c4599p1.f22649j;
                    c4611v1 = (C4611v0) c0179d.f527f;
                    zEquals = abstractC1054w7.equals(c4603r3);
                    c3929c = c4614x.f22753d;
                    if (zEquals) {
                        i28 = 3;
                        z24 = false;
                        c3929c.m11362d(0, new C4193a(i28));
                    } else {
                        i28 = 3;
                        z24 = false;
                    }
                    charSequence = (CharSequence) c4581g2.f22565s;
                    int i414 = AbstractC3933g.f20530a;
                    if (!Objects.equals(charSequence, charSequence2)) {
                        c3929c.m11362d(15, new C4193a(i28));
                    }
                    if (num4 != null) {
                        c3929c.m11362d(11, new C4193a(i28));
                    }
                    if (num5 != null) {
                        C4193a c4193a8 = new C4193a(i28);
                        z25 = true;
                        c3929c.m11362d(1, c4193a8);
                    } else {
                        z25 = true;
                    }
                    playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                    if (playbackStateCompat != null) {
                        i29 = 7;
                        if (playbackStateCompat.f2270a == 7) {
                            z26 = z25;
                        }
                        if (playbackStateCompat3 == null) {
                            z27 = z24;
                        } else {
                            z27 = z24;
                        }
                        if (z26) {
                            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                            i31 = 3;
                            c3929c.m11362d(10, new C4193a(i31));
                            if (c1030k0M12040j != null) {
                                c3929c.m11362d(10, new C4193a(i31));
                            }
                        } else {
                            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                            i31 = 3;
                            c3929c.m11362d(10, new C4193a(i31));
                            if (c1030k0M12040j != null) {
                                c3929c.m11362d(10, new C4193a(i31));
                            }
                        }
                        if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                            c3929c.m11362d(14, new C4193a(i31));
                        }
                        if (c4599p1.f22664y != i19) {
                            c3929c.m11362d(4, new C4193a(i31));
                        }
                        if (c4599p1.f22659t != z16) {
                            c3929c.m11362d(5, new C4193a(i31));
                        }
                        if (c4599p1.f22661v != z21) {
                            c3929c.m11362d(7, new C4193a(i31));
                        }
                        if (!c4599p1.f22646g.equals(c1032l3)) {
                            c3929c.m11362d(12, new C4193a(i31));
                        }
                        if (c4599p1.f22647h != i26) {
                            c3929c.m11362d(8, new C4193a(i31));
                        }
                        if (c4599p1.f22648i != z22) {
                            c3929c.m11362d(9, new C4193a(i31));
                        }
                        if (!c4599p1.f22654o.equals(c1009c)) {
                            c3929c.m11362d(20, new C4193a(i31));
                        }
                        if (!c4599p1.f22656q.equals(c1021g)) {
                            c3929c.m11362d(29, new C4193a(i31));
                        }
                        if (c4599p1.f22657r == i22) {
                            i32 = 3;
                            c3929c.m11362d(30, new C4193a(i32));
                        } else {
                            i32 = 3;
                            c3929c.m11362d(30, new C4193a(i32));
                        }
                        if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                            c3929c.m11362d(13, new C4193a(i32));
                        }
                        if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z31 = z25;
                            } else {
                                z31 = z24;
                            }
                            AbstractC3927a.m11354e(z31);
                            interfaceC4600q.getClass();
                        }
                        if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z29 = z25;
                            } else {
                                z29 = z24;
                            }
                            AbstractC3927a.m11354e(z29);
                            interfaceC4600q.getClass();
                            InterfaceC4600q.m12051b();
                        }
                        if (c4611v1 != null) {
                            if (Looper.myLooper() == handler.getLooper()) {
                                z28 = z25;
                            } else {
                                z28 = z24;
                            }
                            AbstractC3927a.m11354e(z28);
                            interfaceC4600q.getClass();
                        }
                        c3929c.m11361c();
                    }
                    i29 = 7;
                    z26 = z24;
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                c1009c2 = C1009c.f4242f;
                c1009c = c1009c2;
                if (playbackStateCompat3 != null) {
                    switch (playbackStateCompat3.f2270a) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            z16 = true;
                            break;
                        case 7:
                        case 8:
                        default:
                            z16 = false;
                            break;
                    }
                } else {
                    z16 = false;
                }
                if (playbackStateCompat3 == null) {
                    c1032l1 = c1032l0;
                    i17 = 1;
                } else {
                    i18 = playbackStateCompat3.f2270a;
                    switch (i18) {
                        case 0:
                        case 1:
                        case 7:
                        case 8:
                            c1032l1 = c1032l0;
                            i17 = 1;
                            break;
                        case 2:
                            c1032l1 = c1032l0;
                            long jM12034d13 = AbstractC4594n.m12034d(mediaMetadataCompat);
                            if (jM12034d13 != -9223372036854775807L) {
                            }
                            break;
                        case 3:
                            c1032l1 = c1032l0;
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            c1032l1 = c1032l0;
                            i17 = 2;
                            break;
                        default:
                            throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                    }
                }
                i19 = i17;
                if (playbackStateCompat3 == null) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (c5068o2 == null) {
                    c1021gM1056b = C1021g.f4466e;
                } else {
                    if (c5068o2.f23804a == 2) {
                        i21 = 1;
                    } else {
                        i21 = 0;
                    }
                    C0371k c0371k9 = new C0371k(i21);
                    c0371k9.f1677d = c5068o2.f23807d;
                    if (i21 == 0) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    AbstractC3927a.m11352c(z18);
                    c0371k9.f1678e = volumeControlId;
                    c1021gM1056b = c0371k9.m1056b();
                }
                c1021g = c1021gM1056b;
                if (c5068o2 == null) {
                    i22 = 0;
                } else {
                    i22 = c5068o2.f23808e;
                }
                if (c5068o2 == null) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                C4599p0 c4599p11 = (C4599p0) c0179d4.f523b;
                long j2116 = c4599p11.f22635A;
                long j2117 = c4599p11.f22636B;
                long j2118 = c4599p11.f22637C;
                Bundle bundle13 = (Bundle) c4581g0.f22558H;
                i23 = i15;
                if (i23 >= c4603r3.mo2591g()) {
                    c1010c1 = null;
                } else {
                    c1010c1 = c4603r3.m12054i(i23).f22666a;
                }
                if (z15) {
                    i24 = 0;
                } else {
                    i24 = -1;
                }
                if (z15) {
                    i25 = 0;
                } else {
                    i25 = -1;
                }
                C4613w0 c4613w8 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c5, jM12033c5, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a6, iMax, jM12031a7, -9223372036854775807L, jM12034d, jM12031a6);
                C1036n0 c1036n8 = C4613w0.f22728k;
                C1032l0 c1032l12 = c1032l1;
                i26 = i13;
                c4599p0 = new C4599p0(c1030k0M12040j3, 0, c4613w8, c1036n8, c1036n8, 0, c1032l12, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j2116, j2117, j2118, C1017e1.f4372b, C1011c1.f4266C);
                c1032l2 = c1032l12;
                z21 = z17;
                c1034m2 = c1034m1;
                c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle13, c4611v0);
                c4581g1 = c4614x.f22760k;
                c0179d2 = c4614x.f22762m;
                j14 = c4604s.f22677e;
                zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                boolean zM2600h10 = c4603r3.m2600h();
                if (zM2600h) {
                    if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                } else if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
                Pair pairCreate9 = Pair.create(num2, num);
                num4 = (Integer) pairCreate9.first;
                num5 = (Integer) pairCreate9.second;
                c4581g2 = c4614x.f22760k;
                c0179d3 = c4614x.f22762m;
                if (c4581g2 != c4581g0) {
                    c4614x.f22760k = new C4581g0(c4581g0);
                }
                c4614x.f22761l = c4614x.f22760k;
                c4614x.f22762m = c0179d;
                if (z9) {
                    c4604s.m12055a();
                    if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        AbstractC3927a.m11354e(z32);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                        return;
                    }
                    return;
                }
                c4599p1 = (C4599p0) c0179d3.f523b;
                AbstractC1054w0 abstractC1054w8 = c4599p1.f22649j;
                c4611v1 = (C4611v0) c0179d.f527f;
                zEquals = abstractC1054w8.equals(c4603r3);
                c3929c = c4614x.f22753d;
                if (zEquals) {
                    i28 = 3;
                    z24 = false;
                    c3929c.m11362d(0, new C4193a(i28));
                } else {
                    i28 = 3;
                    z24 = false;
                }
                charSequence = (CharSequence) c4581g2.f22565s;
                int i415 = AbstractC3933g.f20530a;
                if (!Objects.equals(charSequence, charSequence2)) {
                    c3929c.m11362d(15, new C4193a(i28));
                }
                if (num4 != null) {
                    c3929c.m11362d(11, new C4193a(i28));
                }
                if (num5 != null) {
                    C4193a c4193a9 = new C4193a(i28);
                    z25 = true;
                    c3929c.m11362d(1, c4193a9);
                } else {
                    z25 = true;
                }
                playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                if (playbackStateCompat != null) {
                    i29 = 7;
                    if (playbackStateCompat.f2270a == 7) {
                        z26 = z25;
                    }
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                i29 = 7;
                z26 = z24;
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            c1034m1 = c1034m0;
            if (playbackStateCompat3 == null) {
                c1032l0 = C1032l0.f4532c;
            } else {
                c1032l0 = new C1032l0(playbackStateCompat3.f2273d);
            }
            if (c5068o2 == null) {
                AudioAttributes audioAttributes6 = c5055b.f23784a.f23783a;
                audioAttributes6.getClass();
                int contentType6 = audioAttributes6.getContentType();
                audioAttributes6.getClass();
                int flags7 = audioAttributes6.getFlags();
                audioAttributes6.getClass();
                c1009c = new C1009c(contentType6, flags7, audioAttributes6.getUsage(), 1, 0);
                if (playbackStateCompat3 != null) {
                    switch (playbackStateCompat3.f2270a) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            z16 = true;
                            break;
                        case 7:
                        case 8:
                        default:
                            z16 = false;
                            break;
                    }
                } else {
                    z16 = false;
                }
                if (playbackStateCompat3 == null) {
                    c1032l1 = c1032l0;
                    i17 = 1;
                } else {
                    i18 = playbackStateCompat3.f2270a;
                    switch (i18) {
                        case 0:
                        case 1:
                        case 7:
                        case 8:
                            c1032l1 = c1032l0;
                            i17 = 1;
                            break;
                        case 2:
                            c1032l1 = c1032l0;
                            long jM12034d14 = AbstractC4594n.m12034d(mediaMetadataCompat);
                            if (jM12034d14 != -9223372036854775807L) {
                            }
                            break;
                        case 3:
                            c1032l1 = c1032l0;
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            c1032l1 = c1032l0;
                            i17 = 2;
                            break;
                        default:
                            throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                    }
                }
                i19 = i17;
                if (playbackStateCompat3 == null) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (c5068o2 == null) {
                    c1021gM1056b = C1021g.f4466e;
                } else {
                    if (c5068o2.f23804a == 2) {
                        i21 = 1;
                    } else {
                        i21 = 0;
                    }
                    C0371k c0371k10 = new C0371k(i21);
                    c0371k10.f1677d = c5068o2.f23807d;
                    if (i21 == 0) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    AbstractC3927a.m11352c(z18);
                    c0371k10.f1678e = volumeControlId;
                    c1021gM1056b = c0371k10.m1056b();
                }
                c1021g = c1021gM1056b;
                if (c5068o2 == null) {
                    i22 = 0;
                } else {
                    i22 = c5068o2.f23808e;
                }
                if (c5068o2 == null) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                C4599p0 c4599p12 = (C4599p0) c0179d4.f523b;
                long j2119 = c4599p12.f22635A;
                long j21110 = c4599p12.f22636B;
                long j21111 = c4599p12.f22637C;
                Bundle bundle14 = (Bundle) c4581g0.f22558H;
                i23 = i15;
                if (i23 >= c4603r3.mo2591g()) {
                    c1010c1 = null;
                } else {
                    c1010c1 = c4603r3.m12054i(i23).f22666a;
                }
                if (z15) {
                    i24 = 0;
                } else {
                    i24 = -1;
                }
                if (z15) {
                    i25 = 0;
                } else {
                    i25 = -1;
                }
                C4613w0 c4613w9 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c5, jM12033c5, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a6, iMax, jM12031a7, -9223372036854775807L, jM12034d, jM12031a6);
                C1036n0 c1036n9 = C4613w0.f22728k;
                C1032l0 c1032l13 = c1032l1;
                i26 = i13;
                c4599p0 = new C4599p0(c1030k0M12040j3, 0, c4613w9, c1036n9, c1036n9, 0, c1032l13, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j2119, j21110, j21111, C1017e1.f4372b, C1011c1.f4266C);
                c1032l2 = c1032l13;
                z21 = z17;
                c1034m2 = c1034m1;
                c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle14, c4611v0);
                c4581g1 = c4614x.f22760k;
                c0179d2 = c4614x.f22762m;
                j14 = c4604s.f22677e;
                zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                boolean zM2600h11 = c4603r3.m2600h();
                if (zM2600h) {
                    if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                } else if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
                Pair pairCreate10 = Pair.create(num2, num);
                num4 = (Integer) pairCreate10.first;
                num5 = (Integer) pairCreate10.second;
                c4581g2 = c4614x.f22760k;
                c0179d3 = c4614x.f22762m;
                if (c4581g2 != c4581g0) {
                    c4614x.f22760k = new C4581g0(c4581g0);
                }
                c4614x.f22761l = c4614x.f22760k;
                c4614x.f22762m = c0179d;
                if (z9) {
                    c4604s.m12055a();
                    if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        AbstractC3927a.m11354e(z32);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                        return;
                    }
                    return;
                }
                c4599p1 = (C4599p0) c0179d3.f523b;
                AbstractC1054w0 abstractC1054w9 = c4599p1.f22649j;
                c4611v1 = (C4611v0) c0179d.f527f;
                zEquals = abstractC1054w9.equals(c4603r3);
                c3929c = c4614x.f22753d;
                if (zEquals) {
                    i28 = 3;
                    z24 = false;
                    c3929c.m11362d(0, new C4193a(i28));
                } else {
                    i28 = 3;
                    z24 = false;
                }
                charSequence = (CharSequence) c4581g2.f22565s;
                int i416 = AbstractC3933g.f20530a;
                if (!Objects.equals(charSequence, charSequence2)) {
                    c3929c.m11362d(15, new C4193a(i28));
                }
                if (num4 != null) {
                    c3929c.m11362d(11, new C4193a(i28));
                }
                if (num5 != null) {
                    C4193a c4193a10 = new C4193a(i28);
                    z25 = true;
                    c3929c.m11362d(1, c4193a10);
                } else {
                    z25 = true;
                }
                playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                if (playbackStateCompat != null) {
                    i29 = 7;
                    if (playbackStateCompat.f2270a == 7) {
                        z26 = z25;
                    }
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                i29 = 7;
                z26 = z24;
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            c1009c2 = C1009c.f4242f;
            c1009c = c1009c2;
            if (playbackStateCompat3 != null) {
                switch (playbackStateCompat3.f2270a) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        z16 = true;
                        break;
                    case 7:
                    case 8:
                    default:
                        z16 = false;
                        break;
                }
            } else {
                z16 = false;
            }
            if (playbackStateCompat3 == null) {
                c1032l1 = c1032l0;
                i17 = 1;
            } else {
                i18 = playbackStateCompat3.f2270a;
                switch (i18) {
                    case 0:
                    case 1:
                    case 7:
                    case 8:
                        c1032l1 = c1032l0;
                        i17 = 1;
                        break;
                    case 2:
                        c1032l1 = c1032l0;
                        long jM12034d15 = AbstractC4594n.m12034d(mediaMetadataCompat);
                        if (jM12034d15 != -9223372036854775807L) {
                        }
                        break;
                    case 3:
                        c1032l1 = c1032l0;
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        c1032l1 = c1032l0;
                        i17 = 2;
                        break;
                    default:
                        throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                }
            }
            i19 = i17;
            if (playbackStateCompat3 == null) {
                z17 = false;
            } else {
                z17 = true;
            }
            if (c5068o2 == null) {
                c1021gM1056b = C1021g.f4466e;
            } else {
                if (c5068o2.f23804a == 2) {
                    i21 = 1;
                } else {
                    i21 = 0;
                }
                C0371k c0371k11 = new C0371k(i21);
                c0371k11.f1677d = c5068o2.f23807d;
                if (i21 == 0) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                AbstractC3927a.m11352c(z18);
                c0371k11.f1678e = volumeControlId;
                c1021gM1056b = c0371k11.m1056b();
            }
            c1021g = c1021gM1056b;
            if (c5068o2 == null) {
                i22 = 0;
            } else {
                i22 = c5068o2.f23808e;
            }
            if (c5068o2 == null) {
                z19 = false;
            } else {
                z19 = true;
            }
            C4599p0 c4599p13 = (C4599p0) c0179d4.f523b;
            long j21112 = c4599p13.f22635A;
            long j21113 = c4599p13.f22636B;
            long j21114 = c4599p13.f22637C;
            Bundle bundle15 = (Bundle) c4581g0.f22558H;
            i23 = i15;
            if (i23 >= c4603r3.mo2591g()) {
                c1010c1 = null;
            } else {
                c1010c1 = c4603r3.m12054i(i23).f22666a;
            }
            if (z15) {
                i24 = 0;
            } else {
                i24 = -1;
            }
            if (z15) {
                i25 = 0;
            } else {
                i25 = -1;
            }
            C4613w0 c4613w10 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c5, jM12033c5, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a6, iMax, jM12031a7, -9223372036854775807L, jM12034d, jM12031a6);
            C1036n0 c1036n10 = C4613w0.f22728k;
            C1032l0 c1032l14 = c1032l1;
            i26 = i13;
            c4599p0 = new C4599p0(c1030k0M12040j3, 0, c4613w10, c1036n10, c1036n10, 0, c1032l14, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j21112, j21113, j21114, C1017e1.f4372b, C1011c1.f4266C);
            c1032l2 = c1032l14;
            z21 = z17;
            c1034m2 = c1034m1;
            c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle15, c4611v0);
            c4581g1 = c4614x.f22760k;
            c0179d2 = c4614x.f22762m;
            j14 = c4604s.f22677e;
            zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
            boolean zM2600h12 = c4603r3.m2600h();
            if (zM2600h) {
                if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
            } else if (zM2600h) {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            } else {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            }
            Pair pairCreate11 = Pair.create(num2, num);
            num4 = (Integer) pairCreate11.first;
            num5 = (Integer) pairCreate11.second;
            c4581g2 = c4614x.f22760k;
            c0179d3 = c4614x.f22762m;
            if (c4581g2 != c4581g0) {
                c4614x.f22760k = new C4581g0(c4581g0);
            }
            c4614x.f22761l = c4614x.f22760k;
            c4614x.f22762m = c0179d;
            if (z9) {
                c4604s.m12055a();
                if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z32 = true;
                    } else {
                        z32 = false;
                    }
                    AbstractC3927a.m11354e(z32);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                    return;
                }
                return;
            }
            c4599p1 = (C4599p0) c0179d3.f523b;
            AbstractC1054w0 abstractC1054w10 = c4599p1.f22649j;
            c4611v1 = (C4611v0) c0179d.f527f;
            zEquals = abstractC1054w10.equals(c4603r3);
            c3929c = c4614x.f22753d;
            if (zEquals) {
                i28 = 3;
                z24 = false;
                c3929c.m11362d(0, new C4193a(i28));
            } else {
                i28 = 3;
                z24 = false;
            }
            charSequence = (CharSequence) c4581g2.f22565s;
            int i417 = AbstractC3933g.f20530a;
            if (!Objects.equals(charSequence, charSequence2)) {
                c3929c.m11362d(15, new C4193a(i28));
            }
            if (num4 != null) {
                c3929c.m11362d(11, new C4193a(i28));
            }
            if (num5 != null) {
                C4193a c4193a11 = new C4193a(i28);
                z25 = true;
                c3929c.m11362d(1, c4193a11);
            } else {
                z25 = true;
            }
            playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
            if (playbackStateCompat != null) {
                i29 = 7;
                if (playbackStateCompat.f2270a == 7) {
                    z26 = z25;
                }
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            i29 = 7;
            z26 = z24;
            if (playbackStateCompat3 == null) {
                z27 = z24;
            } else {
                z27 = z24;
            }
            if (z26) {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            } else {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            }
            if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                c3929c.m11362d(14, new C4193a(i31));
            }
            if (c4599p1.f22664y != i19) {
                c3929c.m11362d(4, new C4193a(i31));
            }
            if (c4599p1.f22659t != z16) {
                c3929c.m11362d(5, new C4193a(i31));
            }
            if (c4599p1.f22661v != z21) {
                c3929c.m11362d(7, new C4193a(i31));
            }
            if (!c4599p1.f22646g.equals(c1032l3)) {
                c3929c.m11362d(12, new C4193a(i31));
            }
            if (c4599p1.f22647h != i26) {
                c3929c.m11362d(8, new C4193a(i31));
            }
            if (c4599p1.f22648i != z22) {
                c3929c.m11362d(9, new C4193a(i31));
            }
            if (!c4599p1.f22654o.equals(c1009c)) {
                c3929c.m11362d(20, new C4193a(i31));
            }
            if (!c4599p1.f22656q.equals(c1021g)) {
                c3929c.m11362d(29, new C4193a(i31));
            }
            if (c4599p1.f22657r == i22) {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            } else {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            }
            if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                c3929c.m11362d(13, new C4193a(i32));
            }
            if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z31 = z25;
                } else {
                    z31 = z24;
                }
                AbstractC3927a.m11354e(z31);
                interfaceC4600q.getClass();
            }
            if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z29 = z25;
                } else {
                    z29 = z24;
                }
                AbstractC3927a.m11354e(z29);
                interfaceC4600q.getClass();
                InterfaceC4600q.m12051b();
            }
            if (c4611v1 != null) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z28 = z25;
                } else {
                    z28 = z24;
                }
                AbstractC3927a.m11354e(z28);
                interfaceC4600q.getClass();
            }
            c3929c.m11361c();
        }
        c4611v0 = null;
        c4614x = this;
        long jM12033c6 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15);
        long jM12031a8 = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15);
        jM12031a = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15);
        long jM12034d16 = AbstractC4594n.m12034d(mediaMetadataCompat);
        if (jM12031a == -9223372036854775807L) {
        }
        long jM12031a9 = AbstractC4594n.m12031a(playbackStateCompat3, mediaMetadataCompat, j15) - AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j15);
        if (mediaMetadataCompat == null) {
            c1034m1 = c1034m0;
            if (mediaMetadataCompat.m1540b("android.media.metadata.ADVERTISEMENT") != 0) {
            }
            if (playbackStateCompat3 == null) {
                c1032l0 = C1032l0.f4532c;
            } else {
                c1032l0 = new C1032l0(playbackStateCompat3.f2273d);
            }
            if (c5068o2 == null) {
                AudioAttributes audioAttributes7 = c5055b.f23784a.f23783a;
                audioAttributes7.getClass();
                int contentType7 = audioAttributes7.getContentType();
                audioAttributes7.getClass();
                int flags8 = audioAttributes7.getFlags();
                audioAttributes7.getClass();
                c1009c = new C1009c(contentType7, flags8, audioAttributes7.getUsage(), 1, 0);
                if (playbackStateCompat3 != null) {
                    switch (playbackStateCompat3.f2270a) {
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            z16 = true;
                            break;
                        case 7:
                        case 8:
                        default:
                            z16 = false;
                            break;
                    }
                } else {
                    z16 = false;
                }
                if (playbackStateCompat3 == null) {
                    c1032l1 = c1032l0;
                    i17 = 1;
                } else {
                    i18 = playbackStateCompat3.f2270a;
                    switch (i18) {
                        case 0:
                        case 1:
                        case 7:
                        case 8:
                            c1032l1 = c1032l0;
                            i17 = 1;
                            break;
                        case 2:
                            c1032l1 = c1032l0;
                            long jM12034d17 = AbstractC4594n.m12034d(mediaMetadataCompat);
                            if (jM12034d17 != -9223372036854775807L) {
                            }
                            break;
                        case 3:
                            c1032l1 = c1032l0;
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        case 10:
                        case 11:
                            c1032l1 = c1032l0;
                            i17 = 2;
                            break;
                        default:
                            throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                    }
                }
                i19 = i17;
                if (playbackStateCompat3 == null) {
                    z17 = false;
                } else {
                    z17 = true;
                }
                if (c5068o2 == null) {
                    c1021gM1056b = C1021g.f4466e;
                } else {
                    if (c5068o2.f23804a == 2) {
                        i21 = 1;
                    } else {
                        i21 = 0;
                    }
                    C0371k c0371k12 = new C0371k(i21);
                    c0371k12.f1677d = c5068o2.f23807d;
                    if (i21 == 0) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    AbstractC3927a.m11352c(z18);
                    c0371k12.f1678e = volumeControlId;
                    c1021gM1056b = c0371k12.m1056b();
                }
                c1021g = c1021gM1056b;
                if (c5068o2 == null) {
                    i22 = 0;
                } else {
                    i22 = c5068o2.f23808e;
                }
                if (c5068o2 == null) {
                    z19 = false;
                } else {
                    z19 = true;
                }
                C4599p0 c4599p14 = (C4599p0) c0179d4.f523b;
                long j21115 = c4599p14.f22635A;
                long j21116 = c4599p14.f22636B;
                long j21117 = c4599p14.f22637C;
                Bundle bundle16 = (Bundle) c4581g0.f22558H;
                i23 = i15;
                if (i23 >= c4603r3.mo2591g()) {
                    c1010c1 = null;
                } else {
                    c1010c1 = c4603r3.m12054i(i23).f22666a;
                }
                if (z15) {
                    i24 = 0;
                } else {
                    i24 = -1;
                }
                if (z15) {
                    i25 = 0;
                } else {
                    i25 = -1;
                }
                C4613w0 c4613w11 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c6, jM12033c6, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a8, iMax, jM12031a9, -9223372036854775807L, jM12034d, jM12031a8);
                C1036n0 c1036n11 = C4613w0.f22728k;
                C1032l0 c1032l15 = c1032l1;
                i26 = i13;
                c4599p0 = new C4599p0(c1030k0M12040j3, 0, c4613w11, c1036n11, c1036n11, 0, c1032l15, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j21115, j21116, j21117, C1017e1.f4372b, C1011c1.f4266C);
                c1032l2 = c1032l15;
                z21 = z17;
                c1034m2 = c1034m1;
                c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle16, c4611v0);
                c4581g1 = c4614x.f22760k;
                c0179d2 = c4614x.f22762m;
                j14 = c4604s.f22677e;
                zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
                boolean zM2600h13 = c4603r3.m2600h();
                if (zM2600h) {
                    if (zM2600h) {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    } else {
                        c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                        if (c1010c0M12049c == null) {
                            throw new IllegalStateException();
                        }
                        c4601q1 = c4603r3.f22672f;
                        if (c4601q1 == null) {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        } else {
                            z22 = z14;
                            i27 = 0;
                            while (true) {
                                abstractC0220f4 = c4603r3.f22671e;
                                c1032l3 = c1032l2;
                                if (i27 >= abstractC0220f4.size()) {
                                    z23 = false;
                                } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                    z23 = true;
                                } else {
                                    i27++;
                                    c1032l2 = c1032l3;
                                }
                            }
                        }
                        if (!z23) {
                            num2 = 4;
                            num = 3;
                        } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                            jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                            jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                            if (jM12033c2 == 0) {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            } else {
                                if (Math.abs(jM12033c - jM12033c2) > 100) {
                                    num2 = 5;
                                } else {
                                    num2 = null;
                                }
                                num3 = null;
                            }
                            num = num3;
                        } else {
                            num = 1;
                            num2 = 0;
                        }
                    }
                } else if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
                Pair pairCreate12 = Pair.create(num2, num);
                num4 = (Integer) pairCreate12.first;
                num5 = (Integer) pairCreate12.second;
                c4581g2 = c4614x.f22760k;
                c0179d3 = c4614x.f22762m;
                if (c4581g2 != c4581g0) {
                    c4614x.f22760k = new C4581g0(c4581g0);
                }
                c4614x.f22761l = c4614x.f22760k;
                c4614x.f22762m = c0179d;
                if (z9) {
                    c4604s.m12055a();
                    if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z32 = true;
                        } else {
                            z32 = false;
                        }
                        AbstractC3927a.m11354e(z32);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                        return;
                    }
                    return;
                }
                c4599p1 = (C4599p0) c0179d3.f523b;
                AbstractC1054w0 abstractC1054w11 = c4599p1.f22649j;
                c4611v1 = (C4611v0) c0179d.f527f;
                zEquals = abstractC1054w11.equals(c4603r3);
                c3929c = c4614x.f22753d;
                if (zEquals) {
                    i28 = 3;
                    z24 = false;
                    c3929c.m11362d(0, new C4193a(i28));
                } else {
                    i28 = 3;
                    z24 = false;
                }
                charSequence = (CharSequence) c4581g2.f22565s;
                int i418 = AbstractC3933g.f20530a;
                if (!Objects.equals(charSequence, charSequence2)) {
                    c3929c.m11362d(15, new C4193a(i28));
                }
                if (num4 != null) {
                    c3929c.m11362d(11, new C4193a(i28));
                }
                if (num5 != null) {
                    C4193a c4193a12 = new C4193a(i28);
                    z25 = true;
                    c3929c.m11362d(1, c4193a12);
                } else {
                    z25 = true;
                }
                playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
                if (playbackStateCompat != null) {
                    i29 = 7;
                    if (playbackStateCompat.f2270a == 7) {
                        z26 = z25;
                    }
                    if (playbackStateCompat3 == null) {
                        z27 = z24;
                    } else {
                        z27 = z24;
                    }
                    if (z26) {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    } else {
                        c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                        i31 = 3;
                        c3929c.m11362d(10, new C4193a(i31));
                        if (c1030k0M12040j != null) {
                            c3929c.m11362d(10, new C4193a(i31));
                        }
                    }
                    if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                        c3929c.m11362d(14, new C4193a(i31));
                    }
                    if (c4599p1.f22664y != i19) {
                        c3929c.m11362d(4, new C4193a(i31));
                    }
                    if (c4599p1.f22659t != z16) {
                        c3929c.m11362d(5, new C4193a(i31));
                    }
                    if (c4599p1.f22661v != z21) {
                        c3929c.m11362d(7, new C4193a(i31));
                    }
                    if (!c4599p1.f22646g.equals(c1032l3)) {
                        c3929c.m11362d(12, new C4193a(i31));
                    }
                    if (c4599p1.f22647h != i26) {
                        c3929c.m11362d(8, new C4193a(i31));
                    }
                    if (c4599p1.f22648i != z22) {
                        c3929c.m11362d(9, new C4193a(i31));
                    }
                    if (!c4599p1.f22654o.equals(c1009c)) {
                        c3929c.m11362d(20, new C4193a(i31));
                    }
                    if (!c4599p1.f22656q.equals(c1021g)) {
                        c3929c.m11362d(29, new C4193a(i31));
                    }
                    if (c4599p1.f22657r == i22) {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    } else {
                        i32 = 3;
                        c3929c.m11362d(30, new C4193a(i32));
                    }
                    if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                        c3929c.m11362d(13, new C4193a(i32));
                    }
                    if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z31 = z25;
                        } else {
                            z31 = z24;
                        }
                        AbstractC3927a.m11354e(z31);
                        interfaceC4600q.getClass();
                    }
                    if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z29 = z25;
                        } else {
                            z29 = z24;
                        }
                        AbstractC3927a.m11354e(z29);
                        interfaceC4600q.getClass();
                        InterfaceC4600q.m12051b();
                    }
                    if (c4611v1 != null) {
                        if (Looper.myLooper() == handler.getLooper()) {
                            z28 = z25;
                        } else {
                            z28 = z24;
                        }
                        AbstractC3927a.m11354e(z28);
                        interfaceC4600q.getClass();
                    }
                    c3929c.m11361c();
                }
                i29 = 7;
                z26 = z24;
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            c1009c2 = C1009c.f4242f;
            c1009c = c1009c2;
            if (playbackStateCompat3 != null) {
                switch (playbackStateCompat3.f2270a) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        z16 = true;
                        break;
                    case 7:
                    case 8:
                    default:
                        z16 = false;
                        break;
                }
            } else {
                z16 = false;
            }
            if (playbackStateCompat3 == null) {
                c1032l1 = c1032l0;
                i17 = 1;
            } else {
                i18 = playbackStateCompat3.f2270a;
                switch (i18) {
                    case 0:
                    case 1:
                    case 7:
                    case 8:
                        c1032l1 = c1032l0;
                        i17 = 1;
                        break;
                    case 2:
                        c1032l1 = c1032l0;
                        long jM12034d18 = AbstractC4594n.m12034d(mediaMetadataCompat);
                        if (jM12034d18 != -9223372036854775807L) {
                        }
                        break;
                    case 3:
                        c1032l1 = c1032l0;
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        c1032l1 = c1032l0;
                        i17 = 2;
                        break;
                    default:
                        throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                }
            }
            i19 = i17;
            if (playbackStateCompat3 == null) {
                z17 = false;
            } else {
                z17 = true;
            }
            if (c5068o2 == null) {
                c1021gM1056b = C1021g.f4466e;
            } else {
                if (c5068o2.f23804a == 2) {
                    i21 = 1;
                } else {
                    i21 = 0;
                }
                C0371k c0371k13 = new C0371k(i21);
                c0371k13.f1677d = c5068o2.f23807d;
                if (i21 == 0) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                AbstractC3927a.m11352c(z18);
                c0371k13.f1678e = volumeControlId;
                c1021gM1056b = c0371k13.m1056b();
            }
            c1021g = c1021gM1056b;
            if (c5068o2 == null) {
                i22 = 0;
            } else {
                i22 = c5068o2.f23808e;
            }
            if (c5068o2 == null) {
                z19 = false;
            } else {
                z19 = true;
            }
            C4599p0 c4599p15 = (C4599p0) c0179d4.f523b;
            long j21118 = c4599p15.f22635A;
            long j21119 = c4599p15.f22636B;
            long j211110 = c4599p15.f22637C;
            Bundle bundle17 = (Bundle) c4581g0.f22558H;
            i23 = i15;
            if (i23 >= c4603r3.mo2591g()) {
                c1010c1 = null;
            } else {
                c1010c1 = c4603r3.m12054i(i23).f22666a;
            }
            if (z15) {
                i24 = 0;
            } else {
                i24 = -1;
            }
            if (z15) {
                i25 = 0;
            } else {
                i25 = -1;
            }
            C4613w0 c4613w12 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c6, jM12033c6, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a8, iMax, jM12031a9, -9223372036854775807L, jM12034d, jM12031a8);
            C1036n0 c1036n12 = C4613w0.f22728k;
            C1032l0 c1032l16 = c1032l1;
            i26 = i13;
            c4599p0 = new C4599p0(c1030k0M12040j3, 0, c4613w12, c1036n12, c1036n12, 0, c1032l16, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j21118, j21119, j211110, C1017e1.f4372b, C1011c1.f4266C);
            c1032l2 = c1032l16;
            z21 = z17;
            c1034m2 = c1034m1;
            c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle17, c4611v0);
            c4581g1 = c4614x.f22760k;
            c0179d2 = c4614x.f22762m;
            j14 = c4604s.f22677e;
            zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
            boolean zM2600h14 = c4603r3.m2600h();
            if (zM2600h) {
                if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
            } else if (zM2600h) {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            } else {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            }
            Pair pairCreate13 = Pair.create(num2, num);
            num4 = (Integer) pairCreate13.first;
            num5 = (Integer) pairCreate13.second;
            c4581g2 = c4614x.f22760k;
            c0179d3 = c4614x.f22762m;
            if (c4581g2 != c4581g0) {
                c4614x.f22760k = new C4581g0(c4581g0);
            }
            c4614x.f22761l = c4614x.f22760k;
            c4614x.f22762m = c0179d;
            if (z9) {
                c4604s.m12055a();
                if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z32 = true;
                    } else {
                        z32 = false;
                    }
                    AbstractC3927a.m11354e(z32);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                    return;
                }
                return;
            }
            c4599p1 = (C4599p0) c0179d3.f523b;
            AbstractC1054w0 abstractC1054w12 = c4599p1.f22649j;
            c4611v1 = (C4611v0) c0179d.f527f;
            zEquals = abstractC1054w12.equals(c4603r3);
            c3929c = c4614x.f22753d;
            if (zEquals) {
                i28 = 3;
                z24 = false;
                c3929c.m11362d(0, new C4193a(i28));
            } else {
                i28 = 3;
                z24 = false;
            }
            charSequence = (CharSequence) c4581g2.f22565s;
            int i419 = AbstractC3933g.f20530a;
            if (!Objects.equals(charSequence, charSequence2)) {
                c3929c.m11362d(15, new C4193a(i28));
            }
            if (num4 != null) {
                c3929c.m11362d(11, new C4193a(i28));
            }
            if (num5 != null) {
                C4193a c4193a13 = new C4193a(i28);
                z25 = true;
                c3929c.m11362d(1, c4193a13);
            } else {
                z25 = true;
            }
            playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
            if (playbackStateCompat != null) {
                i29 = 7;
                if (playbackStateCompat.f2270a == 7) {
                    z26 = z25;
                }
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            i29 = 7;
            z26 = z24;
            if (playbackStateCompat3 == null) {
                z27 = z24;
            } else {
                z27 = z24;
            }
            if (z26) {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            } else {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            }
            if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                c3929c.m11362d(14, new C4193a(i31));
            }
            if (c4599p1.f22664y != i19) {
                c3929c.m11362d(4, new C4193a(i31));
            }
            if (c4599p1.f22659t != z16) {
                c3929c.m11362d(5, new C4193a(i31));
            }
            if (c4599p1.f22661v != z21) {
                c3929c.m11362d(7, new C4193a(i31));
            }
            if (!c4599p1.f22646g.equals(c1032l3)) {
                c3929c.m11362d(12, new C4193a(i31));
            }
            if (c4599p1.f22647h != i26) {
                c3929c.m11362d(8, new C4193a(i31));
            }
            if (c4599p1.f22648i != z22) {
                c3929c.m11362d(9, new C4193a(i31));
            }
            if (!c4599p1.f22654o.equals(c1009c)) {
                c3929c.m11362d(20, new C4193a(i31));
            }
            if (!c4599p1.f22656q.equals(c1021g)) {
                c3929c.m11362d(29, new C4193a(i31));
            }
            if (c4599p1.f22657r == i22) {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            } else {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            }
            if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                c3929c.m11362d(13, new C4193a(i32));
            }
            if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z31 = z25;
                } else {
                    z31 = z24;
                }
                AbstractC3927a.m11354e(z31);
                interfaceC4600q.getClass();
            }
            if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z29 = z25;
                } else {
                    z29 = z24;
                }
                AbstractC3927a.m11354e(z29);
                interfaceC4600q.getClass();
                InterfaceC4600q.m12051b();
            }
            if (c4611v1 != null) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z28 = z25;
                } else {
                    z28 = z24;
                }
                AbstractC3927a.m11354e(z28);
                interfaceC4600q.getClass();
            }
            c3929c.m11361c();
        }
        c1034m1 = c1034m0;
        if (playbackStateCompat3 == null) {
            c1032l0 = C1032l0.f4532c;
        } else {
            c1032l0 = new C1032l0(playbackStateCompat3.f2273d);
        }
        if (c5068o2 == null) {
            AudioAttributes audioAttributes8 = c5055b.f23784a.f23783a;
            audioAttributes8.getClass();
            int contentType8 = audioAttributes8.getContentType();
            audioAttributes8.getClass();
            int flags9 = audioAttributes8.getFlags();
            audioAttributes8.getClass();
            c1009c = new C1009c(contentType8, flags9, audioAttributes8.getUsage(), 1, 0);
            if (playbackStateCompat3 != null) {
                switch (playbackStateCompat3.f2270a) {
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        z16 = true;
                        break;
                    case 7:
                    case 8:
                    default:
                        z16 = false;
                        break;
                }
            } else {
                z16 = false;
            }
            if (playbackStateCompat3 == null) {
                c1032l1 = c1032l0;
                i17 = 1;
            } else {
                i18 = playbackStateCompat3.f2270a;
                switch (i18) {
                    case 0:
                    case 1:
                    case 7:
                    case 8:
                        c1032l1 = c1032l0;
                        i17 = 1;
                        break;
                    case 2:
                        c1032l1 = c1032l0;
                        long jM12034d19 = AbstractC4594n.m12034d(mediaMetadataCompat);
                        if (jM12034d19 != -9223372036854775807L) {
                        }
                        break;
                    case 3:
                        c1032l1 = c1032l0;
                        break;
                    case 4:
                    case 5:
                    case 6:
                    case 9:
                    case 10:
                    case 11:
                        c1032l1 = c1032l0;
                        i17 = 2;
                        break;
                    default:
                        throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
                }
            }
            i19 = i17;
            if (playbackStateCompat3 == null) {
                z17 = false;
            } else {
                z17 = true;
            }
            if (c5068o2 == null) {
                c1021gM1056b = C1021g.f4466e;
            } else {
                if (c5068o2.f23804a == 2) {
                    i21 = 1;
                } else {
                    i21 = 0;
                }
                C0371k c0371k14 = new C0371k(i21);
                c0371k14.f1677d = c5068o2.f23807d;
                if (i21 == 0) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                AbstractC3927a.m11352c(z18);
                c0371k14.f1678e = volumeControlId;
                c1021gM1056b = c0371k14.m1056b();
            }
            c1021g = c1021gM1056b;
            if (c5068o2 == null) {
                i22 = 0;
            } else {
                i22 = c5068o2.f23808e;
            }
            if (c5068o2 == null) {
                z19 = false;
            } else {
                z19 = true;
            }
            C4599p0 c4599p16 = (C4599p0) c0179d4.f523b;
            long j211111 = c4599p16.f22635A;
            long j211112 = c4599p16.f22636B;
            long j211113 = c4599p16.f22637C;
            Bundle bundle18 = (Bundle) c4581g0.f22558H;
            i23 = i15;
            if (i23 >= c4603r3.mo2591g()) {
                c1010c1 = null;
            } else {
                c1010c1 = c4603r3.m12054i(i23).f22666a;
            }
            if (z15) {
                i24 = 0;
            } else {
                i24 = -1;
            }
            if (z15) {
                i25 = 0;
            } else {
                i25 = -1;
            }
            C4613w0 c4613w13 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c6, jM12033c6, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a8, iMax, jM12031a9, -9223372036854775807L, jM12034d, jM12031a8);
            C1036n0 c1036n13 = C4613w0.f22728k;
            C1032l0 c1032l17 = c1032l1;
            i26 = i13;
            c4599p0 = new C4599p0(c1030k0M12040j3, 0, c4613w13, c1036n13, c1036n13, 0, c1032l17, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j211111, j211112, j211113, C1017e1.f4372b, C1011c1.f4266C);
            c1032l2 = c1032l17;
            z21 = z17;
            c1034m2 = c1034m1;
            c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle18, c4611v0);
            c4581g1 = c4614x.f22760k;
            c0179d2 = c4614x.f22762m;
            j14 = c4604s.f22677e;
            zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
            boolean zM2600h15 = c4603r3.m2600h();
            if (zM2600h) {
                if (zM2600h) {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                } else {
                    c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                    if (c1010c0M12049c == null) {
                        throw new IllegalStateException();
                    }
                    c4601q1 = c4603r3.f22672f;
                    if (c4601q1 == null) {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    } else {
                        z22 = z14;
                        i27 = 0;
                        while (true) {
                            abstractC0220f4 = c4603r3.f22671e;
                            c1032l3 = c1032l2;
                            if (i27 >= abstractC0220f4.size()) {
                                z23 = false;
                            } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                                z23 = true;
                            } else {
                                i27++;
                                c1032l2 = c1032l3;
                            }
                        }
                    }
                    if (!z23) {
                        num2 = 4;
                        num = 3;
                    } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                        jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                        jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                        if (jM12033c2 == 0) {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        } else {
                            if (Math.abs(jM12033c - jM12033c2) > 100) {
                                num2 = 5;
                            } else {
                                num2 = null;
                            }
                            num3 = null;
                        }
                        num = num3;
                    } else {
                        num = 1;
                        num2 = 0;
                    }
                }
            } else if (zM2600h) {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            } else {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            }
            Pair pairCreate14 = Pair.create(num2, num);
            num4 = (Integer) pairCreate14.first;
            num5 = (Integer) pairCreate14.second;
            c4581g2 = c4614x.f22760k;
            c0179d3 = c4614x.f22762m;
            if (c4581g2 != c4581g0) {
                c4614x.f22760k = new C4581g0(c4581g0);
            }
            c4614x.f22761l = c4614x.f22760k;
            c4614x.f22762m = c0179d;
            if (z9) {
                c4604s.m12055a();
                if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z32 = true;
                    } else {
                        z32 = false;
                    }
                    AbstractC3927a.m11354e(z32);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                    return;
                }
                return;
            }
            c4599p1 = (C4599p0) c0179d3.f523b;
            AbstractC1054w0 abstractC1054w13 = c4599p1.f22649j;
            c4611v1 = (C4611v0) c0179d.f527f;
            zEquals = abstractC1054w13.equals(c4603r3);
            c3929c = c4614x.f22753d;
            if (zEquals) {
                i28 = 3;
                z24 = false;
                c3929c.m11362d(0, new C4193a(i28));
            } else {
                i28 = 3;
                z24 = false;
            }
            charSequence = (CharSequence) c4581g2.f22565s;
            int i4110 = AbstractC3933g.f20530a;
            if (!Objects.equals(charSequence, charSequence2)) {
                c3929c.m11362d(15, new C4193a(i28));
            }
            if (num4 != null) {
                c3929c.m11362d(11, new C4193a(i28));
            }
            if (num5 != null) {
                C4193a c4193a14 = new C4193a(i28);
                z25 = true;
                c3929c.m11362d(1, c4193a14);
            } else {
                z25 = true;
            }
            playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
            if (playbackStateCompat != null) {
                i29 = 7;
                if (playbackStateCompat.f2270a == 7) {
                    z26 = z25;
                }
                if (playbackStateCompat3 == null) {
                    z27 = z24;
                } else {
                    z27 = z24;
                }
                if (z26) {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                } else {
                    c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                    i31 = 3;
                    c3929c.m11362d(10, new C4193a(i31));
                    if (c1030k0M12040j != null) {
                        c3929c.m11362d(10, new C4193a(i31));
                    }
                }
                if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                    c3929c.m11362d(14, new C4193a(i31));
                }
                if (c4599p1.f22664y != i19) {
                    c3929c.m11362d(4, new C4193a(i31));
                }
                if (c4599p1.f22659t != z16) {
                    c3929c.m11362d(5, new C4193a(i31));
                }
                if (c4599p1.f22661v != z21) {
                    c3929c.m11362d(7, new C4193a(i31));
                }
                if (!c4599p1.f22646g.equals(c1032l3)) {
                    c3929c.m11362d(12, new C4193a(i31));
                }
                if (c4599p1.f22647h != i26) {
                    c3929c.m11362d(8, new C4193a(i31));
                }
                if (c4599p1.f22648i != z22) {
                    c3929c.m11362d(9, new C4193a(i31));
                }
                if (!c4599p1.f22654o.equals(c1009c)) {
                    c3929c.m11362d(20, new C4193a(i31));
                }
                if (!c4599p1.f22656q.equals(c1021g)) {
                    c3929c.m11362d(29, new C4193a(i31));
                }
                if (c4599p1.f22657r == i22) {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                } else {
                    i32 = 3;
                    c3929c.m11362d(30, new C4193a(i32));
                }
                if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                    c3929c.m11362d(13, new C4193a(i32));
                }
                if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z31 = z25;
                    } else {
                        z31 = z24;
                    }
                    AbstractC3927a.m11354e(z31);
                    interfaceC4600q.getClass();
                }
                if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z29 = z25;
                    } else {
                        z29 = z24;
                    }
                    AbstractC3927a.m11354e(z29);
                    interfaceC4600q.getClass();
                    InterfaceC4600q.m12051b();
                }
                if (c4611v1 != null) {
                    if (Looper.myLooper() == handler.getLooper()) {
                        z28 = z25;
                    } else {
                        z28 = z24;
                    }
                    AbstractC3927a.m11354e(z28);
                    interfaceC4600q.getClass();
                }
                c3929c.m11361c();
            }
            i29 = 7;
            z26 = z24;
            if (playbackStateCompat3 == null) {
                z27 = z24;
            } else {
                z27 = z24;
            }
            if (z26) {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            } else {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            }
            if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                c3929c.m11362d(14, new C4193a(i31));
            }
            if (c4599p1.f22664y != i19) {
                c3929c.m11362d(4, new C4193a(i31));
            }
            if (c4599p1.f22659t != z16) {
                c3929c.m11362d(5, new C4193a(i31));
            }
            if (c4599p1.f22661v != z21) {
                c3929c.m11362d(7, new C4193a(i31));
            }
            if (!c4599p1.f22646g.equals(c1032l3)) {
                c3929c.m11362d(12, new C4193a(i31));
            }
            if (c4599p1.f22647h != i26) {
                c3929c.m11362d(8, new C4193a(i31));
            }
            if (c4599p1.f22648i != z22) {
                c3929c.m11362d(9, new C4193a(i31));
            }
            if (!c4599p1.f22654o.equals(c1009c)) {
                c3929c.m11362d(20, new C4193a(i31));
            }
            if (!c4599p1.f22656q.equals(c1021g)) {
                c3929c.m11362d(29, new C4193a(i31));
            }
            if (c4599p1.f22657r == i22) {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            } else {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            }
            if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                c3929c.m11362d(13, new C4193a(i32));
            }
            if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z31 = z25;
                } else {
                    z31 = z24;
                }
                AbstractC3927a.m11354e(z31);
                interfaceC4600q.getClass();
            }
            if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z29 = z25;
                } else {
                    z29 = z24;
                }
                AbstractC3927a.m11354e(z29);
                interfaceC4600q.getClass();
                InterfaceC4600q.m12051b();
            }
            if (c4611v1 != null) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z28 = z25;
                } else {
                    z28 = z24;
                }
                AbstractC3927a.m11354e(z28);
                interfaceC4600q.getClass();
            }
            c3929c.m11361c();
        }
        c1009c2 = C1009c.f4242f;
        c1009c = c1009c2;
        if (playbackStateCompat3 != null) {
            switch (playbackStateCompat3.f2270a) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    z16 = true;
                    break;
                case 7:
                case 8:
                default:
                    z16 = false;
                    break;
            }
        } else {
            z16 = false;
        }
        if (playbackStateCompat3 == null) {
            c1032l1 = c1032l0;
            i17 = 1;
        } else {
            i18 = playbackStateCompat3.f2270a;
            switch (i18) {
                case 0:
                case 1:
                case 7:
                case 8:
                    c1032l1 = c1032l0;
                    i17 = 1;
                    break;
                case 2:
                    c1032l1 = c1032l0;
                    long jM12034d110 = AbstractC4594n.m12034d(mediaMetadataCompat);
                    if (jM12034d110 != -9223372036854775807L) {
                    }
                    break;
                case 3:
                    c1032l1 = c1032l0;
                    break;
                case 4:
                case 5:
                case 6:
                case 9:
                case 10:
                case 11:
                    c1032l1 = c1032l0;
                    i17 = 2;
                    break;
                default:
                    throw new C4592m("Invalid state of PlaybackStateCompat: " + i18);
            }
        }
        i19 = i17;
        if (playbackStateCompat3 == null) {
            z17 = false;
        } else {
            z17 = true;
        }
        if (c5068o2 == null) {
            c1021gM1056b = C1021g.f4466e;
        } else {
            if (c5068o2.f23804a == 2) {
                i21 = 1;
            } else {
                i21 = 0;
            }
            C0371k c0371k15 = new C0371k(i21);
            c0371k15.f1677d = c5068o2.f23807d;
            if (i21 == 0) {
                z18 = true;
            } else {
                z18 = true;
            }
            AbstractC3927a.m11352c(z18);
            c0371k15.f1678e = volumeControlId;
            c1021gM1056b = c0371k15.m1056b();
        }
        c1021g = c1021gM1056b;
        if (c5068o2 == null) {
            i22 = 0;
        } else {
            i22 = c5068o2.f23808e;
        }
        if (c5068o2 == null) {
            z19 = false;
        } else {
            z19 = true;
        }
        C4599p0 c4599p17 = (C4599p0) c0179d4.f523b;
        long j211114 = c4599p17.f22635A;
        long j211115 = c4599p17.f22636B;
        long j211116 = c4599p17.f22637C;
        Bundle bundle19 = (Bundle) c4581g0.f22558H;
        i23 = i15;
        if (i23 >= c4603r3.mo2591g()) {
            c1010c1 = null;
        } else {
            c1010c1 = c4603r3.m12054i(i23).f22666a;
        }
        if (z15) {
            i24 = 0;
        } else {
            i24 = -1;
        }
        if (z15) {
            i25 = 0;
        } else {
            i25 = -1;
        }
        C4613w0 c4613w14 = new C4613w0(new C1036n0(i23, c1010c1, i23, jM12033c6, jM12033c6, i24, i25), z15, SystemClock.elapsedRealtime(), jM12034d, jM12031a8, iMax, jM12031a9, -9223372036854775807L, jM12034d, jM12031a8);
        C1036n0 c1036n14 = C4613w0.f22728k;
        C1032l0 c1032l18 = c1032l1;
        i26 = i13;
        c4599p0 = new C4599p0(c1030k0M12040j3, 0, c4613w14, c1036n14, c1036n14, 0, c1032l18, i26, z14, C1020f1.f4459d, c4603r3, 0, c1019f2, 1.0f, c1009c, C1552b.f6351b, c1021g, i22, z19, z16, 1, 0, i19, z17, false, c1019f0, j211114, j211115, j211116, C1017e1.f4372b, C1011c1.f4266C);
        c1032l2 = c1032l18;
        z21 = z17;
        c1034m2 = c1034m1;
        c0179d = new C0179d(c4599p0, c4609u1, c1034m2, abstractC0220f3, bundle19, c4611v0);
        c4581g1 = c4614x.f22760k;
        c0179d2 = c4614x.f22762m;
        j14 = c4604s.f22677e;
        zM2600h = ((C4599p0) c0179d2.f523b).f22649j.m2600h();
        boolean zM2600h16 = c4603r3.m2600h();
        if (zM2600h) {
            if (zM2600h) {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            } else {
                c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
                if (c1010c0M12049c == null) {
                    throw new IllegalStateException();
                }
                c4601q1 = c4603r3.f22672f;
                if (c4601q1 == null) {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                } else {
                    z22 = z14;
                    i27 = 0;
                    while (true) {
                        abstractC0220f4 = c4603r3.f22671e;
                        c1032l3 = c1032l2;
                        if (i27 >= abstractC0220f4.size()) {
                            z23 = false;
                        } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                            z23 = true;
                        } else {
                            i27++;
                            c1032l2 = c1032l3;
                        }
                    }
                }
                if (!z23) {
                    num2 = 4;
                    num = 3;
                } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                    jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                    jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                    if (jM12033c2 == 0) {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    } else {
                        if (Math.abs(jM12033c - jM12033c2) > 100) {
                            num2 = 5;
                        } else {
                            num2 = null;
                        }
                        num3 = null;
                    }
                    num = num3;
                } else {
                    num = 1;
                    num2 = 0;
                }
            }
        } else if (zM2600h) {
            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
            if (c1010c0M12049c == null) {
                throw new IllegalStateException();
            }
            c4601q1 = c4603r3.f22672f;
            if (c4601q1 == null) {
                z22 = z14;
                i27 = 0;
                while (true) {
                    abstractC0220f4 = c4603r3.f22671e;
                    c1032l3 = c1032l2;
                    if (i27 >= abstractC0220f4.size()) {
                        z23 = false;
                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                        z23 = true;
                    } else {
                        i27++;
                        c1032l2 = c1032l3;
                    }
                }
            } else {
                z22 = z14;
                i27 = 0;
                while (true) {
                    abstractC0220f4 = c4603r3.f22671e;
                    c1032l3 = c1032l2;
                    if (i27 >= abstractC0220f4.size()) {
                        z23 = false;
                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                        z23 = true;
                    } else {
                        i27++;
                        c1032l2 = c1032l3;
                    }
                }
            }
            if (!z23) {
                num2 = 4;
                num = 3;
            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                if (jM12033c2 == 0) {
                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                        num2 = 5;
                    } else {
                        num2 = null;
                    }
                    num3 = null;
                } else {
                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                        num2 = 5;
                    } else {
                        num2 = null;
                    }
                    num3 = null;
                }
                num = num3;
            } else {
                num = 1;
                num2 = 0;
            }
        } else {
            c1010c0M12049c = ((C4599p0) c0179d2.f523b).m12049c();
            if (c1010c0M12049c == null) {
                throw new IllegalStateException();
            }
            c4601q1 = c4603r3.f22672f;
            if (c4601q1 == null) {
                z22 = z14;
                i27 = 0;
                while (true) {
                    abstractC0220f4 = c4603r3.f22671e;
                    c1032l3 = c1032l2;
                    if (i27 >= abstractC0220f4.size()) {
                        z23 = false;
                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                        z23 = true;
                    } else {
                        i27++;
                        c1032l2 = c1032l3;
                    }
                }
            } else {
                z22 = z14;
                i27 = 0;
                while (true) {
                    abstractC0220f4 = c4603r3.f22671e;
                    c1032l3 = c1032l2;
                    if (i27 >= abstractC0220f4.size()) {
                        z23 = false;
                    } else if (c1010c0M12049c.equals(((C4601q0) abstractC0220f4.get(i27)).f22666a)) {
                        z23 = true;
                    } else {
                        i27++;
                        c1032l2 = c1032l3;
                    }
                }
            }
            if (!z23) {
                num2 = 4;
                num = 3;
            } else if (c1010c0M12049c.equals(c4599p0.m12049c())) {
                jM12033c = AbstractC4594n.m12033c((PlaybackStateCompat) c4581g1.f22562d, (MediaMetadataCompat) c4581g1.f22563e, j14);
                jM12033c2 = AbstractC4594n.m12033c(playbackStateCompat3, mediaMetadataCompat, j14);
                if (jM12033c2 == 0) {
                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                        num2 = 5;
                    } else {
                        num2 = null;
                    }
                    num3 = null;
                } else {
                    if (Math.abs(jM12033c - jM12033c2) > 100) {
                        num2 = 5;
                    } else {
                        num2 = null;
                    }
                    num3 = null;
                }
                num = num3;
            } else {
                num = 1;
                num2 = 0;
            }
        }
        Pair pairCreate15 = Pair.create(num2, num);
        num4 = (Integer) pairCreate15.first;
        num5 = (Integer) pairCreate15.second;
        c4581g2 = c4614x.f22760k;
        c0179d3 = c4614x.f22762m;
        if (c4581g2 != c4581g0) {
            c4614x.f22760k = new C4581g0(c4581g0);
        }
        c4614x.f22761l = c4614x.f22760k;
        c4614x.f22762m = c0179d;
        if (z9) {
            c4604s.m12055a();
            if (((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z32 = true;
                } else {
                    z32 = false;
                }
                AbstractC3927a.m11354e(z32);
                interfaceC4600q.getClass();
                InterfaceC4600q.m12051b();
                return;
            }
            return;
        }
        c4599p1 = (C4599p0) c0179d3.f523b;
        AbstractC1054w0 abstractC1054w14 = c4599p1.f22649j;
        c4611v1 = (C4611v0) c0179d.f527f;
        zEquals = abstractC1054w14.equals(c4603r3);
        c3929c = c4614x.f22753d;
        if (zEquals) {
            i28 = 3;
            z24 = false;
            c3929c.m11362d(0, new C4193a(i28));
        } else {
            i28 = 3;
            z24 = false;
        }
        charSequence = (CharSequence) c4581g2.f22565s;
        int i4111 = AbstractC3933g.f20530a;
        if (!Objects.equals(charSequence, charSequence2)) {
            c3929c.m11362d(15, new C4193a(i28));
        }
        if (num4 != null) {
            c3929c.m11362d(11, new C4193a(i28));
        }
        if (num5 != null) {
            C4193a c4193a15 = new C4193a(i28);
            z25 = true;
            c3929c.m11362d(1, c4193a15);
        } else {
            z25 = true;
        }
        playbackStateCompat = (PlaybackStateCompat) c4581g2.f22562d;
        if (playbackStateCompat != null) {
            i29 = 7;
            if (playbackStateCompat.f2270a == 7) {
                z26 = z25;
            }
            if (playbackStateCompat3 == null) {
                z27 = z24;
            } else {
                z27 = z24;
            }
            if (z26) {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            } else {
                c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
                i31 = 3;
                c3929c.m11362d(10, new C4193a(i31));
                if (c1030k0M12040j != null) {
                    c3929c.m11362d(10, new C4193a(i31));
                }
            }
            if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
                c3929c.m11362d(14, new C4193a(i31));
            }
            if (c4599p1.f22664y != i19) {
                c3929c.m11362d(4, new C4193a(i31));
            }
            if (c4599p1.f22659t != z16) {
                c3929c.m11362d(5, new C4193a(i31));
            }
            if (c4599p1.f22661v != z21) {
                c3929c.m11362d(7, new C4193a(i31));
            }
            if (!c4599p1.f22646g.equals(c1032l3)) {
                c3929c.m11362d(12, new C4193a(i31));
            }
            if (c4599p1.f22647h != i26) {
                c3929c.m11362d(8, new C4193a(i31));
            }
            if (c4599p1.f22648i != z22) {
                c3929c.m11362d(9, new C4193a(i31));
            }
            if (!c4599p1.f22654o.equals(c1009c)) {
                c3929c.m11362d(20, new C4193a(i31));
            }
            if (!c4599p1.f22656q.equals(c1021g)) {
                c3929c.m11362d(29, new C4193a(i31));
            }
            if (c4599p1.f22657r == i22) {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            } else {
                i32 = 3;
                c3929c.m11362d(30, new C4193a(i32));
            }
            if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
                c3929c.m11362d(13, new C4193a(i32));
            }
            if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z31 = z25;
                } else {
                    z31 = z24;
                }
                AbstractC3927a.m11354e(z31);
                interfaceC4600q.getClass();
            }
            if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z29 = z25;
                } else {
                    z29 = z24;
                }
                AbstractC3927a.m11354e(z29);
                interfaceC4600q.getClass();
                InterfaceC4600q.m12051b();
            }
            if (c4611v1 != null) {
                if (Looper.myLooper() == handler.getLooper()) {
                    z28 = z25;
                } else {
                    z28 = z24;
                }
                AbstractC3927a.m11354e(z28);
                interfaceC4600q.getClass();
            }
            c3929c.m11361c();
        }
        i29 = 7;
        z26 = z24;
        if (playbackStateCompat3 == null) {
            z27 = z24;
        } else {
            z27 = z24;
        }
        if (z26) {
            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
            i31 = 3;
            c3929c.m11362d(10, new C4193a(i31));
            if (c1030k0M12040j != null) {
                c3929c.m11362d(10, new C4193a(i31));
            }
        } else {
            c1030k0M12040j = AbstractC4594n.m12040j(playbackStateCompat3);
            i31 = 3;
            c3929c.m11362d(10, new C4193a(i31));
            if (c1030k0M12040j != null) {
                c3929c.m11362d(10, new C4193a(i31));
            }
        }
        if (((MediaMetadataCompat) c4581g2.f22563e) != mediaMetadataCompat) {
            c3929c.m11362d(14, new C4193a(i31));
        }
        if (c4599p1.f22664y != i19) {
            c3929c.m11362d(4, new C4193a(i31));
        }
        if (c4599p1.f22659t != z16) {
            c3929c.m11362d(5, new C4193a(i31));
        }
        if (c4599p1.f22661v != z21) {
            c3929c.m11362d(7, new C4193a(i31));
        }
        if (!c4599p1.f22646g.equals(c1032l3)) {
            c3929c.m11362d(12, new C4193a(i31));
        }
        if (c4599p1.f22647h != i26) {
            c3929c.m11362d(8, new C4193a(i31));
        }
        if (c4599p1.f22648i != z22) {
            c3929c.m11362d(9, new C4193a(i31));
        }
        if (!c4599p1.f22654o.equals(c1009c)) {
            c3929c.m11362d(20, new C4193a(i31));
        }
        if (!c4599p1.f22656q.equals(c1021g)) {
            c3929c.m11362d(29, new C4193a(i31));
        }
        if (c4599p1.f22657r == i22) {
            i32 = 3;
            c3929c.m11362d(30, new C4193a(i32));
        } else {
            i32 = 3;
            c3929c.m11362d(30, new C4193a(i32));
        }
        if (!((C1034m0) c0179d3.f525d).equals(c1034m2)) {
            c3929c.m11362d(13, new C4193a(i32));
        }
        if (!((C4609u0) c0179d3.f524c).equals(c4609u1)) {
            if (Looper.myLooper() == handler.getLooper()) {
                z31 = z25;
            } else {
                z31 = z24;
            }
            AbstractC3927a.m11354e(z31);
            interfaceC4600q.getClass();
        }
        if (!((AbstractC0220f) c0179d3.f526e).equals(abstractC0220f3)) {
            if (Looper.myLooper() == handler.getLooper()) {
                z29 = z25;
            } else {
                z29 = z24;
            }
            AbstractC3927a.m11354e(z29);
            interfaceC4600q.getClass();
            InterfaceC4600q.m12051b();
        }
        if (c4611v1 != null) {
            if (Looper.myLooper() == handler.getLooper()) {
                z28 = z25;
            } else {
                z28 = z24;
            }
            AbstractC3927a.m11354e(z28);
            interfaceC4600q.getClass();
        }
        c3929c.m11361c();
    }

    /* JADX INFO: renamed from: j */
    public final void m12075j() {
        List list;
        if (this.f22758i || this.f22759j) {
            return;
        }
        this.f22759j = true;
        MediaController.PlaybackInfo playbackInfo = ((C5067n) this.f22756g.f22897b).f2286a.getPlaybackInfo();
        C5068o c5068o = playbackInfo != null ? new C5068o(playbackInfo.getPlaybackType(), new C5055b(new C5054a(playbackInfo.getAudioAttributes(), 0)), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()) : null;
        PlaybackStateCompat playbackStateCompatM12072g = m12072g(this.f22756g.m12131C());
        MediaMetadata metadata = ((C5067n) this.f22756g.f22897b).f2286a.getMetadata();
        MediaMetadataCompat mediaMetadataCompatM1539a = metadata != null ? MediaMetadataCompat.m1539a(metadata) : null;
        List<MediaSession.QueueItem> queue = ((C5067n) this.f22756g.f22897b).f2286a.getQueue();
        ArrayList arrayListM1541a = queue != null ? MediaSessionCompat$QueueItem.m1541a(queue) : null;
        if (arrayListM1541a == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : arrayListM1541a) {
                if (obj != null) {
                    arrayList.add(obj);
                }
            }
            list = arrayList;
        }
        m12074i(true, new C4581g0(c5068o, playbackStateCompatM12072g, mediaMetadataCompatM1539a, list, ((C5067n) this.f22756g.f22897b).f2286a.getQueueTitle(), this.f22756g.m12132D(), this.f22756g.m12133E(), ((C5067n) this.f22756g.f22897b).f2286a.getExtras()));
    }

    @Override // p139f5.InterfaceC4616y
    public final void release() {
        HashMap map = this.f22763n;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((C0578a) it.next()).m1547a();
        }
        map.clear();
        if (this.f22758i) {
            return;
        }
        this.f22758i = true;
        C0578a c0578a = this.f22757h;
        if (c0578a != null) {
            c0578a.m1547a();
            this.f22757h = null;
        }
        C4679l c4679l = this.f22756g;
        if (c4679l != null) {
            C4579f0 c4579f0 = this.f22754e;
            if (c4579f0 == null) {
                throw new IllegalArgumentException("callback must not be null");
            }
            if (((Set) c4679l.f22898c).remove(c4579f0)) {
                try {
                    ((C5067n) c4679l.f22897b).m1550b(c4579f0);
                    c4579f0.m12020j(null);
                } catch (Throwable th2) {
                    c4579f0.m12020j(null);
                    throw th2;
                }
            } else {
                Log.w("MediaControllerCompat", "the callback has never been registered");
            }
            c4579f0.f22555d.removeCallbacksAndMessages(null);
            this.f22756g = null;
        }
        this.f22759j = false;
        this.f22753d.m11363e();
    }
}
