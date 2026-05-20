package co.edu.unipiloto.startedservicesapp;

import android.app.IntentService;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

public class MiServicio extends IntentService {

    public static final String CHANNEL_ID = "canal_servicio";

    public MiServicio() {
        super("MiServicio");
    }

    @Override
    protected void onHandleIntent(@Nullable Intent intent) {

        Log.d("SERVICIO", "Servicio iniciado");

        crearCanalNotificacion();

        mostrarNotificacion();

        try {

            for (int i = 1; i <= 5; i++) {

                Log.d("SERVICIO",
                        "Proceso en ejecución: " + i);

                Thread.sleep(2000);
            }

        } catch (InterruptedException e) {

            e.printStackTrace();
        }

        Log.d("SERVICIO", "Servicio finalizado");
    }

    private void crearCanalNotificacion() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel =
                    new NotificationChannel(
                            CHANNEL_ID,
                            "Canal Servicio",
                            NotificationManager.IMPORTANCE_DEFAULT
                    );

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }
    }

    private void mostrarNotificacion() {

        Intent intent =
                new Intent(this, MainActivity.class);

        PendingIntent pendingIntent =
                PendingIntent.getActivity(
                        this,
                        0,
                        intent,
                        PendingIntent.FLAG_IMMUTABLE
                );

        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(
                        this,
                        CHANNEL_ID
                )
                        .setSmallIcon(android.R.drawable.ic_dialog_info)
                        .setContentTitle("Subsidio disponible")
                        .setContentText(
                                "El cliente recibió un nuevo subsidio de combustible"
                        )
                        .setPriority(
                                NotificationCompat.PRIORITY_DEFAULT
                        )
                        .setContentIntent(pendingIntent)
                        .setAutoCancel(true);

        NotificationManager manager =
                (NotificationManager)
                        getSystemService(NOTIFICATION_SERVICE);

        manager.notify(1, builder.build());
    }
}
