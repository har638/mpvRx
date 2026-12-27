package app.smoothplay

import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.roundToInt

/** Settings screen. Rows are built in code so the UI stays one small file. */
class SettingsActivity : AppCompatActivity() {
  private lateinit var settings: SettingsStore
  private lateinit var container: LinearLayout

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    setContentView(R.layout.activity_settings)
    settings = SettingsStore(this)
    container = findViewById(R.id.settings_container)
    populate()
  }

  private fun populate() {
    container.removeAllViews()

    section("Playback")
    switchRow(
      title = "Resume playback",
      summary = "Continue each video where you left off",
      checked = settings.resumeEnabled,
    ) { settings.resumeEnabled = it }
    switchRow(
      title = "Play next automatically",
      summary = "Move to the next video in the folder when one ends",
      checked = settings.autoNext,
    ) { settings.autoNext = it }
    switchRow(
      title = "Keep screen on",
      summary = "Stop the screen sleeping while a video plays",
      checked = settings.keepScreenOn,
    ) { settings.keepScreenOn = it }

    section("Video")
    choiceRow(
      title = "Video output",
      summary = settings.videoOutput.label,
      options = VideoOutputSetting.entries.map { it.label to it.name },
      currentValue = settings.videoOutput.name,
    ) { picked ->
      settings.videoOutput = VideoOutputSetting.fromName(picked)
      populate()
    }
    choiceRow(
      title = "Decoder",
      summary = settings.decoder.label,
      options = DecoderSetting.entries.map { it.label to it.name },
      currentValue = settings.decoder.name,
    ) { picked ->
      settings.decoder = DecoderSetting.fromName(picked)
      populate()
    }

    section("Controls & subtitles")
    val steps = listOf(5, 10, 15, 30)
    choiceRow(
      title = "Double-tap seek step",
      summary = "${settings.seekStepSeconds} seconds",
      options = steps.map { "$it seconds" to it.toString() },
      currentValue = settings.seekStepSeconds.toString(),
    ) { picked ->
      settings.seekStepSeconds = picked.toIntOrNull() ?: 10
      populate()
    }
    choiceRow(
      title = "Subtitle search language",
      summary = SubtitleLanguages.labelFor(settings.subtitleLanguage),
      options = SubtitleLanguages.choices.map { it.label to it.code },
      currentValue = settings.subtitleLanguage,
    ) { picked ->
      settings.subtitleLanguage = picked
      populate()
    }

    section("About")
    infoRow("Version", "1.0")
    infoRow("Video engine", "libmpv · OpenGL · hardware decode with software fallback")
    hintRow("Video output and decoder changes apply the next time you open the player.")
  }

  private fun section(title: String) {
    val view =
      TextView(this).apply {
        text = title
        textSize = 13f
        setTextColor(getColorCompat(R.color.accent))
        setPadding(0, dp(22), 0, dp(4))
      }
    container.addView(view)
  }

  private fun switchRow(
    title: String,
    summary: String?,
    checked: Boolean,
    onChange: (Boolean) -> Unit,
  ) {
    val row =
      LinearLayout(this).apply {
        orientation = LinearLayout.HORIZONTAL
        gravity = Gravity.CENTER_VERTICAL
        setPadding(0, dp(10), 0, dp(10))
      }
    val texts =
      LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        layoutParams =
          LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
      }
    texts.addView(rowLabel(title))
    summary?.let { texts.addView(rowSummary(it)) }
    row.addView(texts)
    row.addView(
      Switch(this).apply {
        contentDescription = title
        isChecked = checked
        setOnCheckedChangeListener { _, isChecked -> onChange(isChecked) }
      }
    )
    container.addView(row)
  }

  private fun choiceRow(
    title: String,
    summary: String?,
    options: List<Pair<String, String>>,
    currentValue: String,
    onPick: (String) -> Unit,
  ) {
    val row =
      LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(0, dp(10), 0, dp(10))
        isClickable = true
        isFocusable = true
        setBackgroundResource(dpClickableRipple())
        setOnClickListener { pick(title, options, currentValue, onPick) }
      }
    row.addView(rowLabel(title))
    summary?.let { row.addView(rowSummary(it)) }
    container.addView(row)
  }

  private fun infoRow(title: String, summary: String) {
    val row =
      LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(0, dp(10), 0, dp(10))
      }
    row.addView(rowLabel(title))
    row.addView(rowSummary(summary))
    container.addView(row)
  }

  private fun hintRow(text: String) {
    val view =
      TextView(this).apply {
        this.text = text
        textSize = 13f
        setTextColor(getColorCompat(R.color.text_secondary))
        setPadding(0, dp(16), 0, 0)
      }
    container.addView(view)
  }

  private fun pick(
    title: String,
    options: List<Pair<String, String>>,
    currentValue: String,
    onPick: (String) -> Unit,
  ) {
    val labels = options.map { it.first }.toTypedArray()
    val checked = options.indexOfFirst { it.second == currentValue }.coerceAtLeast(0)
    AlertDialog.Builder(this)
      .setTitle(title)
      .setSingleChoiceItems(labels, checked) { dialog, which ->
        onPick(options[which].second)
        dialog.dismiss()
      }
      .setNegativeButton("Cancel", null)
      .show()
  }

  private fun rowLabel(text: String): TextView =
    TextView(this).apply {
      this.text = text
      textSize = 16f
      setTextColor(getColorCompat(R.color.text_primary))
    }

  private fun rowSummary(text: String): TextView =
    TextView(this).apply {
      this.text = text
      textSize = 13f
      setTextColor(getColorCompat(R.color.text_secondary))
      setPadding(0, dp(2), dp(24), 0)
    }

  private fun getColorCompat(colorRes: Int): Int =
    resources.getColor(colorRes, theme)

  private fun dp(value: Int): Int = (value * resources.displayMetrics.density).roundToInt()

  private fun dpClickableRipple(): Int {
    val outValue = android.util.TypedValue()
    theme.resolveAttribute(android.R.attr.selectableItemBackground, outValue, true)
    return outValue.resourceId
  }
}
