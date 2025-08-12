package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.common.images.ImageManager;
import com.google.android.gms.common.internal.Asserts;

final class zab implements Runnable {
    final /* synthetic */ ImageManager zaa;
    private final zag zab;

    public zab(ImageManager imageManager, zag zag) {
        this.zaa = imageManager;
        this.zab = zag;
    }

    public final void run() {
        Asserts.checkMainThread("LoadImageRunnable must be executed on the main thread");
        ImageManager.ImageReceiver imageReceiver = (ImageManager.ImageReceiver) this.zaa.zah.get(this.zab);
        if (imageReceiver != null) {
            ImageManager imageManager = this.zaa;
            imageManager.zah.remove(this.zab);
            imageReceiver.zac(this.zab);
        }
        zag zag = this.zab;
        zad zad = zag.zaa;
        Uri uri = zad.zaa;
        if (uri != null) {
            Long l2 = (Long) this.zaa.zaj.get(uri);
            if (l2 != null) {
                if (SystemClock.elapsedRealtime() - l2.longValue() < 3600000) {
                    zag = this.zab;
                } else {
                    ImageManager imageManager2 = this.zaa;
                    imageManager2.zaj.remove(zad.zaa);
                }
            }
            this.zab.zaa((Drawable) null, false, true, false);
            ImageManager imageManager3 = this.zaa;
            ImageManager.ImageReceiver imageReceiver2 = (ImageManager.ImageReceiver) imageManager3.zai.get(zad.zaa);
            if (imageReceiver2 == null) {
                ImageManager.ImageReceiver imageReceiver3 = new ImageManager.ImageReceiver(zad.zaa);
                ImageManager imageManager4 = this.zaa;
                imageManager4.zai.put(zad.zaa, imageReceiver3);
                imageReceiver2 = imageReceiver3;
            }
            imageReceiver2.zab(this.zab);
            zag zag2 = this.zab;
            if (!(zag2 instanceof zaf)) {
                this.zaa.zah.put(zag2, imageReceiver2);
            }
            synchronized (ImageManager.zaa) {
                try {
                    if (!ImageManager.zab.contains(zad.zaa)) {
                        ImageManager.zab.add(zad.zaa);
                        imageReceiver2.zad();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        ImageManager imageManager5 = this.zaa;
        zag.zab(imageManager5.zad, imageManager5.zag, true);
    }
}
