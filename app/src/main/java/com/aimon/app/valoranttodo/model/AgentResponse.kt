package com.aimon.app.valoranttodo.model

data class AgentResponse(
    val `data`: List<Data>,
    val status: Int
) {
    data class Data(
        val abilities: List<Ability>,
        val assetPath: String,
        val background: String,
        val backgroundGradientColors: List<String>,
        val bustPortrait: String,
        val characterTags: List<String>,
        val description: String,
        val developerName: String,
        val displayIcon: String,
        val displayIconSmall: String,
        val displayName: String,
        val fullPortrait: String,
        val fullPortraitV2: String,
        val homeScreenPromoTileImage: String,
        val isAvailableForTest: Boolean,
        val isBaseContent: Boolean,
        val isFullPortraitRightFacing: Boolean,
        val isPlayableCharacter: Boolean,
        val killfeedPortrait: String,
        val minimapPortrait: String,
        val recruitmentData: RecruitmentData?,
        val releaseDate: String,
        val role: Role,
        val uuid: String,
        val voiceLine: String?
    )
    {
        data class Ability(
            val description: String,
            val displayIcon: String,
            val displayName: String,
            val slot: String
        )

        data class RecruitmentData(
            val counterId: String,
            val endDate: String,
            val levelVpCostOverride: Int,
            val milestoneId: String,
            val milestoneThreshold: Int,
            val startDate: String,
            val useLevelVpCostOverride: Boolean
        )

        data class Role(
            val assetPath: String,
            val description: String,
            val displayIcon: String,
            val displayName: String,
            val uuid: String
        )
    }
}

typealias Agent = AgentResponse.Data
