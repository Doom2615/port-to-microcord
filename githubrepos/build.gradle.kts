plugins {
    id("com.android.application")
    id("dev.mantikafasi.manticord.plugin")
}

manticordPlugin {
    id.set("dev.doom2615.equicord.githubrepos")
    entrypoint.set("dev.doom2615.equicord.githubrepos.GithubReposPlugin")
    description.set("Shows the public GitHub repositories of people who linked their account")
}

android.defaultConfig.manifestPlaceholders["pluginLabel"] = "GithubRepos"
