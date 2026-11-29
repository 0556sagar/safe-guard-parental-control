package com.safeguard.parentalcontrol.geofence

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.google.android.gms.location.Geofence
import com.google.android.gms.location.GeofenceStatusCodes
import com.google.android.gms.location.GeofencingEvent

class GeofenceBroadcastReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val geofencingEvent = GeofencingEvent.fromIntent(intent) ?: return

        if (geofencingEvent.hasError()) {
            val errorMessage = GeofenceStatusCodes.getStatusCodeString(geofencingEvent.errorCode)
            Toast.makeText(context, "Geofence Error: $errorMessage", Toast.LENGTH_SHORT).show()
            return
        }

        val geofenceTransition = geofencingEvent.geofenceTransition

        when (geofenceTransition) {
            Geofence.GEOFENCE_TRANSITION_ENTER -> {
                val triggeringGeofences = geofencingEvent.triggeringGeofences ?: emptyList()
                for (geofence in triggeringGeofences) {
                    Toast.makeText(
                        context,
                        "Entered Safe Zone: ${geofence.requestId}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
            Geofence.GEOFENCE_TRANSITION_EXIT -> {
                val triggeringGeofences = geofencingEvent.triggeringGeofences ?: emptyList()
                for (geofence in triggeringGeofences) {
                    Toast.makeText(
                        context,
                        "Exited Safe Zone: ${geofence.requestId}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
