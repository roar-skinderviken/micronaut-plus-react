plugins {
    alias(libs.plugins.frontend.jdk21)
}

frontend {
    nodeVersion.set("26.15.1")
    corepackVersion.set("0.37.0")
    assembleScript.set("run build")
    checkScript.set("run check")
}