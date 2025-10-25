package com.aimon.app.valoranttodo.data.local.database

class DefaultValorantManager: ValorantManager{
    private var item=mutableListOf<Valorant>()
    override fun addFavourite(valorant: Valorant){
        item.add(valorant.copy())
    }
    override fun getFavourite(): List<Valorant> {
        return item
    }

    override fun delete(valorant: Valorant) {
        item.remove(valorant)
    }

}