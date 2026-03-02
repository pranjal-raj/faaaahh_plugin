package com.pranjal.faaaahh

import com.android.tools.idea.gradle.project.build.BuildContext
import com.android.tools.idea.gradle.project.build.BuildStatus
import com.android.tools.idea.gradle.project.build.GradleBuildListener
import com.intellij.openapi.diagnostic.logger
import com.intellij.openapi.project.Project
import com.intellij.openapi.startup.ProjectActivity
import javax.sound.sampled.AudioSystem

class BuildFailSoundStartup : GradleBuildListener.Adapter() {

    private val logger = logger<BuildFailSoundStartup>()

    override fun buildStarted(context: BuildContext) {
        super.buildStarted(context)
        logger.info("Pranjal : Starting sound...")
    }

    override fun buildFinished(status: BuildStatus, context: BuildContext) {
        super.buildFinished(status, context)
        logger.info("Pranjal : Finishing sound...")
        if(status == BuildStatus.FAILED) {
            logger.info("Pranjal : Failed")
            playFailSound()
        }
    }

    private fun playFailSound() {
        try {
            val url = javaClass.getResource("/sounds/faaaahh.wav")
            if (url == null) {
                logger.warn("faaaahh.wav not found in resources!")
                return
            }
            val clip = AudioSystem.getClip()
            clip.open(AudioSystem.getAudioInputStream(url))
            clip.start()
            logger.info("Sound played!")
        } catch (t: Throwable) {
            logger.warn("Sound error: ${t.message}", t)
        }
    }
}
