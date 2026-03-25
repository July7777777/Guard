@file:Suppress("UNCHECKED_CAST", "USELESS_CAST", "INAPPLICABLE_JVM_NAME", "UNUSED_ANONYMOUS_PARAMETER", "SENSELESS_COMPARISON", "NAME_SHADOWING", "UNNECESSARY_NOT_NULL_ASSERTION")
package uni.UNI1F19CB4
import io.dcloud.uniapp.*
import io.dcloud.uniapp.extapi.*
import io.dcloud.uniapp.framework.*
import io.dcloud.uniapp.runtime.*
import io.dcloud.uniapp.vue.*
import io.dcloud.uniapp.vue.shared.*
import io.dcloud.unicloud.*
import io.dcloud.uts.*
import io.dcloud.uts.Map
import io.dcloud.uts.Set
import io.dcloud.uts.UTSAndroid
import kotlin.properties.Delegates
import uts.sdk.modules.uniStat.ReportOptions as ReportOptions
import uts.sdk.modules.uniStat.Stat
import io.dcloud.uniapp.extapi.connectSocket as uni_connectSocket
import io.dcloud.uniapp.extapi.exit as uni_exit
import io.dcloud.uniapp.extapi.getFileSystemManager as uni_getFileSystemManager
import io.dcloud.uniapp.extapi.getPrivacySetting as uni_getPrivacySetting
import io.dcloud.uniapp.extapi.getStorageSync as uni_getStorageSync
import io.dcloud.uniapp.extapi.getSystemInfo as uni_getSystemInfo
import io.dcloud.uniapp.extapi.getSystemInfoSync as uni_getSystemInfoSync
import io.dcloud.uniapp.extapi.navigateTo as uni_navigateTo
import io.dcloud.uniapp.extapi.onAppThemeChange as uni_onAppThemeChange
import io.dcloud.uniapp.extapi.openDialogPage as uni_openDialogPage
import io.dcloud.uniapp.extapi.removeStorageSync as uni_removeStorageSync
import uts.sdk.modules.uniStat.report as uni_report
import io.dcloud.uniapp.extapi.setStorageSync as uni_setStorageSync
import io.dcloud.uniapp.extapi.showToast as uni_showToast
val runBlock1 = run {
    __uniConfig.getAppStyles = fun(): Map<String, Map<String, Map<String, Any>>> {
        return GenApp.styles
    }
}
typealias currentPageCaptureScreenshotCallBack = (base64: String, error: String) -> Unit
fun currentPageCaptureScreenshot(fullPage: Boolean, callback: currentPageCaptureScreenshotCallBack) {
    val pages = getCurrentPages() as UTSArray<UniPage>
    val currentPage = pages[pages.length - 1]
    currentPage.vm?.`$viewToTempFilePath`(ViewToTempFilePathOptions(wholeContent = fullPage, overwrite = true, success = fun(res){
        val fileManager = uni_getFileSystemManager()
        fileManager.readFile(ReadFileOptions(encoding = "base64", filePath = res.tempFilePath, success = fun(readFileRes) {
            callback(readFileRes.data as String, "")
        }
        , fail = fun(err) {
            callback("", "captureScreenshot fail: " + JSON.stringify(err))
        }
        ))
    }
    , fail = fun(err){
        callback("", "captureScreenshot fail: " + JSON.stringify(err))
    }
    ))
}
fun initRuntimeSocket(hosts: String, port: String, id: String): UTSPromise<SocketTask?> {
    if (hosts == "" || port == "" || id == "") {
        return UTSPromise.resolve(null)
    }
    return hosts.split(",").reduce<UTSPromise<SocketTask?>>(fun(promise: UTSPromise<SocketTask?>, host: String): UTSPromise<SocketTask?> {
        return promise.then(fun(socket): UTSPromise<SocketTask?> {
            if (socket != null) {
                return UTSPromise.resolve(socket)
            }
            return tryConnectSocket(host, port, id)
        }
        )
    }
    , UTSPromise.resolve(null))
}
val SOCKET_TIMEOUT: Number = 500
fun tryConnectSocket(host: String, port: String, id: String): UTSPromise<SocketTask?> {
    return UTSPromise(fun(resolve, reject){
        val socket = uni_connectSocket(ConnectSocketOptions(url = "ws://" + host + ":" + port + "/" + id, fail = fun(_) {
            resolve(null)
        }
        ))
        val timer = setTimeout(fun(){
            socket.close(CloseSocketOptions(code = 1006, reason = "connect timeout"))
            resolve(null)
        }
        , SOCKET_TIMEOUT)
        socket.onOpen(fun(e){
            clearTimeout(timer)
            resolve(socket)
        }
        )
        socket.onClose(fun(e){
            clearTimeout(timer)
            resolve(null)
        }
        )
        socket.onError(fun(e){
            clearTimeout(timer)
            resolve(null)
        }
        )
        socket.onMessage(fun(result){
            if (UTSAndroid.`typeof`(result["data"]) == "string") {
                val message = UTSAndroid.consoleDebugError(JSON.parse<UTSJSONObject>(result["data"] as String), " at ../../../../../../../../HBuilderX/plugins/uniapp-cli-vite/node_modules/@dcloudio/uni-console/src/runtime/app/socket.ts:67")!!
                if ((message["type"] as String) == "screencap") {
                    val id = message["id"] as String
                    currentPageCaptureScreenshot(message["fullPage"] as Boolean, fun(base64: String, error: String){
                        socket.send(SendSocketMessageOptions(data = JSON.stringify(_uO("id" to id, "base64" to base64, "error" to error))))
                    }
                    )
                }
            }
            resolve(null)
        }
        )
    }
    )
}
fun initRuntimeSocketService(): UTSPromise<Boolean> {
    val hosts: String = "10.31.129.175,127.0.0.1"
    val port: String = "8090"
    val id: String = "app-android_55FNg7"
    if (hosts == "" || port == "" || id == "") {
        return UTSPromise.resolve(false)
    }
    return UTSPromise.resolve().then(fun(): UTSPromise<Boolean> {
        return initRuntimeSocket(hosts, port, id).then(fun(socket): Boolean {
            if (socket == null) {
                return false
            }
            socket
            return true
        }
        )
    }
    ).`catch`(fun(): Boolean {
        return false
    }
    )
}
val runBlock2 = run {
    initRuntimeSocketService()
}
open class TestConsole : IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("TestConsole", "test-main-console.uts", 2, 14)
    }
    constructor(){
        console.log("test main.uts console.log", " at test-main-console.uts:4")
    }
}
val ts = TestConsole()
val stat_instance = Stat.getInstance()
val uniStat = definePlugin(VuePlugin(install = fun(app: VueApp, options: UTSJSONObject) {
    if (Stat.no_space && (options["enable"] == null || options["enable"] == true)) {
        return
    }
    stat_instance.init(options)
}
))
open class SafeArea (
    @JsonNotNull
    open var top: Number,
    @JsonNotNull
    open var right: Number,
    @JsonNotNull
    open var bottom: Number,
    @JsonNotNull
    open var left: Number,
    @JsonNotNull
    open var width: Number,
    @JsonNotNull
    open var height: Number,
) : UTSReactiveObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("SafeArea", "store/index.uts", 1, 13)
    }
    override fun __v_create(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UTSReactiveObject {
        return SafeAreaReactiveObject(this, __v_isReadonly, __v_isShallow, __v_skip)
    }
}
class SafeAreaReactiveObject : SafeArea, IUTSReactive<SafeArea> {
    override var __v_raw: SafeArea
    override var __v_isReadonly: Boolean
    override var __v_isShallow: Boolean
    override var __v_skip: Boolean
    constructor(__v_raw: SafeArea, __v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean) : super(top = __v_raw.top, right = __v_raw.right, bottom = __v_raw.bottom, left = __v_raw.left, width = __v_raw.width, height = __v_raw.height) {
        this.__v_raw = __v_raw
        this.__v_isReadonly = __v_isReadonly
        this.__v_isShallow = __v_isShallow
        this.__v_skip = __v_skip
    }
    override fun __v_clone(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): SafeAreaReactiveObject {
        return SafeAreaReactiveObject(this.__v_raw, __v_isReadonly, __v_isShallow, __v_skip)
    }
    override var top: Number
        get() {
            return _tRG(__v_raw, "top", __v_raw.top, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("top")) {
                return
            }
            val oldValue = __v_raw.top
            __v_raw.top = value
            _tRS(__v_raw, "top", oldValue, value)
        }
    override var right: Number
        get() {
            return _tRG(__v_raw, "right", __v_raw.right, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("right")) {
                return
            }
            val oldValue = __v_raw.right
            __v_raw.right = value
            _tRS(__v_raw, "right", oldValue, value)
        }
    override var bottom: Number
        get() {
            return _tRG(__v_raw, "bottom", __v_raw.bottom, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("bottom")) {
                return
            }
            val oldValue = __v_raw.bottom
            __v_raw.bottom = value
            _tRS(__v_raw, "bottom", oldValue, value)
        }
    override var left: Number
        get() {
            return _tRG(__v_raw, "left", __v_raw.left, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("left")) {
                return
            }
            val oldValue = __v_raw.left
            __v_raw.left = value
            _tRS(__v_raw, "left", oldValue, value)
        }
    override var width: Number
        get() {
            return _tRG(__v_raw, "width", __v_raw.width, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("width")) {
                return
            }
            val oldValue = __v_raw.width
            __v_raw.width = value
            _tRS(__v_raw, "width", oldValue, value)
        }
    override var height: Number
        get() {
            return _tRG(__v_raw, "height", __v_raw.height, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("height")) {
                return
            }
            val oldValue = __v_raw.height
            __v_raw.height = value
            _tRS(__v_raw, "height", oldValue, value)
        }
}
val AGREE_PRIVACY = "UNI-PRIVACY-AGREE"
open class UserInfo (
    @JsonNotNull
    open var nickName: String,
    open var avatarUrl: String? = null,
) : UTSReactiveObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("UserInfo", "store/index.uts", 10, 13)
    }
    override fun __v_create(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UTSReactiveObject {
        return UserInfoReactiveObject(this, __v_isReadonly, __v_isShallow, __v_skip)
    }
}
class UserInfoReactiveObject : UserInfo, IUTSReactive<UserInfo> {
    override var __v_raw: UserInfo
    override var __v_isReadonly: Boolean
    override var __v_isShallow: Boolean
    override var __v_skip: Boolean
    constructor(__v_raw: UserInfo, __v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean) : super(nickName = __v_raw.nickName, avatarUrl = __v_raw.avatarUrl) {
        this.__v_raw = __v_raw
        this.__v_isReadonly = __v_isReadonly
        this.__v_isShallow = __v_isShallow
        this.__v_skip = __v_skip
    }
    override fun __v_clone(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UserInfoReactiveObject {
        return UserInfoReactiveObject(this.__v_raw, __v_isReadonly, __v_isShallow, __v_skip)
    }
    override var nickName: String
        get() {
            return _tRG(__v_raw, "nickName", __v_raw.nickName, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("nickName")) {
                return
            }
            val oldValue = __v_raw.nickName
            __v_raw.nickName = value
            _tRS(__v_raw, "nickName", oldValue, value)
        }
    override var avatarUrl: String?
        get() {
            return _tRG(__v_raw, "avatarUrl", __v_raw.avatarUrl, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("avatarUrl")) {
                return
            }
            val oldValue = __v_raw.avatarUrl
            __v_raw.avatarUrl = value
            _tRS(__v_raw, "avatarUrl", oldValue, value)
        }
}
open class GlobalData (
    @JsonNotNull
    open var str: String,
    @JsonNotNull
    open var num: Number,
    @JsonNotNull
    open var bool: Boolean = false,
    @JsonNotNull
    open var obj: UTSJSONObject,
    open var `null`: String? = null,
    @JsonNotNull
    open var arr: UTSArray<Number>,
    @JsonNotNull
    open var set: Set<String>,
    @JsonNotNull
    open var map: Map<String, Any>,
    open var `fun`: () -> String,
    @JsonNotNull
    open var launchOptions: OnLaunchOptions,
    @JsonNotNull
    open var showOptions: OnShowOptions,
) : UTSReactiveObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("GlobalData", "store/index.uts", 14, 13)
    }
    override fun __v_create(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UTSReactiveObject {
        return GlobalDataReactiveObject(this, __v_isReadonly, __v_isShallow, __v_skip)
    }
}
class GlobalDataReactiveObject : GlobalData, IUTSReactive<GlobalData> {
    override var __v_raw: GlobalData
    override var __v_isReadonly: Boolean
    override var __v_isShallow: Boolean
    override var __v_skip: Boolean
    constructor(__v_raw: GlobalData, __v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean) : super(str = __v_raw.str, num = __v_raw.num, bool = __v_raw.bool, obj = __v_raw.obj, `null` = __v_raw.`null`, arr = __v_raw.arr, set = __v_raw.set, map = __v_raw.map, `fun` = __v_raw.`fun`, launchOptions = __v_raw.launchOptions, showOptions = __v_raw.showOptions) {
        this.__v_raw = __v_raw
        this.__v_isReadonly = __v_isReadonly
        this.__v_isShallow = __v_isShallow
        this.__v_skip = __v_skip
    }
    override fun __v_clone(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): GlobalDataReactiveObject {
        return GlobalDataReactiveObject(this.__v_raw, __v_isReadonly, __v_isShallow, __v_skip)
    }
    override var str: String
        get() {
            return _tRG(__v_raw, "str", __v_raw.str, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("str")) {
                return
            }
            val oldValue = __v_raw.str
            __v_raw.str = value
            _tRS(__v_raw, "str", oldValue, value)
        }
    override var num: Number
        get() {
            return _tRG(__v_raw, "num", __v_raw.num, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("num")) {
                return
            }
            val oldValue = __v_raw.num
            __v_raw.num = value
            _tRS(__v_raw, "num", oldValue, value)
        }
    override var bool: Boolean
        get() {
            return _tRG(__v_raw, "bool", __v_raw.bool, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("bool")) {
                return
            }
            val oldValue = __v_raw.bool
            __v_raw.bool = value
            _tRS(__v_raw, "bool", oldValue, value)
        }
    override var obj: UTSJSONObject
        get() {
            return _tRG(__v_raw, "obj", __v_raw.obj, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("obj")) {
                return
            }
            val oldValue = __v_raw.obj
            __v_raw.obj = value
            _tRS(__v_raw, "obj", oldValue, value)
        }
    override var `null`: String?
        get() {
            return _tRG(__v_raw, "null", __v_raw.`null`, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("null")) {
                return
            }
            val oldValue = __v_raw.`null`
            __v_raw.`null` = value
            _tRS(__v_raw, "null", oldValue, value)
        }
    override var arr: UTSArray<Number>
        get() {
            return _tRG(__v_raw, "arr", __v_raw.arr, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("arr")) {
                return
            }
            val oldValue = __v_raw.arr
            __v_raw.arr = value
            _tRS(__v_raw, "arr", oldValue, value)
        }
    override var set: Set<String>
        get() {
            return _tRG(__v_raw, "set", __v_raw.set, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("set")) {
                return
            }
            val oldValue = __v_raw.set
            __v_raw.set = value
            _tRS(__v_raw, "set", oldValue, value)
        }
    override var map: Map<String, Any>
        get() {
            return _tRG(__v_raw, "map", __v_raw.map, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("map")) {
                return
            }
            val oldValue = __v_raw.map
            __v_raw.map = value
            _tRS(__v_raw, "map", oldValue, value)
        }
    override var launchOptions: OnLaunchOptions
        get() {
            return _tRG(__v_raw, "launchOptions", __v_raw.launchOptions, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("launchOptions")) {
                return
            }
            val oldValue = __v_raw.launchOptions
            __v_raw.launchOptions = value
            _tRS(__v_raw, "launchOptions", oldValue, value)
        }
    override var showOptions: OnShowOptions
        get() {
            return _tRG(__v_raw, "showOptions", __v_raw.showOptions, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("showOptions")) {
                return
            }
            val oldValue = __v_raw.showOptions
            __v_raw.showOptions = value
            _tRS(__v_raw, "showOptions", oldValue, value)
        }
}
open class State (
    @JsonNotNull
    open var globalData: GlobalData,
    @JsonNotNull
    open var lifeCycleNum: Number,
    @JsonNotNull
    open var statusBarHeight: Number,
    @JsonNotNull
    open var safeArea: SafeArea,
    @JsonNotNull
    open var devicePixelRatio: Number,
    @JsonNotNull
    open var eventCallbackNum: Number,
    @JsonNotNull
    open var noMatchLeftWindow: Boolean = false,
    @JsonNotNull
    open var active: String,
    @JsonNotNull
    open var leftWinActive: String,
    open var agreeToPrivacy: Boolean? = null,
    @JsonNotNull
    open var allowCapture: Boolean = false,
    @JsonNotNull
    open var isDarkMode: Boolean = false,
    @JsonNotNull
    open var netless: Boolean = false,
    open var userInfo: UserInfo? = null,
) : UTSReactiveObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("State", "store/index.uts", 27, 6)
    }
    override fun __v_create(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UTSReactiveObject {
        return StateReactiveObject(this, __v_isReadonly, __v_isShallow, __v_skip)
    }
}
class StateReactiveObject : State, IUTSReactive<State> {
    override var __v_raw: State
    override var __v_isReadonly: Boolean
    override var __v_isShallow: Boolean
    override var __v_skip: Boolean
    constructor(__v_raw: State, __v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean) : super(globalData = __v_raw.globalData, lifeCycleNum = __v_raw.lifeCycleNum, statusBarHeight = __v_raw.statusBarHeight, safeArea = __v_raw.safeArea, devicePixelRatio = __v_raw.devicePixelRatio, eventCallbackNum = __v_raw.eventCallbackNum, noMatchLeftWindow = __v_raw.noMatchLeftWindow, active = __v_raw.active, leftWinActive = __v_raw.leftWinActive, agreeToPrivacy = __v_raw.agreeToPrivacy, allowCapture = __v_raw.allowCapture, isDarkMode = __v_raw.isDarkMode, netless = __v_raw.netless, userInfo = __v_raw.userInfo) {
        this.__v_raw = __v_raw
        this.__v_isReadonly = __v_isReadonly
        this.__v_isShallow = __v_isShallow
        this.__v_skip = __v_skip
    }
    override fun __v_clone(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): StateReactiveObject {
        return StateReactiveObject(this.__v_raw, __v_isReadonly, __v_isShallow, __v_skip)
    }
    override var globalData: GlobalData
        get() {
            return _tRG(__v_raw, "globalData", __v_raw.globalData, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("globalData")) {
                return
            }
            val oldValue = __v_raw.globalData
            __v_raw.globalData = value
            _tRS(__v_raw, "globalData", oldValue, value)
        }
    override var lifeCycleNum: Number
        get() {
            return _tRG(__v_raw, "lifeCycleNum", __v_raw.lifeCycleNum, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("lifeCycleNum")) {
                return
            }
            val oldValue = __v_raw.lifeCycleNum
            __v_raw.lifeCycleNum = value
            _tRS(__v_raw, "lifeCycleNum", oldValue, value)
        }
    override var statusBarHeight: Number
        get() {
            return _tRG(__v_raw, "statusBarHeight", __v_raw.statusBarHeight, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("statusBarHeight")) {
                return
            }
            val oldValue = __v_raw.statusBarHeight
            __v_raw.statusBarHeight = value
            _tRS(__v_raw, "statusBarHeight", oldValue, value)
        }
    override var safeArea: SafeArea
        get() {
            return _tRG(__v_raw, "safeArea", __v_raw.safeArea, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("safeArea")) {
                return
            }
            val oldValue = __v_raw.safeArea
            __v_raw.safeArea = value
            _tRS(__v_raw, "safeArea", oldValue, value)
        }
    override var devicePixelRatio: Number
        get() {
            return _tRG(__v_raw, "devicePixelRatio", __v_raw.devicePixelRatio, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("devicePixelRatio")) {
                return
            }
            val oldValue = __v_raw.devicePixelRatio
            __v_raw.devicePixelRatio = value
            _tRS(__v_raw, "devicePixelRatio", oldValue, value)
        }
    override var eventCallbackNum: Number
        get() {
            return _tRG(__v_raw, "eventCallbackNum", __v_raw.eventCallbackNum, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("eventCallbackNum")) {
                return
            }
            val oldValue = __v_raw.eventCallbackNum
            __v_raw.eventCallbackNum = value
            _tRS(__v_raw, "eventCallbackNum", oldValue, value)
        }
    override var noMatchLeftWindow: Boolean
        get() {
            return _tRG(__v_raw, "noMatchLeftWindow", __v_raw.noMatchLeftWindow, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("noMatchLeftWindow")) {
                return
            }
            val oldValue = __v_raw.noMatchLeftWindow
            __v_raw.noMatchLeftWindow = value
            _tRS(__v_raw, "noMatchLeftWindow", oldValue, value)
        }
    override var active: String
        get() {
            return _tRG(__v_raw, "active", __v_raw.active, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("active")) {
                return
            }
            val oldValue = __v_raw.active
            __v_raw.active = value
            _tRS(__v_raw, "active", oldValue, value)
        }
    override var leftWinActive: String
        get() {
            return _tRG(__v_raw, "leftWinActive", __v_raw.leftWinActive, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("leftWinActive")) {
                return
            }
            val oldValue = __v_raw.leftWinActive
            __v_raw.leftWinActive = value
            _tRS(__v_raw, "leftWinActive", oldValue, value)
        }
    override var agreeToPrivacy: Boolean?
        get() {
            return _tRG(__v_raw, "agreeToPrivacy", __v_raw.agreeToPrivacy, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("agreeToPrivacy")) {
                return
            }
            val oldValue = __v_raw.agreeToPrivacy
            __v_raw.agreeToPrivacy = value
            _tRS(__v_raw, "agreeToPrivacy", oldValue, value)
        }
    override var allowCapture: Boolean
        get() {
            return _tRG(__v_raw, "allowCapture", __v_raw.allowCapture, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("allowCapture")) {
                return
            }
            val oldValue = __v_raw.allowCapture
            __v_raw.allowCapture = value
            _tRS(__v_raw, "allowCapture", oldValue, value)
        }
    override var isDarkMode: Boolean
        get() {
            return _tRG(__v_raw, "isDarkMode", __v_raw.isDarkMode, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("isDarkMode")) {
                return
            }
            val oldValue = __v_raw.isDarkMode
            __v_raw.isDarkMode = value
            _tRS(__v_raw, "isDarkMode", oldValue, value)
        }
    override var netless: Boolean
        get() {
            return _tRG(__v_raw, "netless", __v_raw.netless, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("netless")) {
                return
            }
            val oldValue = __v_raw.netless
            __v_raw.netless = value
            _tRS(__v_raw, "netless", oldValue, value)
        }
    override var userInfo: UserInfo?
        get() {
            return _tRG(__v_raw, "userInfo", __v_raw.userInfo, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("userInfo")) {
                return
            }
            val oldValue = __v_raw.userInfo
            __v_raw.userInfo = value
            _tRS(__v_raw, "userInfo", oldValue, value)
        }
}
val getAgreePrivacy = fun(): Boolean? {
    val data = uni_getStorageSync(AGREE_PRIVACY)
    if (UTSAndroid.`typeof`(data) === "boolean") {
        return data as Boolean
    }
    if (data == null) {
        return null
    }
    return null
}
val state = reactive(State(globalData = GlobalData(str = "default globalData str", num = 0, bool = false, obj = _uO("str" to "default globalData obj str", "num" to 0, "bool" to false), `null` = null as String?, arr = _uA<Number>(), set = Set<String>(), map = Map<String, Any>(), `fun` = fun(): String {
    return "globalData fun"
}
, launchOptions = OnLaunchOptions(path = ""), showOptions = OnShowOptions(path = "")), lifeCycleNum = 0, statusBarHeight = 0, devicePixelRatio = 1, eventCallbackNum = 0, noMatchLeftWindow = true, active = "componentPage", leftWinActive = "/pages/component/view/view", safeArea = SafeArea(top = 0, right = 0, bottom = 0, left = 0, width = 0, height = 0), agreeToPrivacy = getAgreePrivacy(), allowCapture = true, isDarkMode = false, netless = false, userInfo = null))
val setLifeCycleNum = fun(num: Number){
    state.lifeCycleNum = num
}
val checkSystemTheme = fun(){
    uni_getSystemInfo(GetSystemInfoOptions(success = fun(res: GetSystemInfoResult){
        val appTheme = if (res.appTheme == "auto") {
            res.osTheme!!
        } else {
            res.appTheme!!
        }
        state.isDarkMode = appTheme == "dark"
    }
    ))
    uni_onAppThemeChange(fun(res: AppThemeChangeResult){
        state.isDarkMode = res.appTheme == "dark"
    }
    )
}
val updateGlobalData = fun(key: String, value: Any){
    when (key) {
        "str" -> 
            state.globalData.str = value as String
        "num" -> 
            state.globalData.num = value as Number
        "bool" -> 
            state.globalData.bool = value as Boolean
        "obj" -> 
            state.globalData.obj = value as UTSJSONObject
        "null" -> 
            state.globalData.`null` = value as String?
        "arr" -> 
            state.globalData.arr = value as UTSArray<Number>
        "set" -> 
            state.globalData.set = value as Set<String>
        "map" -> 
            state.globalData.map = value as Map<String, Any>
        "fun" -> 
            state.globalData.`fun` = value as () -> String
        "launchOptions" -> 
            state.globalData.launchOptions = value as OnLaunchOptions
        "showOptions" -> 
            state.globalData.showOptions = value!! as OnShowOptions
    }
}
open class GenApp : BaseApp {
    constructor(__ins: ComponentInternalInstance) : super(__ins) {
        setCurrentInstance(__ins)
        __ins.proxy = this
        GenApp.setup(this, SetupContext(__ins))
    }
    open var increaseLifeCycleNum: () -> Unit
        get() {
            return unref(this.`$exposed`["increaseLifeCycleNum"]) as () -> Unit
        }
        set(value) {
            setRefValue(this.`$exposed`, "increaseLifeCycleNum", value)
        }
    companion object {
        @Suppress("UNUSED_PARAMETER", "UNUSED_VARIABLE")
        var setup: (__props: GenApp, __setupCtx: SetupContext) -> Any? = fun(__props, __setupCtx): Any? {
            val __expose = __setupCtx.expose
            val __ins = getCurrentInstance()!!
            val _ctx = __ins.proxy as GenApp
            val _cache = __ins.renderCache
            var firstBackTime: Number = 0
            onLaunch(fun(res: OnLaunchOptions){
                updateGlobalData("launchOptions", res)
                setLifeCycleNum(state.lifeCycleNum + 1000)
                console.log("App Launch", " at App.uvue:13")
                uni_report(ReportOptions(name = "uni-app-launch", options = res, success = fun(res_data) {
                    console.log(res_data, " at App.uvue:31")
                }
                , fail = fun(err) {
                    console.log(err, " at App.uvue:33")
                }
                ))
                if ("development" !== "development") {
                    uni_getPrivacySetting(GetPrivacySettingOptions(success = fun(res1) {
                        if (res1.needAuthorization) {
                            uni_openDialogPage(OpenDialogPageOptions(url = "/pages/component/button/privacy"))
                        }
                    }
                    ))
                }
                checkSystemTheme()
            }
            )
            val getRedirectUrl = fun(scheme: String?, ulink: String?): String? {
                var url: String? = null
                if (null != scheme && scheme.length > 0) {
                    val PATHPRE = "redirect"
                    var parts: String? = null
                    var pos = scheme.search("//")
                    if (pos > 0) {
                        parts = scheme.substring(pos + 2)
                    }
                    if (null != parts && parts.startsWith(PATHPRE)) {
                        url = parts.substring(PATHPRE.length)
                    }
                } else if (null != ulink && ulink.length > 0) {
                    val PATH = "ulink/redirect.html"
                    var parts = ulink.split("?")
                    if (parts.length > 1 && parts[0].endsWith(PATH) && parts[1].length > 0) {
                        parts[1].split("&").forEach(fun(e){
                            var params = e.split("=")
                            if (params.length > 1 && params[0].length > 0 && params[1].length > 0) {
                                if ("url" == params[0]) {
                                    if (null == url) {
                                        url = UTSAndroid.consoleDebugError(decodeURIComponent(params[1]), " at App.uvue:83")
                                    }
                                }
                            }
                        }
                        )
                    }
                }
                return url
            }
            onAppShow(fun(res: OnShowOptions){
                updateGlobalData("showOptions", res)
                var url = getRedirectUrl(res.appScheme, res.appLink)
                if (null != url) {
                    uni_navigateTo(NavigateToOptions(url = url))
                }
                setLifeCycleNum(state.lifeCycleNum + 100)
                console.log("App Show", " at App.uvue:106")
                uni_report(ReportOptions(name = "uni-app-show", success = fun(res_data) {
                    console.log(res_data, " at App.uvue:113")
                }
                , fail = fun(err) {
                    console.log(err, " at App.uvue:115")
                }
                ))
            }
            )
            onAppHide(fun(){
                setLifeCycleNum(state.lifeCycleNum - 100)
                console.log("App Hide", " at App.uvue:123")
                uni_report(ReportOptions(name = "uni-app-hide", success = fun(res) {
                    console.log(res, " at App.uvue:130")
                }
                , fail = fun(err) {
                    console.log(err, " at App.uvue:132")
                }
                ))
            }
            )
            onLastPageBackPress(fun(){
                setLifeCycleNum(state.lifeCycleNum - 1000)
                console.log("App LastPageBackPress", " at App.uvue:141")
                if (firstBackTime == 0) {
                    uni_showToast(ShowToastOptions(title = "再按一次退出应用", position = "bottom"))
                    firstBackTime = Date.now()
                    setTimeout(fun(){
                        firstBackTime = 0
                    }, 2000)
                } else if (Date.now() - firstBackTime < 2000) {
                    firstBackTime = Date.now()
                    uni_exit(null)
                }
            }
            )
            onExit(fun(){
                console.log("App Exit", " at App.uvue:157")
            }
            )
            onError(fun(err: Any){
                console.log("App Error", err, " at App.uvue:161")
                setLifeCycleNum(state.lifeCycleNum + 100)
                uni_report(ReportOptions(name = "uni-app-error", options = err, success = fun(res) {
                    console.log(res, " at App.uvue:169")
                }
                , fail = fun(err) {
                    console.log(err, " at App.uvue:171")
                }
                ))
            }
            )
            val increaseLifeCycleNum = fun(){
                setLifeCycleNum(state.lifeCycleNum + 100)
                console.log("App increaseLifeCycleNum", " at App.uvue:178")
            }
            __expose(_uM("increaseLifeCycleNum" to increaseLifeCycleNum))
            return fun(): Any? {
                return null
            }
        }
        val styles: Map<String, Map<String, Map<String, Any>>> by lazy {
            _nCS(_uA(
                styles0
            ))
        }
        val styles0: Map<String, Map<String, Map<String, Any>>>
            get() {
                return _uM("theme-light" to _pS(_uM("--list-background-color" to "#ffffff", "--background-color" to "#f8f8f8", "--active-color" to "#a0a0a0", "--active-background-color" to "#f8f8f8", "--text-color" to "#333333", "--border-color" to "rgba(0, 0, 0, .06)")), "theme-dark" to _pS(_uM("--list-background-color" to "#2d2d2d", "--background-color" to "#1a1a1a", "--active-color" to "#8f8f8f", "--active-background-color" to "#3b3b3b", "--text-color" to "#ffffff", "--border-color" to "rgba(255, 255, 255, 0.1)")), "uni-padding-wrap" to _pS(_uM("paddingTop" to 0, "paddingRight" to 15, "paddingBottom" to 0, "paddingLeft" to 15)), "uni-title" to _pS(_uM("paddingTop" to 10, "paddingRight" to 0, "paddingBottom" to 10, "paddingLeft" to 0)), "uni-title-text" to _pS(_uM("fontSize" to 15, "fontWeight" to "bold", "color" to "var(--text-color, #333333)")), "uni-subtitle-text" to _pS(_uM("color" to "#888888", "fontSize" to 12, "fontWeight" to "bold", "marginTop" to 5)), "uni-info" to _pS(_uM("fontSize" to 12, "color" to "#999999")), "uni-common-mb" to _pS(_uM("marginBottom" to 15)), "uni-common-pb" to _pS(_uM("paddingBottom" to 15)), "uni-common-pl" to _pS(_uM("paddingLeft" to 15)), "uni-common-mt" to _pS(_uM("marginTop" to 15)), "uni-hello-text" to _pS(_uM("color" to "var(--text-color, #333333)", "lineHeight" to "22px")), "uni-tips" to _pS(_uM("fontSize" to 13, "color" to "#0958d9", "backgroundColor" to "#e6f4ff", "borderLeftWidth" to 4, "borderLeftStyle" to "solid", "borderLeftColor" to "#91caff", "paddingTop" to 10, "paddingRight" to 12, "paddingBottom" to 10, "paddingLeft" to 12, "borderTopLeftRadius" to 4, "borderTopRightRadius" to 4, "borderBottomRightRadius" to 4, "borderBottomLeftRadius" to 4, "marginTop" to 10, "marginRight" to 10, "marginBottom" to 10, "marginLeft" to 10)), "uni-list" to _pS(_uM("backgroundColor" to "var(--list-background-color,#ffffff)", "position" to "relative", "display" to "flex", "flexDirection" to "column", "borderBottomWidth" to 1, "borderBottomStyle" to "solid", "borderBottomColor" to "#c8c7cc")), "uni-list-cell" to _pS(_uM("position" to "relative", "display" to "flex", "flexDirection" to "row", "justifyContent" to "space-between", "alignItems" to "center")), "uni-list-cell-padding" to _pS(_uM("paddingTop" to 10, "paddingRight" to 15, "paddingBottom" to 10, "paddingLeft" to 15)), "uni-list-cell-line" to _pS(_uM("borderBottomWidth" to 1, "borderBottomStyle" to "solid", "borderBottomColor" to "var(--border-color, rgba(0, 0, 0, .06))")), "uni-list-cell-hover" to _pS(_uM("backgroundColor" to "var(--active-background-color,#f8f8f8)")), "uni-list-cell-pd" to _pS(_uM("paddingTop" to 11, "paddingRight" to 15, "paddingBottom" to 11, "paddingLeft" to 0)), "uni-list-cell-left" to _pS(_uM("paddingTop" to 0, "paddingRight" to 15, "paddingBottom" to 0, "paddingLeft" to 10)), "uni-list-cell-db" to _pS(_uM("flexGrow" to 1, "flexShrink" to 1, "flexBasis" to "0%")), "uni-list-cell-right" to _pS(_uM("flexGrow" to 1, "flexShrink" to 1, "flexBasis" to "0%")), "uni-list-cell-db-text" to _pS(_uM("width" to "100%")), "uni-label" to _pS(_uM("width" to 105)), "uni-input" to _pS(_uM("height" to 25, "paddingTop" to 8, "paddingRight" to 13, "paddingBottom" to 8, "paddingLeft" to 13, "fontSize" to 14, "flexGrow" to 1, "flexShrink" to 1, "flexBasis" to "0%", "boxSizing" to "content-box", "backgroundImage" to "none", "backgroundColor" to "var(--list-background-color,#ffffff)")), "uni-flex" to _pS(_uM("flexDirection" to "row")), "uni-flex-item" to _pS(_uM("flexGrow" to 1, "flexShrink" to 1, "flexBasis" to "0%")), "uni-row" to _pS(_uM("flexDirection" to "row")), "uni-column" to _pS(_uM("flexDirection" to "column")), "uni-bg-red" to _pS(_uM("backgroundImage" to "none", "backgroundColor" to "#F76260")), "uni-bg-green" to _pS(_uM("backgroundImage" to "none", "backgroundColor" to "#09BB07")), "uni-bg-blue" to _pS(_uM("backgroundImage" to "none", "backgroundColor" to "#007AFF")), "uni-btn-v" to _pS(_uM("paddingTop" to 5, "paddingRight" to 0, "paddingBottom" to 5, "paddingLeft" to 0)), "uni-btn" to _pS(_uM("marginTop" to 10)), "uni-link" to _pS(_uM("color" to "#576B95", "fontSize" to 13)), "uni-center" to _pS(_uM("flexDirection" to "row", "justifyContent" to "center")), "uni-textarea" to _pS(_uM("paddingTop" to 9, "paddingRight" to 9, "paddingBottom" to 9, "paddingLeft" to 9, "lineHeight" to 1.6, "fontSize" to 14)), "uni-icon-size" to _pS(_uM("width" to 14, "height" to 14)), "uni-container" to _pS(_uM("paddingTop" to 15, "paddingRight" to 15, "paddingBottom" to 15, "paddingLeft" to 15, "backgroundColor" to "var(--background-color,#f8f8f8)")), "uni-header-logo" to _pS(_uM("paddingTop" to 15, "paddingRight" to 15, "paddingBottom" to 15, "paddingLeft" to 15, "flexDirection" to "column", "justifyContent" to "center", "alignItems" to "center", "marginTop" to 5)), "uni-header-image" to _pS(_uM("width" to 80, "height" to 80)), "uni-text-box" to _pS(_uM("marginBottom" to 20)), "hello-text" to _pS(_uM("color" to "var(--text-color, #333333)", "fontSize" to 14, "lineHeight" to "20px")), "uni-panel" to _pS(_uM("marginBottom" to 12)), "text-disabled" to _pS(_uM("!color" to "var(--active-color)")), "uni-panel-h" to _pS(_uM("backgroundColor" to "var(--list-background-color)", "!flexDirection" to "row", "!justifyContent" to "space-between", "!alignItems" to "center", "paddingTop" to 12, "paddingRight" to 12, "paddingBottom" to 12, "paddingLeft" to 12)), "uni-panel-h-on" to _pS(_uM("backgroundColor" to "#f0f0f0")), "uni-panel-text" to _pS(_uM("color" to "var(--text-color, #333333)", "fontSize" to 14, "fontWeight" to "normal")), "uni-navigate-item" to _pS(_uM("flexDirection" to "row", "alignItems" to "center", "backgroundColor" to "var(--list-background-color)", "borderTopStyle" to "solid", "borderTopColor" to "#f0f0f0", "borderTopWidth" to 1, "paddingTop" to 12, "paddingRight" to 12, "paddingBottom" to 12, "paddingLeft" to 12, "justifyContent" to "space-between")), "is--active" to _pS(_uM("backgroundColor" to "var(--active-background-color)")), "uni-navigate-text" to _pS(_uM("color" to "var(--text-color, #333333)", "fontSize" to 14, "fontWeight" to "normal")), "left-win-active" to _pS(_uM("!color" to "#007AFF")), "page-scroll-view" to _pS(_uM("flexGrow" to 1, "flexShrink" to 1, "flexBasis" to "0%")), "global-text" to _pS(_uM("color" to "#007AFF", "fontSize" to 18, "fontWeight" to "bold")), "global-box" to _pS(_uM("backgroundColor" to "#E1F5FF", "paddingTop" to 10, "paddingRight" to 10, "paddingBottom" to 10, "paddingLeft" to 10, "marginTop" to 10, "marginRight" to 10, "marginBottom" to 10, "marginLeft" to 10, "borderTopLeftRadius" to 8, "borderTopRightRadius" to 8, "borderBottomRightRadius" to 8, "borderBottomLeftRadius" to 8, "borderTopWidth" to 2, "borderRightWidth" to 2, "borderBottomWidth" to 2, "borderLeftWidth" to 2, "borderTopStyle" to "solid", "borderRightStyle" to "solid", "borderBottomStyle" to "solid", "borderLeftStyle" to "solid", "borderTopColor" to "#007AFF", "borderRightColor" to "#007AFF", "borderBottomColor" to "#007AFF", "borderLeftColor" to "#007AFF")), "global-important-class" to _pS(_uM("!backgroundColor" to "#c6deff", "!borderTopColor" to "#3d7cf5", "!borderRightColor" to "#3d7cf5", "!borderBottomColor" to "#3d7cf5", "!borderLeftColor" to "#3d7cf5")), "global-important-box" to _pS(_uM("!backgroundColor" to "#fff6c2", "!borderTopWidth" to 3, "!borderRightWidth" to 3, "!borderBottomWidth" to 3, "!borderLeftWidth" to 3, "!borderTopStyle" to "solid", "!borderRightStyle" to "solid", "!borderBottomStyle" to "solid", "!borderLeftStyle" to "solid", "!borderTopColor" to "#fcdf02", "!borderRightColor" to "#fcdf02", "!borderBottomColor" to "#fcdf02", "!borderLeftColor" to "#fcdf02")), "issue-27180-box" to _pS(_uM("backgroundColor" to "#FF0000")))
            }
    }
}
val GenAppClass = CreateVueAppComponent(GenApp::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "app", name = "", inheritAttrs = true, inject = Map(), props = Map(), propsNeedCastKeys = _uA(), emits = Map(), components = Map(), styles = GenApp.styles, setup = fun(props: ComponentPublicInstance, ctx: SetupContext): Any? {
        return GenApp.setup(props as GenApp, ctx)
    }
    )
}
, fun(instance): GenApp {
    return GenApp(instance)
}
)
val GenComponentsULinkULinkClass = CreateVueComponent(GenComponentsULinkULink::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "component", name = "", inheritAttrs = GenComponentsULinkULink.inheritAttrs, inject = GenComponentsULinkULink.inject, props = GenComponentsULinkULink.props, propsNeedCastKeys = GenComponentsULinkULink.propsNeedCastKeys, emits = GenComponentsULinkULink.emits, components = GenComponentsULinkULink.components, styles = GenComponentsULinkULink.styles, setup = fun(props: ComponentPublicInstance): Any? {
        return GenComponentsULinkULink.setup(props as GenComponentsULinkULink)
    }
    )
}
, fun(instance, renderer): GenComponentsULinkULink {
    return GenComponentsULinkULink(instance)
}
)
open class ItemChildType (
    open var openCollapse: ((show: Boolean) -> Unit)? = null,
    open var openOrClose: (show: Boolean) -> Unit,
    @JsonNotNull
    open var is_open: Ref<Boolean>,
    @JsonNotNull
    open var elId: String,
) : UTSObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("ItemChildType", "components/uni-collapse/item.type.uts", 1, 13)
    }
}
val GenComponentsUniCollapseItemUniCollapseItemClass = CreateVueComponent(GenComponentsUniCollapseItemUniCollapseItem::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "component", name = GenComponentsUniCollapseItemUniCollapseItem.name, inheritAttrs = GenComponentsUniCollapseItemUniCollapseItem.inheritAttrs, inject = GenComponentsUniCollapseItemUniCollapseItem.inject, props = GenComponentsUniCollapseItemUniCollapseItem.props, propsNeedCastKeys = GenComponentsUniCollapseItemUniCollapseItem.propsNeedCastKeys, emits = GenComponentsUniCollapseItemUniCollapseItem.emits, components = GenComponentsUniCollapseItemUniCollapseItem.components, styles = GenComponentsUniCollapseItemUniCollapseItem.styles, styleIsolation = UniSharedDataComponentStyleIsolation.App, setup = fun(props: ComponentPublicInstance, ctx: SetupContext): Any? {
        return GenComponentsUniCollapseItemUniCollapseItem.setup(props as GenComponentsUniCollapseItemUniCollapseItem, ctx)
    }
    )
}
, fun(instance, renderer): GenComponentsUniCollapseItemUniCollapseItem {
    return GenComponentsUniCollapseItemUniCollapseItem(instance)
}
)
val GenComponentsUniCollapseUniCollapseClass = CreateVueComponent(GenComponentsUniCollapseUniCollapse::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "component", name = GenComponentsUniCollapseUniCollapse.name, inheritAttrs = GenComponentsUniCollapseUniCollapse.inheritAttrs, inject = GenComponentsUniCollapseUniCollapse.inject, props = GenComponentsUniCollapseUniCollapse.props, propsNeedCastKeys = GenComponentsUniCollapseUniCollapse.propsNeedCastKeys, emits = GenComponentsUniCollapseUniCollapse.emits, components = GenComponentsUniCollapseUniCollapse.components, styles = GenComponentsUniCollapseUniCollapse.styles, setup = fun(props: ComponentPublicInstance): Any? {
        return GenComponentsUniCollapseUniCollapse.setup(props as GenComponentsUniCollapseUniCollapse)
    }
    )
}
, fun(instance, renderer): GenComponentsUniCollapseUniCollapse {
    return GenComponentsUniCollapseUniCollapse(instance)
}
)
val pages = _uA<UTSJSONObject>(_uO("path" to "pages/tabBar/component", "style" to _uO("navigationBarTitleText" to "内置组件", "backgroundColorContent" to "@tabBarPagebackgroundColorContent")), _uO("path" to "pages/tabBar/API", "style" to _uO("navigationBarTitleText" to "接口", "backgroundColorContent" to "@tabBarPagebackgroundColorContent")), _uO("path" to "pages/tabBar/CSS", "style" to _uO("navigationBarTitleText" to "CSS", "backgroundColorContent" to "@tabBarPagebackgroundColorContent")), _uO("path" to "pages/tabBar/template", "style" to _uO("navigationBarTitleText" to "模板", "backgroundColorContent" to "@tabBarPagebackgroundColorContent")), _uO("path" to "pages/component/map/map", "group" to "0,6", "style" to _uO("navigationBarTitleText" to "map | 地图")))
val globalStyle: UTSJSONObject = _uO("__\$originalPosition" to UTSSourceMapPosition("globalStyle", "pages.json.uts", 38, 14), "pageOrientation" to "portrait", "navigationBarTitleText" to "Hello uniapp x", "navigationBarTextStyle" to "@navigationBarTextStyle", "navigationBarBackgroundColor" to "@navigationBarBackgroundColor", "backgroundColorContent" to "@backgroundColorContent", "backgroundColor" to "@backgroundColor", "backgroundTextStyle" to "@backgroundTextStyle")
val tabBar: UTSJSONObject = _uO("__\$originalPosition" to UTSSourceMapPosition("tabBar", "pages.json.uts", 47, 14), "color" to "@tabBarColor", "selectedColor" to "@tabBarSelectedColor", "borderStyle" to "@tabBarBorderStyle", "backgroundColor" to "@tabBarBackgroundColor", "list" to _uA(
    _uO("pagePath" to "pages/tabBar/component", "iconPath" to "@tabBarComponentIconPath", "selectedIconPath" to "@tabBarComponentSelectedIconPath", "text" to "组件"),
    _uO("pagePath" to "pages/tabBar/API", "iconPath" to "@tabBarAPIIconPath", "selectedIconPath" to "@tabBarAPISelectedIconPath", "text" to "接口"),
    _uO("pagePath" to "pages/tabBar/CSS", "iconPath" to "@tabBarCSSIconPath", "selectedIconPath" to "@tabBarCSSSelectedIconPath", "text" to "CSS"),
    _uO("pagePath" to "pages/tabBar/template", "iconPath" to "@tabBarTemplateIconPath", "selectedIconPath" to "@tabBarTemplateSelectedIconPath", "text" to "模板")
))
val groups = _uA<UTSJSONObject>(_uO("id" to "component", "name" to "组件", "children" to _uA(
    _uO("id" to "component.global-properties-events", "name" to "全局属性和事件"),
    _uO("id" to "component.view-container", "name" to "视图容器"),
    _uO("id" to "component.basic", "name" to "基础内容"),
    _uO("id" to "component.form", "name" to "表单组件"),
    _uO("id" to "component.navigation", "name" to "导航"),
    _uO("id" to "component.media", "name" to "媒体组件"),
    _uO("id" to "component.map", "name" to "地图"),
    _uO("id" to "component.canvas", "name" to "画布"),
    _uO("id" to "component.web-view", "name" to "网页"),
    _uO("id" to "component.page-meta", "name" to "page-meta"),
    _uO("id" to "component.unicloud", "name" to "unicloud")
)), _uO("id" to "API", "name" to "API", "children" to _uA(
    _uO("id" to "api.global", "name" to "全局"),
    _uO("id" to "api.base", "name" to "基础"),
    _uO("id" to "api.page", "name" to "页面和路由"),
    _uO("id" to "api.network", "name" to "网络"),
    _uO("id" to "api.ui", "name" to "界面"),
    _uO("id" to "api.storage", "name" to "数据存储"),
    _uO("id" to "api.device", "name" to "设备"),
    _uO("id" to "api.media", "name" to "媒体"),
    _uO("id" to "api.file", "name" to "文件"),
    _uO("id" to "api.location", "name" to "位置"),
    _uO("id" to "api.payment", "name" to "支付"),
    _uO("id" to "api.share", "name" to "分享")
)))
val condition: UTSJSONObject = _uO("__\$originalPosition" to UTSSourceMapPosition("condition", "pages.json.uts", 186, 14), "current" to 0, "list" to _uA(
    _uO("name" to "", "path" to "", "query" to "")
))
open class Group (
    @JsonNotNull
    open var id: String,
    @JsonNotNull
    open var name: String,
    open var children: UTSArray<Group?>? = null,
) : UTSObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("Group", "pages/tabBar/generateMenu.uts", 2, 6)
    }
}
open class PageGroup (
    @JsonNotNull
    open var id: String,
    @JsonNotNull
    open var name: String,
    @JsonNotNull
    open var index: Number,
) : UTSObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("PageGroup", "pages/tabBar/generateMenu.uts", 7, 6)
    }
}
open class Page (
    @JsonNotNull
    open var path: String,
    @JsonNotNull
    open var style: UTSJSONObject,
    open var group: String? = null,
) : UTSObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("Page", "pages/tabBar/generateMenu.uts", 12, 6)
    }
}
open class MenuItem (
    @JsonNotNull
    open var id: String,
    @JsonNotNull
    open var name: String,
    @JsonNotNull
    open var index: Number,
    @JsonNotNull
    open var path: String,
    @JsonNotNull
    open var style: UTSJSONObject,
    open var group: String? = null,
    @JsonNotNull
    open var items: UTSArray<MenuItem>,
) : UTSReactiveObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("MenuItem", "pages/tabBar/generateMenu.uts", 17, 13)
    }
    override fun __v_create(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UTSReactiveObject {
        return MenuItemReactiveObject(this, __v_isReadonly, __v_isShallow, __v_skip)
    }
}
class MenuItemReactiveObject : MenuItem, IUTSReactive<MenuItem> {
    override var __v_raw: MenuItem
    override var __v_isReadonly: Boolean
    override var __v_isShallow: Boolean
    override var __v_skip: Boolean
    constructor(__v_raw: MenuItem, __v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean) : super(id = __v_raw.id, name = __v_raw.name, index = __v_raw.index, path = __v_raw.path, style = __v_raw.style, group = __v_raw.group, items = __v_raw.items) {
        this.__v_raw = __v_raw
        this.__v_isReadonly = __v_isReadonly
        this.__v_isShallow = __v_isShallow
        this.__v_skip = __v_skip
    }
    override fun __v_clone(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): MenuItemReactiveObject {
        return MenuItemReactiveObject(this.__v_raw, __v_isReadonly, __v_isShallow, __v_skip)
    }
    override var id: String
        get() {
            return _tRG(__v_raw, "id", __v_raw.id, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("id")) {
                return
            }
            val oldValue = __v_raw.id
            __v_raw.id = value
            _tRS(__v_raw, "id", oldValue, value)
        }
    override var name: String
        get() {
            return _tRG(__v_raw, "name", __v_raw.name, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("name")) {
                return
            }
            val oldValue = __v_raw.name
            __v_raw.name = value
            _tRS(__v_raw, "name", oldValue, value)
        }
    override var index: Number
        get() {
            return _tRG(__v_raw, "index", __v_raw.index, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("index")) {
                return
            }
            val oldValue = __v_raw.index
            __v_raw.index = value
            _tRS(__v_raw, "index", oldValue, value)
        }
    override var path: String
        get() {
            return _tRG(__v_raw, "path", __v_raw.path, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("path")) {
                return
            }
            val oldValue = __v_raw.path
            __v_raw.path = value
            _tRS(__v_raw, "path", oldValue, value)
        }
    override var style: UTSJSONObject
        get() {
            return _tRG(__v_raw, "style", __v_raw.style, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("style")) {
                return
            }
            val oldValue = __v_raw.style
            __v_raw.style = value
            _tRS(__v_raw, "style", oldValue, value)
        }
    override var group: String?
        get() {
            return _tRG(__v_raw, "group", __v_raw.group, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("group")) {
                return
            }
            val oldValue = __v_raw.group
            __v_raw.group = value
            _tRS(__v_raw, "group", oldValue, value)
        }
    override var items: UTSArray<MenuItem>
        get() {
            return _tRG(__v_raw, "items", __v_raw.items, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("items")) {
                return
            }
            val oldValue = __v_raw.items
            __v_raw.items = value
            _tRS(__v_raw, "items", oldValue, value)
        }
}
fun generateMenu(tabBarType: String): UTSArray<MenuItem> {
    var res: UTSArray<MenuItem> = _uA()
    val tabBarPages = UTSAndroid.consoleDebugError(JSON.parse<UTSArray<Page>>(JSON.stringify(pages)), " at pages/tabBar/generateMenu.uts:37")!!.filter(fun(page: Page): Boolean {
        return page.path.startsWith(tabBarType) && hasPageGroup(page.group)
    }
    )
    val groupTree = UTSAndroid.consoleDebugError(JSON.parse<UTSArray<Group?>>(JSON.stringify(groups)), " at pages/tabBar/generateMenu.uts:38")
    var currentMenu: MenuItem? = null
    run {
        var p: Number = 0
        while(p < tabBarPages.length){
            val page = tabBarPages[p]
            var menuItemArr: UTSArray<MenuItem> = res
            val groupIndexList = page.group!!.split(",").map(fun(index: String): Number {
                return parseInt(index)
            }
            )
            var currentGroups: UTSArray<Group?>? = groupTree
            val pageGroups: UTSArray<PageGroup> = _uA()
            var isValidPage = true
            run {
                var i: Number = 0
                while(i < groupIndexList.length){
                    val groupIndex = groupIndexList[i]
                    if (currentGroups == null || groupIndex >= currentGroups.length || currentGroups[groupIndex] == null) {
                        console.warn("页面 " + page.path + " 的 group 配置无效，索引 " + groupIndex + " 越界，已跳过", " at pages/tabBar/generateMenu.uts:64")
                        isValidPage = false
                        break
                    }
                    val safeCurrentGroups = currentGroups!!
                    val safeGroup = safeCurrentGroups[groupIndex]!!
                    if (i > 0) {
                        pageGroups.push(PageGroup(id = safeGroup.id, name = safeGroup.name, index = groupIndex))
                    }
                    currentGroups = safeGroup.children
                    i++
                }
            }
            if (!isValidPage || pageGroups.length === 0) {
                p++
                continue
            }
            val lastGroup = pageGroups[pageGroups.length - 1]
            var hasPageGroup = false
            if ((page.path.endsWith(camelToDash(lastGroup.name)) || page.path.endsWith(camelToDash(lastGroup.name.replace("uni.", "")))) && pageGroups.length > 1) {
                hasPageGroup = true
                pageGroups.pop()
            }
            val groupLength = pageGroups.length
            pageGroups.forEach(fun(group, groupIndex){
                val index = group.index
                val id = group.id
                val name = group.name
                val validIndex = index
                fillMenuArrayWithEmptyMenuItem(menuItemArr, validIndex)
                if (menuItemArr[validIndex].name == "empty") {
                    menuItemArr[validIndex] = MenuItem(id = id.split(".").slice(-1)[0], name = name, index = validIndex, path = "", style = _uO(), group = "", items = _uA<MenuItem>())
                }
                currentMenu = menuItemArr[validIndex]
                if (groupIndex < groupLength - 1) {
                    menuItemArr = menuItemArr[validIndex].items
                }
            }
            )
            val pageMenuItem = MenuItem(id = page.path, name = page.style["navigationBarTitleText"] as String, index = lastGroup.index, path = page.path, style = page.style, group = page.group, items = _uA<MenuItem>())
            if (hasPageGroup && currentMenu != null) {
                val pageIndex = lastGroup.index
                fillMenuArrayWithEmptyMenuItem(currentMenu!!.items, pageIndex)
                if (currentMenu!!.items[pageIndex].name == "empty") {
                    currentMenu!!.items[pageIndex] = pageMenuItem
                } else {
                    currentMenu!!.items.push(pageMenuItem)
                }
            } else {
                currentMenu!!.items.push(pageMenuItem)
            }
            p++
        }
    }
    return removeEmptyItem(res)
}
fun hasPageGroup(value: String?): Boolean {
    return value != null
}
fun camelToDash(reassignedCamelStr: String): String {
    var camelStr = reassignedCamelStr
    camelStr = camelStr.charAt(0).toLowerCase() + camelStr.slice(1)
    return camelStr.replace(UTSRegExp("([A-Z])", "g"), "-\$1").toLowerCase()
}
fun fillMenuArrayWithEmptyMenuItem(arr: UTSArray<MenuItem>, index: Number): Unit {
    val len = arr.length
    run {
        var i: Number = 0
        while(i <= index - (len - 1)){
            arr.push(MenuItem(id = "", name = "empty", index = i, path = "", style = _uO(), group = "", items = _uA<MenuItem>()))
            i++
        }
    }
}
fun removeEmptyItem(arr: UTSArray<MenuItem>): UTSArray<MenuItem> {
    val res = arr.filter(fun(item: MenuItem): Boolean {
        return item.name !== "empty"
    }
    )
    res.forEach(fun(menuItem){
        addSetTabBarPage(menuItem)
        menuItem.items = removeEmptyItem(menuItem.items)
    }
    )
    return res
}
fun addSetTabBarPage(menuItem: MenuItem) {
    val id = menuItem.id
    val name = menuItem.name
    if (id == "page" && name == "页面和路由") {
        menuItem.items.push(MenuItem(id = "set-tab-bar", name = "设置 TabBar", index = 0, path = "set-tab-bar", style = _uO("navigationBarTitleText" to "设置 TabBar"), group = null, items = _uA()))
    }
}
open class StoreListItem (
    @JsonNotNull
    open var enable: Boolean = false,
    @JsonNotNull
    open var id: String,
    @JsonNotNull
    open var name: String,
    @JsonNotNull
    open var scheme: String,
    @JsonNotNull
    open var priority: Number,
) : UTSObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("StoreListItem", "uni_modules/uni-upgrade-center-app/utils/call-check-version.uts", 1, 13)
    }
}
open class UniUpgradeCenterResult (
    @JsonNotNull
    open var _id: String,
    @JsonNotNull
    open var appid: String,
    @JsonNotNull
    open var name: String,
    @JsonNotNull
    open var title: String,
    @JsonNotNull
    open var contents: String,
    @JsonNotNull
    open var url: String,
    @JsonNotNull
    open var platform: UTSArray<String>,
    @JsonNotNull
    open var version: String,
    @JsonNotNull
    open var uni_platform: String,
    @JsonNotNull
    open var stable_publish: Boolean = false,
    @JsonNotNull
    open var is_mandatory: Boolean = false,
    open var is_silently: Boolean? = null,
    @JsonNotNull
    open var create_env: String,
    @JsonNotNull
    open var create_date: Number,
    @JsonNotNull
    open var message: String,
    @JsonNotNull
    open var code: Number,
    @JsonNotNull
    open var type: String,
    open var store_list: UTSArray<StoreListItem>? = null,
    open var min_uni_version: String? = null,
) : UTSObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("UniUpgradeCenterResult", "uni_modules/uni-upgrade-center-app/utils/call-check-version.uts", 8, 13)
    }
}
fun `default`(): UTSPromise<UniUpgradeCenterResult> {
    return UTSPromise<UniUpgradeCenterResult>(fun(resolve, reject){
        val systemInfo = uni_getSystemInfoSync()
        val appId = systemInfo.appId
        val appVersion = systemInfo.appVersion
        if (UTSAndroid.`typeof`(appId) === "string" && UTSAndroid.`typeof`(appVersion) === "string" && appId.length > 0 && appVersion.length > 0) {
            var data: UTSJSONObject = _uO("__\$originalPosition" to UTSSourceMapPosition("data", "uni_modules/uni-upgrade-center-app/utils/call-check-version.uts", 35, 17), "action" to "checkVersion", "appid" to appId, "appVersion" to appVersion, "is_uniapp_x" to true, "wgtVersion" to "0.0.0.0.0.1")
            try {
                uniCloud.callFunction(UniCloudCallFunctionOptions(name = "uni-upgrade-center", data = data)).then(fun(res){
                    val code = res.result["code"]
                    val codeIsNumber = _uA(
                        "Int",
                        "Long",
                        "number"
                    ).includes(UTSAndroid.`typeof`(code))
                    if (codeIsNumber) {
                        if ((code as Number) == 0) {
                            reject(_uO("code" to res.result["code"], "message" to res.result["message"]))
                        } else if ((code as Number) < 0) {
                            reject(_uO("code" to res.result["code"], "message" to res.result["message"]))
                        } else {
                            val result = UTSAndroid.consoleDebugError(JSON.parse<UniUpgradeCenterResult>(JSON.stringify(res.result)), " at uni_modules/uni-upgrade-center-app/utils/call-check-version.uts:63") as UniUpgradeCenterResult
                            resolve(result)
                        }
                    }
                }).`catch`<Unit>(fun(err: Any?){
                    val error = err as UniCloudError
                    if (error.errMsg == "未匹配到云函数[uni-upgrade-center]") {
                        error.errMsg = "【uni-upgrade-center-app】未配置uni-upgrade-center，无法升级。参考: https://uniapp.dcloud.net.cn/uniCloud/upgrade-center.html"
                    }
                    reject(error.errMsg)
                })
            } catch (e: Throwable) {
                reject(e.message)
            }
        } else {
            reject("invalid appid or appVersion")
        }
    }
    )
}
val PACKAGE_INFO_KEY = "__package_info__"
fun default__1(): UTSPromise<UniUpgradeCenterResult> {
    return UTSPromise<UniUpgradeCenterResult>(fun(resolve, reject){
        `default`().then(fun(uniUpgradeCenterResult): UTSPromise<Unit> {
            return wrapUTSPromise(suspend w2@{
                    val code = uniUpgradeCenterResult.code
                    val message = uniUpgradeCenterResult.message
                    val url = uniUpgradeCenterResult.url
                    if (code > 0) {
                        if (UTSRegExp("^cloud:\\/\\/", "").test(url)) {
                            val tcbRes = await(uniCloud.getTempFileURL(UniCloudGetTempFileURLOptions(fileList = _uA(
                                url
                            ))))
                            if (UTSAndroid.`typeof`(tcbRes.fileList[0].tempFileURL) !== "undefined") {
                                uniUpgradeCenterResult.url = tcbRes.fileList[0].tempFileURL
                            }
                        }
                        uni_setStorageSync(PACKAGE_INFO_KEY, uniUpgradeCenterResult)
                        uni_openDialogPage(OpenDialogPageOptions(url = "/uni_modules/uni-upgrade-center-app/pages/uni-app-x/upgrade-popup?local_storage_key=" + PACKAGE_INFO_KEY, disableEscBack = true, fail = fun(err){
                            console.error("更新弹框跳转失败", err, " at uni_modules/uni-upgrade-center-app/utils/check-update.ts:85")
                            uni_removeStorageSync(PACKAGE_INFO_KEY)
                        }))
                        return@w2 resolve(uniUpgradeCenterResult)
                    } else if (code < 0) {
                        console.error(message, " at uni_modules/uni-upgrade-center-app/utils/check-update.ts:93")
                        return@w2 reject(uniUpgradeCenterResult)
                    }
                    return@w2 resolve(uniUpgradeCenterResult)
            })
        }
        ).`catch`(fun(err){
            reject(err)
        }
        )
    }
    )
}
val GenPagesTabBarComponentClass = CreateVueComponent(GenPagesTabBarComponent::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "page", name = "", inheritAttrs = GenPagesTabBarComponent.inheritAttrs, inject = GenPagesTabBarComponent.inject, props = GenPagesTabBarComponent.props, propsNeedCastKeys = GenPagesTabBarComponent.propsNeedCastKeys, emits = GenPagesTabBarComponent.emits, components = GenPagesTabBarComponent.components, styles = GenPagesTabBarComponent.styles, styleIsolation = UniSharedDataComponentStyleIsolation.App, setup = fun(props: ComponentPublicInstance): Any? {
        return GenPagesTabBarComponent.setup(props as GenPagesTabBarComponent)
    }
    )
}
, fun(instance, renderer): GenPagesTabBarComponent {
    return GenPagesTabBarComponent(instance, renderer)
}
)
val GenComponentsPageHeadPageHeadClass = CreateVueComponent(GenComponentsPageHeadPageHead::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "component", name = "", inheritAttrs = GenComponentsPageHeadPageHead.inheritAttrs, inject = GenComponentsPageHeadPageHead.inject, props = GenComponentsPageHeadPageHead.props, propsNeedCastKeys = GenComponentsPageHeadPageHead.propsNeedCastKeys, emits = GenComponentsPageHeadPageHead.emits, components = GenComponentsPageHeadPageHead.components, styles = GenComponentsPageHeadPageHead.styles, setup = fun(props: ComponentPublicInstance): Any? {
        return GenComponentsPageHeadPageHead.setup(props as GenComponentsPageHeadPageHead)
    }
    )
}
, fun(instance, renderer): GenComponentsPageHeadPageHead {
    return GenComponentsPageHeadPageHead(instance)
}
)
val GenComponentsApiSetTabbarApiSetTabbarClass = CreateVueComponent(GenComponentsApiSetTabbarApiSetTabbar::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "component", name = "", inheritAttrs = GenComponentsApiSetTabbarApiSetTabbar.inheritAttrs, inject = GenComponentsApiSetTabbarApiSetTabbar.inject, props = GenComponentsApiSetTabbarApiSetTabbar.props, propsNeedCastKeys = GenComponentsApiSetTabbarApiSetTabbar.propsNeedCastKeys, emits = GenComponentsApiSetTabbarApiSetTabbar.emits, components = GenComponentsApiSetTabbarApiSetTabbar.components, styles = GenComponentsApiSetTabbarApiSetTabbar.styles, setup = fun(props: ComponentPublicInstance): Any? {
        return GenComponentsApiSetTabbarApiSetTabbar.setup(props as GenComponentsApiSetTabbarApiSetTabbar)
    }
    )
}
, fun(instance, renderer): GenComponentsApiSetTabbarApiSetTabbar {
    return GenComponentsApiSetTabbarApiSetTabbar(instance)
}
)
val GenPagesTabBarAPIClass = CreateVueComponent(GenPagesTabBarAPI::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "page", name = "", inheritAttrs = GenPagesTabBarAPI.inheritAttrs, inject = GenPagesTabBarAPI.inject, props = GenPagesTabBarAPI.props, propsNeedCastKeys = GenPagesTabBarAPI.propsNeedCastKeys, emits = GenPagesTabBarAPI.emits, components = GenPagesTabBarAPI.components, styles = GenPagesTabBarAPI.styles, styleIsolation = UniSharedDataComponentStyleIsolation.App, setup = fun(props: ComponentPublicInstance, ctx: SetupContext): Any? {
        return GenPagesTabBarAPI.setup(props as GenPagesTabBarAPI, ctx)
    }
    )
}
, fun(instance, renderer): GenPagesTabBarAPI {
    return GenPagesTabBarAPI(instance, renderer)
}
)
val GenPagesTabBarCSSClass = CreateVueComponent(GenPagesTabBarCSS::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "page", name = "", inheritAttrs = GenPagesTabBarCSS.inheritAttrs, inject = GenPagesTabBarCSS.inject, props = GenPagesTabBarCSS.props, propsNeedCastKeys = GenPagesTabBarCSS.propsNeedCastKeys, emits = GenPagesTabBarCSS.emits, components = GenPagesTabBarCSS.components, styles = GenPagesTabBarCSS.styles, styleIsolation = UniSharedDataComponentStyleIsolation.App, setup = fun(props: ComponentPublicInstance): Any? {
        return GenPagesTabBarCSS.setup(props as GenPagesTabBarCSS)
    }
    )
}
, fun(instance, renderer): GenPagesTabBarCSS {
    return GenPagesTabBarCSS(instance, renderer)
}
)
open class Page__1 (
    @JsonNotNull
    open var name: String,
    open var enable: Boolean? = null,
    @JsonNotNull
    open var url: String,
) : UTSReactiveObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("Page", "pages/tabBar/template.uvue", 55, 8)
    }
    override fun __v_create(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UTSReactiveObject {
        return Page__1ReactiveObject(this, __v_isReadonly, __v_isShallow, __v_skip)
    }
}
class Page__1ReactiveObject : Page__1, IUTSReactive<Page__1> {
    override var __v_raw: Page__1
    override var __v_isReadonly: Boolean
    override var __v_isShallow: Boolean
    override var __v_skip: Boolean
    constructor(__v_raw: Page__1, __v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean) : super(name = __v_raw.name, enable = __v_raw.enable, url = __v_raw.url) {
        this.__v_raw = __v_raw
        this.__v_isReadonly = __v_isReadonly
        this.__v_isShallow = __v_isShallow
        this.__v_skip = __v_skip
    }
    override fun __v_clone(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): Page__1ReactiveObject {
        return Page__1ReactiveObject(this.__v_raw, __v_isReadonly, __v_isShallow, __v_skip)
    }
    override var name: String
        get() {
            return _tRG(__v_raw, "name", __v_raw.name, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("name")) {
                return
            }
            val oldValue = __v_raw.name
            __v_raw.name = value
            _tRS(__v_raw, "name", oldValue, value)
        }
    override var enable: Boolean?
        get() {
            return _tRG(__v_raw, "enable", __v_raw.enable, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("enable")) {
                return
            }
            val oldValue = __v_raw.enable
            __v_raw.enable = value
            _tRS(__v_raw, "enable", oldValue, value)
        }
    override var url: String
        get() {
            return _tRG(__v_raw, "url", __v_raw.url, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("url")) {
                return
            }
            val oldValue = __v_raw.url
            __v_raw.url = value
            _tRS(__v_raw, "url", oldValue, value)
        }
}
open class ListItem (
    @JsonNotNull
    open var id: String,
    @JsonNotNull
    open var name: String,
    @JsonNotNull
    open var open: Boolean = false,
    @JsonNotNull
    open var pages: UTSArray<Page__1>,
    open var url: String? = null,
    open var enable: Boolean? = null,
) : UTSReactiveObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("ListItem", "pages/tabBar/template.uvue", 61, 8)
    }
    override fun __v_create(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UTSReactiveObject {
        return ListItemReactiveObject(this, __v_isReadonly, __v_isShallow, __v_skip)
    }
}
class ListItemReactiveObject : ListItem, IUTSReactive<ListItem> {
    override var __v_raw: ListItem
    override var __v_isReadonly: Boolean
    override var __v_isShallow: Boolean
    override var __v_skip: Boolean
    constructor(__v_raw: ListItem, __v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean) : super(id = __v_raw.id, name = __v_raw.name, open = __v_raw.open, pages = __v_raw.pages, url = __v_raw.url, enable = __v_raw.enable) {
        this.__v_raw = __v_raw
        this.__v_isReadonly = __v_isReadonly
        this.__v_isShallow = __v_isShallow
        this.__v_skip = __v_skip
    }
    override fun __v_clone(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): ListItemReactiveObject {
        return ListItemReactiveObject(this.__v_raw, __v_isReadonly, __v_isShallow, __v_skip)
    }
    override var id: String
        get() {
            return _tRG(__v_raw, "id", __v_raw.id, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("id")) {
                return
            }
            val oldValue = __v_raw.id
            __v_raw.id = value
            _tRS(__v_raw, "id", oldValue, value)
        }
    override var name: String
        get() {
            return _tRG(__v_raw, "name", __v_raw.name, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("name")) {
                return
            }
            val oldValue = __v_raw.name
            __v_raw.name = value
            _tRS(__v_raw, "name", oldValue, value)
        }
    override var open: Boolean
        get() {
            return _tRG(__v_raw, "open", __v_raw.open, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("open")) {
                return
            }
            val oldValue = __v_raw.open
            __v_raw.open = value
            _tRS(__v_raw, "open", oldValue, value)
        }
    override var pages: UTSArray<Page__1>
        get() {
            return _tRG(__v_raw, "pages", __v_raw.pages, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("pages")) {
                return
            }
            val oldValue = __v_raw.pages
            __v_raw.pages = value
            _tRS(__v_raw, "pages", oldValue, value)
        }
    override var url: String?
        get() {
            return _tRG(__v_raw, "url", __v_raw.url, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("url")) {
                return
            }
            val oldValue = __v_raw.url
            __v_raw.url = value
            _tRS(__v_raw, "url", oldValue, value)
        }
    override var enable: Boolean?
        get() {
            return _tRG(__v_raw, "enable", __v_raw.enable, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("enable")) {
                return
            }
            val oldValue = __v_raw.enable
            __v_raw.enable = value
            _tRS(__v_raw, "enable", oldValue, value)
        }
}
val GenPagesTabBarTemplateClass = CreateVueComponent(GenPagesTabBarTemplate::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "page", name = "", inheritAttrs = GenPagesTabBarTemplate.inheritAttrs, inject = GenPagesTabBarTemplate.inject, props = GenPagesTabBarTemplate.props, propsNeedCastKeys = GenPagesTabBarTemplate.propsNeedCastKeys, emits = GenPagesTabBarTemplate.emits, components = GenPagesTabBarTemplate.components, styles = GenPagesTabBarTemplate.styles, styleIsolation = UniSharedDataComponentStyleIsolation.App, setup = fun(props: ComponentPublicInstance): Any? {
        return GenPagesTabBarTemplate.setup(props as GenPagesTabBarTemplate)
    }
    )
}
, fun(instance, renderer): GenPagesTabBarTemplate {
    return GenPagesTabBarTemplate(instance, renderer)
}
)
typealias InputValue = Any
val GenComponentsInputDataInputDataClass = CreateVueComponent(GenComponentsInputDataInputData::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "component", name = "", inheritAttrs = GenComponentsInputDataInputData.inheritAttrs, inject = GenComponentsInputDataInputData.inject, props = GenComponentsInputDataInputData.props, propsNeedCastKeys = GenComponentsInputDataInputData.propsNeedCastKeys, emits = GenComponentsInputDataInputData.emits, components = GenComponentsInputDataInputData.components, styles = GenComponentsInputDataInputData.styles, styleIsolation = UniSharedDataComponentStyleIsolation.App, setup = fun(props: ComponentPublicInstance): Any? {
        return GenComponentsInputDataInputData.setup(props as GenComponentsInputDataInputData)
    }
    )
}
, fun(instance, renderer): GenComponentsInputDataInputData {
    return GenComponentsInputDataInputData(instance)
}
)
val GenComponentsBooleanDataBooleanDataClass = CreateVueComponent(GenComponentsBooleanDataBooleanData::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "component", name = "", inheritAttrs = GenComponentsBooleanDataBooleanData.inheritAttrs, inject = GenComponentsBooleanDataBooleanData.inject, props = GenComponentsBooleanDataBooleanData.props, propsNeedCastKeys = GenComponentsBooleanDataBooleanData.propsNeedCastKeys, emits = GenComponentsBooleanDataBooleanData.emits, components = GenComponentsBooleanDataBooleanData.components, styles = GenComponentsBooleanDataBooleanData.styles, styleIsolation = UniSharedDataComponentStyleIsolation.App, setup = fun(props: ComponentPublicInstance): Any? {
        return GenComponentsBooleanDataBooleanData.setup(props as GenComponentsBooleanDataBooleanData)
    }
    )
}
, fun(instance, renderer): GenComponentsBooleanDataBooleanData {
    return GenComponentsBooleanDataBooleanData(instance)
}
)
open class TypeJestResult (
    @JsonNotNull
    open var translateMarkerMsg: String,
    @JsonNotNull
    open var animationEnd: Boolean = false,
    @JsonNotNull
    open var centerPoints: LocationObject,
    @JsonNotNull
    open var southwest: LocationObject,
    @JsonNotNull
    open var northeast: LocationObject,
    @JsonNotNull
    open var moveToLocationMsg: String,
    @JsonNotNull
    open var scale: Number,
    @JsonNotNull
    open var eventDetailJsonStringify: String,
) : UTSReactiveObject(), IUTSSourceMap {
    override fun `__$getOriginalPosition`(): UTSSourceMapPosition? {
        return UTSSourceMapPosition("TypeJestResult", "pages/component/map/map.uvue", 54, 8)
    }
    override fun __v_create(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): UTSReactiveObject {
        return TypeJestResultReactiveObject(this, __v_isReadonly, __v_isShallow, __v_skip)
    }
}
class TypeJestResultReactiveObject : TypeJestResult, IUTSReactive<TypeJestResult> {
    override var __v_raw: TypeJestResult
    override var __v_isReadonly: Boolean
    override var __v_isShallow: Boolean
    override var __v_skip: Boolean
    constructor(__v_raw: TypeJestResult, __v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean) : super(translateMarkerMsg = __v_raw.translateMarkerMsg, animationEnd = __v_raw.animationEnd, centerPoints = __v_raw.centerPoints, southwest = __v_raw.southwest, northeast = __v_raw.northeast, moveToLocationMsg = __v_raw.moveToLocationMsg, scale = __v_raw.scale, eventDetailJsonStringify = __v_raw.eventDetailJsonStringify) {
        this.__v_raw = __v_raw
        this.__v_isReadonly = __v_isReadonly
        this.__v_isShallow = __v_isShallow
        this.__v_skip = __v_skip
    }
    override fun __v_clone(__v_isReadonly: Boolean, __v_isShallow: Boolean, __v_skip: Boolean): TypeJestResultReactiveObject {
        return TypeJestResultReactiveObject(this.__v_raw, __v_isReadonly, __v_isShallow, __v_skip)
    }
    override var translateMarkerMsg: String
        get() {
            return _tRG(__v_raw, "translateMarkerMsg", __v_raw.translateMarkerMsg, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("translateMarkerMsg")) {
                return
            }
            val oldValue = __v_raw.translateMarkerMsg
            __v_raw.translateMarkerMsg = value
            _tRS(__v_raw, "translateMarkerMsg", oldValue, value)
        }
    override var animationEnd: Boolean
        get() {
            return _tRG(__v_raw, "animationEnd", __v_raw.animationEnd, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("animationEnd")) {
                return
            }
            val oldValue = __v_raw.animationEnd
            __v_raw.animationEnd = value
            _tRS(__v_raw, "animationEnd", oldValue, value)
        }
    override var centerPoints: LocationObject
        get() {
            return _tRG(__v_raw, "centerPoints", __v_raw.centerPoints, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("centerPoints")) {
                return
            }
            val oldValue = __v_raw.centerPoints
            __v_raw.centerPoints = value
            _tRS(__v_raw, "centerPoints", oldValue, value)
        }
    override var southwest: LocationObject
        get() {
            return _tRG(__v_raw, "southwest", __v_raw.southwest, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("southwest")) {
                return
            }
            val oldValue = __v_raw.southwest
            __v_raw.southwest = value
            _tRS(__v_raw, "southwest", oldValue, value)
        }
    override var northeast: LocationObject
        get() {
            return _tRG(__v_raw, "northeast", __v_raw.northeast, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("northeast")) {
                return
            }
            val oldValue = __v_raw.northeast
            __v_raw.northeast = value
            _tRS(__v_raw, "northeast", oldValue, value)
        }
    override var moveToLocationMsg: String
        get() {
            return _tRG(__v_raw, "moveToLocationMsg", __v_raw.moveToLocationMsg, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("moveToLocationMsg")) {
                return
            }
            val oldValue = __v_raw.moveToLocationMsg
            __v_raw.moveToLocationMsg = value
            _tRS(__v_raw, "moveToLocationMsg", oldValue, value)
        }
    override var scale: Number
        get() {
            return _tRG(__v_raw, "scale", __v_raw.scale, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("scale")) {
                return
            }
            val oldValue = __v_raw.scale
            __v_raw.scale = value
            _tRS(__v_raw, "scale", oldValue, value)
        }
    override var eventDetailJsonStringify: String
        get() {
            return _tRG(__v_raw, "eventDetailJsonStringify", __v_raw.eventDetailJsonStringify, __v_isReadonly, __v_isShallow)
        }
        set(value) {
            if (!__v_canSet("eventDetailJsonStringify")) {
                return
            }
            val oldValue = __v_raw.eventDetailJsonStringify
            __v_raw.eventDetailJsonStringify = value
            _tRS(__v_raw, "eventDetailJsonStringify", oldValue, value)
        }
}
val GenPagesComponentMapMapClass = CreateVueComponent(GenPagesComponentMapMap::class.java, fun(): VueComponentOptions {
    return VueComponentOptions(type = "page", name = "", inheritAttrs = GenPagesComponentMapMap.inheritAttrs, inject = GenPagesComponentMapMap.inject, props = GenPagesComponentMapMap.props, propsNeedCastKeys = GenPagesComponentMapMap.propsNeedCastKeys, emits = GenPagesComponentMapMap.emits, components = GenPagesComponentMapMap.components, styles = GenPagesComponentMapMap.styles, setup = fun(props: ComponentPublicInstance, ctx: SetupContext): Any? {
        return GenPagesComponentMapMap.setup(props as GenPagesComponentMapMap, ctx)
    }
    )
}
, fun(instance, renderer): GenPagesComponentMapMap {
    return GenPagesComponentMapMap(instance, renderer)
}
)
val uniStatcollectItems: UTSJSONObject = _uO("__\$originalPosition" to UTSSourceMapPosition("uniStatcollectItems", "main.uts", 7, 7), "uniStatPageLog" to true)
val uniStatOptions: UTSJSONObject = _uO("__\$originalPosition" to UTSSourceMapPosition("uniStatOptions", "main.uts", 10, 7), "enable" to ("development" == "production"), "debug" to false, "collectItems" to uniStatcollectItems)
fun createApp(): UTSJSONObject {
    val app = createSSRApp(GenAppClass)
    app.use(uniStat, uniStatOptions)
    return _uO("app" to app)
}
fun main(app: IApp) {
    enableStyleIsolation()
    definePageRoutes()
    defineAppConfig()
    (createApp()["app"] as VueApp).mount(app, GenUniApp())
}
open class UniAppConfig : io.dcloud.uniapp.appframe.AppConfig {
    override var name: String = "Guard"
    override var appid: String = "__UNI__1F19CB4"
    override var versionName: String = "2.0.2"
    override var versionCode: String = "20002"
    override var uniCompilerVersion: String = "5.05"
    constructor() : super() {}
}
fun definePageRoutes() {
    __uniRoutes.push(UniPageRoute(path = "pages/tabBar/component", component = GenPagesTabBarComponentClass, meta = UniPageMeta(isQuit = true), style = _uM("navigationBarTitleText" to "内置组件", "backgroundColorContent" to "@tabBarPagebackgroundColorContent")))
    __uniRoutes.push(UniPageRoute(path = "pages/tabBar/API", component = GenPagesTabBarAPIClass, meta = UniPageMeta(isQuit = false), style = _uM("navigationBarTitleText" to "接口", "backgroundColorContent" to "@tabBarPagebackgroundColorContent")))
    __uniRoutes.push(UniPageRoute(path = "pages/tabBar/CSS", component = GenPagesTabBarCSSClass, meta = UniPageMeta(isQuit = false), style = _uM("navigationBarTitleText" to "CSS", "backgroundColorContent" to "@tabBarPagebackgroundColorContent")))
    __uniRoutes.push(UniPageRoute(path = "pages/tabBar/template", component = GenPagesTabBarTemplateClass, meta = UniPageMeta(isQuit = false), style = _uM("navigationBarTitleText" to "模板", "backgroundColorContent" to "@tabBarPagebackgroundColorContent")))
    __uniRoutes.push(UniPageRoute(path = "pages/component/map/map", component = GenPagesComponentMapMapClass, meta = UniPageMeta(isQuit = false), style = _uM("navigationBarTitleText" to "map | 地图")))
}
val __uniTabBar: Map<String, Any?>? = _uM("color" to "@tabBarColor", "selectedColor" to "@tabBarSelectedColor", "borderStyle" to "@tabBarBorderStyle", "backgroundColor" to "@tabBarBackgroundColor", "list" to _uA(
    _uM("pagePath" to "pages/tabBar/component", "iconPath" to "@tabBarComponentIconPath", "selectedIconPath" to "@tabBarComponentSelectedIconPath", "text" to "组件"),
    _uM("pagePath" to "pages/tabBar/API", "iconPath" to "@tabBarAPIIconPath", "selectedIconPath" to "@tabBarAPISelectedIconPath", "text" to "接口"),
    _uM("pagePath" to "pages/tabBar/CSS", "iconPath" to "@tabBarCSSIconPath", "selectedIconPath" to "@tabBarCSSSelectedIconPath", "text" to "CSS"),
    _uM("pagePath" to "pages/tabBar/template", "iconPath" to "@tabBarTemplateIconPath", "selectedIconPath" to "@tabBarTemplateSelectedIconPath", "text" to "模板")
))
val __uniLaunchPage: Map<String, Any?> = _uM("url" to "pages/tabBar/component", "style" to _uM("navigationBarTitleText" to "内置组件", "backgroundColorContent" to "@tabBarPagebackgroundColorContent"))
fun defineAppConfig() {
    __uniConfig.entryPagePath = "/pages/tabBar/component"
    __uniConfig.globalStyle = _uM("pageOrientation" to "portrait", "navigationBarTitleText" to "Hello uniapp x", "navigationBarTextStyle" to "@navigationBarTextStyle", "navigationBarBackgroundColor" to "@navigationBarBackgroundColor", "backgroundColorContent" to "@backgroundColorContent", "backgroundColor" to "@backgroundColor", "backgroundTextStyle" to "@backgroundTextStyle")
    __uniConfig.getTabBarConfig = fun(): Map<String, Any>? {
        return _uM("color" to "@tabBarColor", "selectedColor" to "@tabBarSelectedColor", "borderStyle" to "@tabBarBorderStyle", "backgroundColor" to "@tabBarBackgroundColor", "list" to _uA(
            _uM("pagePath" to "pages/tabBar/component", "iconPath" to "@tabBarComponentIconPath", "selectedIconPath" to "@tabBarComponentSelectedIconPath", "text" to "组件"),
            _uM("pagePath" to "pages/tabBar/API", "iconPath" to "@tabBarAPIIconPath", "selectedIconPath" to "@tabBarAPISelectedIconPath", "text" to "接口"),
            _uM("pagePath" to "pages/tabBar/CSS", "iconPath" to "@tabBarCSSIconPath", "selectedIconPath" to "@tabBarCSSSelectedIconPath", "text" to "CSS"),
            _uM("pagePath" to "pages/tabBar/template", "iconPath" to "@tabBarTemplateIconPath", "selectedIconPath" to "@tabBarTemplateSelectedIconPath", "text" to "模板")
        ))
    }
    __uniConfig.tabBar = __uniConfig.getTabBarConfig()
    __uniConfig.conditionUrl = ""
    __uniConfig.uniIdRouter = Map()
    __uniConfig.themeConfig = _uM("light" to _uM("navigationBarTextStyle" to "white", "navigationBarBackgroundColor" to "#007AFF", "backgroundColorContent" to "#efeff4", "tabBarPagebackgroundColorContent" to "#efeff4", "backgroundColor" to "#efeff4", "backgroundTextStyle" to "dark", "tabBarColor" to "#7A7E83", "tabBarSelectedColor" to "#007AFF", "tabBarBorderStyle" to "black", "tabBarBackgroundColor" to "#F8F8F8", "tabBarComponentIconPath" to "static/component.png", "tabBarComponentSelectedIconPath" to "static/componentHL.png", "tabBarAPIIconPath" to "static/api.png", "tabBarAPISelectedIconPath" to "static/apiHL.png", "tabBarCSSIconPath" to "static/css.png", "tabBarCSSSelectedIconPath" to "static/cssHL.png", "tabBarTemplateIconPath" to "static/template.png", "tabBarTemplateSelectedIconPath" to "static/templateHL.png"), "dark" to _uM("navigationBarTextStyle" to "white", "navigationBarBackgroundColor" to "#1F1F1F", "backgroundColor" to "#1F1F1F", "backgroundColorContent" to "#646464", "tabBarPagebackgroundColorContent" to "#1F1F1F", "backgroundTextStyle" to "light", "tabBarColor" to "#cacaca", "tabBarSelectedColor" to "#007AFF", "tabBarBorderStyle" to "white", "tabBarBackgroundColor" to "#1F1F1F", "tabBarComponentIconPath" to "static/component.png", "tabBarComponentSelectedIconPath" to "static/componentHL.png", "tabBarAPIIconPath" to "static/api.png", "tabBarAPISelectedIconPath" to "static/apiHL.png", "tabBarCSSIconPath" to "static/css.png", "tabBarCSSSelectedIconPath" to "static/cssHL.png", "tabBarTemplateIconPath" to "static/template.png", "tabBarTemplateSelectedIconPath" to "static/templateHL.png"))
    __uniConfig.ready = true
}
open class GenUniApp : UniAppImpl() {
    open val vm: GenApp?
        get() {
            return getAppVm() as GenApp?
        }
    open val `$vm`: GenApp?
        get() {
            return getAppVm() as GenApp?
        }
}
fun getApp(): GenUniApp {
    return getUniApp() as GenUniApp
}
