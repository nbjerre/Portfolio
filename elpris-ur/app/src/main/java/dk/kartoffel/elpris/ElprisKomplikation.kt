package dk.kartoffel.elpris

import android.app.PendingIntent
import android.content.Intent
import android.graphics.Color
import androidx.wear.watchface.complications.data.*
import androidx.wear.watchface.complications.datasource.ComplicationDataTimeline
import androidx.wear.watchface.complications.datasource.ComplicationRequest
import androidx.wear.watchface.complications.datasource.SuspendingTimelineComplicationDataSourceService
import androidx.wear.watchface.complications.datasource.TimeInterval
import androidx.wear.watchface.complications.datasource.TimelineEntry
import java.time.Instant

/**
 * Boksen på urskiven. Den henter ikke selv noget fra nettet: den læser de gemte priser
 * og giver uret en "tidsplan", så prisen skifter af sig selv hver time.
 */
class ElprisKomplikation : SuspendingTimelineComplicationDataSourceService() {

    override fun onComplicationActivated(complicationInstanceId: Int, type: ComplicationType) {
        PrisArbejder.planlaeg(this)
        PrisArbejder.hentNu(this)
    }

    override suspend fun onComplicationRequest(request: ComplicationRequest): ComplicationDataTimeline? {
        PrisArbejder.planlaeg(this)
        val timer = Priser.kommende(this)
        if (timer.isEmpty()) {
            PrisArbejder.hentNu(this)
            return ComplicationDataTimeline(lav(request.complicationType, emptyList()) ?: return null, emptyList())
        }
        val entries = timer.indices.mapNotNull { i ->
            val data = lav(request.complicationType, timer.drop(i)) ?: return@mapNotNull null
            TimelineEntry(TimeInterval(Instant.ofEpochMilli(timer[i].start),
                Instant.ofEpochMilli(timer[i].start + 3_600_000)), data)
        }
        return ComplicationDataTimeline(lav(request.complicationType, timer)!!, entries)
    }

    override fun getPreviewData(type: ComplicationType): ComplicationData? =
        lav(type, listOf(Time(0, 2.14), Time(1, 1.80), Time(2, 1.65)), med = false)

    private fun tryk(): PendingIntent = PendingIntent.getActivity(this, 0,
        Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE)

    private fun pil(nu: Double, naeste: Double?) = when {
        naeste == null -> ""
        naeste < nu - 0.05 -> "↓"
        naeste > nu + 0.05 -> "↑"
        else -> "→"
    }

    /** Laver boksens indhold, hvor timer[0] er "nu". */
    private fun lav(type: ComplicationType, timer: List<Time>, med: Boolean = true): ComplicationData? {
        val beskriv = PlainComplicationText.Builder("Elpris").build()
        if (timer.isEmpty()) {
            val t = PlainComplicationText.Builder("--").build()
            return when (type) {
                ComplicationType.SHORT_TEXT -> ShortTextComplicationData.Builder(t, beskriv).setTapAction(tryk()).build()
                ComplicationType.LONG_TEXT -> LongTextComplicationData.Builder(
                    PlainComplicationText.Builder("Elpris: henter...").build(), beskriv).setTapAction(tryk()).build()
                ComplicationType.RANGED_VALUE -> RangedValueComplicationData.Builder(0f, 0f, 1f, beskriv)
                    .setText(t).setTapAction(tryk()).build()
                else -> null
            }
        }
        val nu = timer[0].kr
        val naeste = timer.getOrNull(1)?.kr
        val tekst = PlainComplicationText.Builder(Priser.kr(nu)).build()
        val titel = PlainComplicationText.Builder(pil(nu, naeste) + (naeste?.let { Priser.kr(it) } ?: "kr")).build()
        return when (type) {
            ComplicationType.SHORT_TEXT -> ShortTextComplicationData.Builder(tekst, beskriv)
                .setTitle(titel).apply { if (med) setTapAction(tryk()) }.build()

            ComplicationType.RANGED_VALUE -> {
                // Buen viser, hvor dyr timen er i forhold til det næste døgn: grøn = billig, rød = dyr.
                val dogn = timer.take(24).map { it.kr }
                val min = dogn.min().toFloat()
                val max = maxOf(dogn.max().toFloat(), min + 0.01f)
                RangedValueComplicationData.Builder(nu.toFloat(), min, max, beskriv)
                    .setText(tekst).setTitle(PlainComplicationText.Builder(pil(nu, naeste)).build())
                    .setColorRamp(ColorRamp(intArrayOf(Color.rgb(76, 175, 80), Color.rgb(255, 193, 7), Color.rgb(244, 67, 54)), true))
                    .apply { if (med) setTapAction(tryk()) }.build()
            }

            ComplicationType.LONG_TEXT -> {
                val kl = java.time.format.DateTimeFormatter.ofPattern("HH")
                val resten = timer.drop(1).take(3).joinToString("  ") {
                    Instant.ofEpochMilli(it.start).atZone(Priser.DK).format(kl) + ": " + Priser.kr(it.kr)
                }
                LongTextComplicationData.Builder(
                    PlainComplicationText.Builder("Nu ${Priser.kr(nu)} kr  $resten").build(), beskriv)
                    .apply { if (med) setTapAction(tryk()) }.build()
            }
            else -> null
        }
    }
}
