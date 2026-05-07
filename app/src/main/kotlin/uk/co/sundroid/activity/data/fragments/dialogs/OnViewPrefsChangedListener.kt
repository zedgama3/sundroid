package uk.co.sundroid.activity.data.fragments.dialogs

interface OnViewPrefsChangedListener {

    fun onViewPrefsUpdated()

    companion object {
        const val REQUEST_KEY = "uk.co.sundroid.VIEW_PREFS_CHANGED"
    }

}
