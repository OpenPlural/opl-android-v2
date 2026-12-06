package cc.webbiii.openplural.app

fun makeUniqueCounter(): Int {
    return ((System.currentTimeMillis() / 1000L) - 1700000000L).toInt()
}