package app.smoothplay

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.hamcrest.CoreMatchers.containsString
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/** Smoke tests: home folders render, folder opens the video list, settings persist. */
@RunWith(AndroidJUnit4::class)
class NavigationSmokeTest {
  private var seededId: Long = -1L

  @After
  fun tearDown() {
    val context = InstrumentationRegistry.getInstrumentation().targetContext
    if (seededId >= 0) TestSupport.deleteVideo(context, seededId)
  }

  @Test
  fun mainShowsAllVideosFolder_andOpensVideoList() {
    val context = InstrumentationRegistry.getInstrumentation().targetContext
    TestSupport.grantMediaPermission(context)
    seededId = TestSupport.seedVideo(context)

    ActivityScenario.launch(MainActivity::class.java).use {
      onView(withText("All videos")).check(matches(isDisplayed()))
      onView(withText("All videos")).perform(click())
      onView(withText(containsString("smoothplay_test.mp4"))).check(matches(isDisplayed()))
    }
  }

  @Test
  fun settingsToggle_persists() {
    val context = InstrumentationRegistry.getInstrumentation().targetContext
    val store = SettingsStore(context)
    val original = store.resumeEnabled
    try {
      ActivityScenario.launch(SettingsActivity::class.java).use {
        onView(withText("Resume playback")).check(matches(isDisplayed()))
        onView(withContentDescription("Resume playback")).perform(click())
        val deadline = System.currentTimeMillis() + 5_000
        while (System.currentTimeMillis() < deadline && store.resumeEnabled == original) {
          Thread.sleep(100)
        }
        assertTrue("Toggle should persist to SettingsStore", store.resumeEnabled != original)
      }
    } finally {
      store.resumeEnabled = original
    }
  }
}
