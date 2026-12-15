package app.scytalezero.morphe.shark

import app.morphe.patcher.patch.patch
import app.morphe.patcher.patch.resourceXml

/** Keeps the launch activity and its animator callbacks, but draws no app-owned splash artwork. */
val hideLaunchArtworkPatch = patch(
    name = "Hide launch artwork (experimental)",
    description = "Hides SharkClean's launch logo, stripes, robot and themed window artwork while startup continues. May show a blank screen instead.",
    default = false,
) {
    compatibleWith(Constants.SHARKCLEAN)

    execute {
        resourceXml("res/values/styles.xml").use { styles ->
            styles.resource("LaunchTheme")
                .elementByAttribute("name", "android:windowBackground")
                .text = "@color/white"
        }

        resourceXml("res/layout/activity_launch.xml").use { layout ->
            listOf("activity_splash_logo", "leftStripe", "centerStripe", "rightStripe", "robot").forEach { id ->
                layout.elementByAttribute("android:id", "@id/$id")
                    .setAttribute("android:visibility", "invisible")
            }
        }
    }
}
