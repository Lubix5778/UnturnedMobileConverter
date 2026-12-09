
package com.unturned.mobile

object ResourceManager {

    private val resources = mutableListOf<String>()

    fun addResource(fileName: String) {
        if (!resources.contains(fileName)) {
            resources.add(fileName)
        }
    }

    fun getResources(): List<String> {
        return resources.toList()
    }

    fun clearResources() {
        resources.clear()
    }

    fun getResourceCount(): Int {
        return resources.size
    }
}
