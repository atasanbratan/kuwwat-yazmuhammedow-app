package com.kuwwat.yazmuhammedow

import android.annotation.SuppressLint
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import java.util.concurrent.TimeUnit

/** Once a day posts the "poem of the day"; tapping it opens that poem. */
class DailyPoemWorker(context: Context, params: WorkerParameters) : Worker(context, params) {

    @SuppressLint("MissingPermission") // checked with areNotificationsEnabled()
    override fun doWork(): Result {
        val ctx = applicationContext
        val poems = Book.poems(ctx)
        val poem = poems[(System.currentTimeMillis() / TimeUnit.DAYS.toMillis(1) % poems.size).toInt()]
        val s = strings(Store(ctx).lang)
        val nm = NotificationManagerCompat.from(ctx)
        nm.createNotificationChannel(
            NotificationChannelCompat.Builder(CHANNEL, NotificationManagerCompat.IMPORTANCE_DEFAULT).setName(s.dailyPoem).build()
        )
        if (!nm.areNotificationsEnabled()) return Result.success()
        val open = PendingIntent.getActivity(
            ctx, 0,
            Intent(ctx, MainActivity::class.java).putExtra(EXTRA_POEM, poem.id),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )
        val notification = NotificationCompat.Builder(ctx, CHANNEL)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("${s.dailyPoem}: ${poem.title}")
            .setContentText(poem.firstLine)
            .setStyle(NotificationCompat.BigTextStyle().bigText(poem.text.substringBefore("\n\n")))
            .setContentIntent(open)
            .setAutoCancel(true)
            .build()
        nm.notify(1, notification)
        return Result.success()
    }

    companion object {
        private const val CHANNEL = "daily"
        private const val WORK = "daily-poem"

        fun set(context: Context, store: Store, on: Boolean) {
            store.daily = on
            val wm = WorkManager.getInstance(context)
            if (on) wm.enqueueUniquePeriodicWork(
                WORK, ExistingPeriodicWorkPolicy.KEEP,
                PeriodicWorkRequest.Builder(DailyPoemWorker::class.java, 1, TimeUnit.DAYS).build(),
            ) else wm.cancelUniqueWork(WORK)
        }
    }
}
