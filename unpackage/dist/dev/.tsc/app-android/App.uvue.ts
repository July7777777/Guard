import { state, updateGlobalData, setLifeCycleNum, checkSystemTheme } from '@/store/index.uts'


  
const __sfc__ = defineApp({
  __name: 'App',
  setup(__props, __setupCtx: SetupContext) {
const __expose = __setupCtx.expose
const __ins = getCurrentInstance()!;
const _ctx = __ins.proxy as InstanceType<typeof __sfc__>;
const _cache = __ins.renderCache;

  let firstBackTime = 0


  onLaunch((res : OnLaunchOptions) => {
    updateGlobalData('launchOptions', res)

    // 自动化测试
    setLifeCycleNum(state.lifeCycleNum + 1000)
    console.log('App Launch', " at App.uvue:13")

    // 页面性能分析
      // const performance = uni.getPerformance()
      // const observer1: PerformanceObserver = performance.createObserver(
      //   (entryList: PerformanceObserverEntryList) => {
      //     console.log('observer1:entryList.getEntries()' +JSON.stringify(entryList.getEntries()))
      //   }
      // )
      // observer1.observe({
      //   entryTypes: ['render', 'navigation'],
      // } as PerformanceObserverOptions)
      // 统计上报 - 应用启动

      uni.report({
      	name: 'uni-app-launch',
      	options: res,
      	success(res_data) {
      		console.log(res_data, " at App.uvue:31");
      	}, fail(err) {
      		console.log(err, " at App.uvue:33");
      	}
      })


    if (process.env.NODE_ENV !== 'development') { //真机运行可以注释此条件
      uni.getPrivacySetting({
        success(res1){
            if(res1.needAuthorization){






              uni.openDialogPage({ url: '/pages/component/button/privacy' })

            }
        }
      })
    }

    // 获取系统主题
    checkSystemTheme();
  })

  const getRedirectUrl = (scheme : string | null, ulink : string | null) : string | null => {
    //解析scheme或universal link启动直达页面：
    //scheme格式：uniappx://redirect/pages/component/view/view?key=value  //其中redirect后为页面路径
    //universal link格式：https://uniappx.dcloud.net.cn/ulink/redirect.html?url=%2Fpages%2Fcomponent%2Fview%2Fview%3Fkey%3Dvalue  //通用链接路径需固定，?后面的url参数为直达页面路径，注意url字段值需做url编码（可使用encodeURIComponent方法）
    let url : string | null = null;
    if (null != scheme && scheme.length > 0) {
      const PATHPRE = 'redirect';
      let parts : string | null = null;
      let pos = scheme.search('//');
      if (pos > 0) {
        parts = scheme.substring(pos + 2);
      }
      if (null != parts && parts.startsWith(PATHPRE)) {
        url = parts.substring(PATHPRE.length);
      }
    } else if (null != ulink && ulink.length > 0) {
      const PATH = 'ulink/redirect.html';
      let parts = ulink.split('?');
      if (parts.length > 1 && parts[0].endsWith(PATH) && parts[1].length > 0) {
        parts[1].split('&').forEach((e) => {
          let params = e.split('=');
          if (params.length > 1 && params[0].length > 0 && params[1].length > 0) {
            if ('url' == params[0]) {
              if (null == url) {
                url = UTSAndroid.consoleDebugError(decodeURIComponent(params[1]), " at App.uvue:83");
              }
            }
          }
        });
      }
    }
    return url;
  }

  onAppShow((res : OnShowOptions) => {
    updateGlobalData('showOptions', res)

    // 处理scheme或通用链接直达
    let url = getRedirectUrl(res.appScheme, res.appLink);
    if (null != url) {
      uni.navigateTo({
        url: url
      })
    }

    // 自动化测试
    setLifeCycleNum(state.lifeCycleNum + 100)
    console.log('App Show', " at App.uvue:106")


    // 统计上报 - 应用显示
    uni.report({
    	name: 'uni-app-show',
    	success(res_data) {
    		console.log(res_data, " at App.uvue:113");
    	}, fail(err) {
    		console.log(err, " at App.uvue:115");
    	}
    })

  })
  onAppHide(() => {
    // 自动化测试
    setLifeCycleNum(state.lifeCycleNum - 100)
    console.log('App Hide', " at App.uvue:123")

    // 统计上报 - 应用进入后台

    uni.report({
    	name: 'uni-app-hide',
    	success(res) {
    		console.log(res, " at App.uvue:130");
    	}, fail(err) {
    		console.log(err, " at App.uvue:132");
    	}
    })

  })

  onLastPageBackPress(() => {
    // 自动化测试
    setLifeCycleNum(state.lifeCycleNum - 1000)
    console.log('App LastPageBackPress', " at App.uvue:141")
    if (firstBackTime == 0) {
      uni.showToast({
        title: '再按一次退出应用',
        position: 'bottom',
      })
      firstBackTime = Date.now()
      setTimeout(() => {
        firstBackTime = 0
      }, 2000)
    } else if (Date.now() - firstBackTime < 2000) {
      firstBackTime = Date.now()
      uni.exit()
    }
  })
  onExit(() => {
    console.log('App Exit', " at App.uvue:157")
  })

  onError((err : any) => {
    console.log('App Error', err, " at App.uvue:161")
    setLifeCycleNum(state.lifeCycleNum + 100)
    // 统计上报 - 应用发生错误

    uni.report({
    	name: 'uni-app-error',
    	options: err,
    	success(res) {
    		console.log(res, " at App.uvue:169");
    	}, fail(err) {
    		console.log(err, " at App.uvue:171");
    	}
    })

  })
  const increaseLifeCycleNum = () => {
    setLifeCycleNum(state.lifeCycleNum + 100)
    console.log('App increaseLifeCycleNum', " at App.uvue:178")
  }

  __expose({
    increaseLifeCycleNum,
  })
return (): any | null => { return null } }
})
export default __sfc__
const GenAppStyles = [_uM([["theme-light", _pS(_uM([["--list-background-color", "#ffffff"], ["--background-color", "#f8f8f8"], ["--active-color", "#a0a0a0"], ["--active-background-color", "#f8f8f8"], ["--text-color", "#333333"], ["--border-color", "rgba(0, 0, 0, .06)"]]))], ["theme-dark", _pS(_uM([["--list-background-color", "#2d2d2d"], ["--background-color", "#1a1a1a"], ["--active-color", "#8f8f8f"], ["--active-background-color", "#3b3b3b"], ["--text-color", "#ffffff"], ["--border-color", "rgba(255, 255, 255, 0.1)"]]))], ["uni-padding-wrap", _pS(_uM([["paddingTop", 0], ["paddingRight", 15], ["paddingBottom", 0], ["paddingLeft", 15]]))], ["uni-title", _pS(_uM([["paddingTop", 10], ["paddingRight", 0], ["paddingBottom", 10], ["paddingLeft", 0]]))], ["uni-title-text", _pS(_uM([["fontSize", 15], ["fontWeight", "bold"], ["color", "var(--text-color, #333333)"]]))], ["uni-subtitle-text", _pS(_uM([["color", "#888888"], ["fontSize", 12], ["fontWeight", "bold"], ["marginTop", 5]]))], ["uni-info", _pS(_uM([["fontSize", 12], ["color", "#999999"]]))], ["uni-common-mb", _pS(_uM([["marginBottom", 15]]))], ["uni-common-pb", _pS(_uM([["paddingBottom", 15]]))], ["uni-common-pl", _pS(_uM([["paddingLeft", 15]]))], ["uni-common-mt", _pS(_uM([["marginTop", 15]]))], ["uni-hello-text", _pS(_uM([["color", "var(--text-color, #333333)"], ["lineHeight", "22px"]]))], ["uni-tips", _pS(_uM([["fontSize", 13], ["color", "#0958d9"], ["backgroundColor", "#e6f4ff"], ["borderLeftWidth", 4], ["borderLeftStyle", "solid"], ["borderLeftColor", "#91caff"], ["paddingTop", 10], ["paddingRight", 12], ["paddingBottom", 10], ["paddingLeft", 12], ["borderTopLeftRadius", 4], ["borderTopRightRadius", 4], ["borderBottomRightRadius", 4], ["borderBottomLeftRadius", 4], ["marginTop", 10], ["marginRight", 10], ["marginBottom", 10], ["marginLeft", 10]]))], ["uni-list", _pS(_uM([["backgroundColor", "var(--list-background-color,#ffffff)"], ["position", "relative"], ["display", "flex"], ["flexDirection", "column"], ["borderBottomWidth", 1], ["borderBottomStyle", "solid"], ["borderBottomColor", "#c8c7cc"]]))], ["uni-list-cell", _pS(_uM([["position", "relative"], ["display", "flex"], ["flexDirection", "row"], ["justifyContent", "space-between"], ["alignItems", "center"]]))], ["uni-list-cell-padding", _pS(_uM([["paddingTop", 10], ["paddingRight", 15], ["paddingBottom", 10], ["paddingLeft", 15]]))], ["uni-list-cell-line", _pS(_uM([["borderBottomWidth", 1], ["borderBottomStyle", "solid"], ["borderBottomColor", "var(--border-color, rgba(0, 0, 0, .06))"]]))], ["uni-list-cell-hover", _pS(_uM([["backgroundColor", "var(--active-background-color,#f8f8f8)"]]))], ["uni-list-cell-pd", _pS(_uM([["paddingTop", 11], ["paddingRight", 15], ["paddingBottom", 11], ["paddingLeft", 0]]))], ["uni-list-cell-left", _pS(_uM([["paddingTop", 0], ["paddingRight", 15], ["paddingBottom", 0], ["paddingLeft", 10]]))], ["uni-list-cell-db", _pS(_uM([["flexGrow", 1], ["flexShrink", 1], ["flexBasis", "0%"]]))], ["uni-list-cell-right", _pS(_uM([["flexGrow", 1], ["flexShrink", 1], ["flexBasis", "0%"]]))], ["uni-list-cell-db-text", _pS(_uM([["width", "100%"]]))], ["uni-label", _pS(_uM([["width", 105]]))], ["uni-input", _pS(_uM([["height", 25], ["paddingTop", 8], ["paddingRight", 13], ["paddingBottom", 8], ["paddingLeft", 13], ["fontSize", 14], ["flexGrow", 1], ["flexShrink", 1], ["flexBasis", "0%"], ["boxSizing", "content-box"], ["backgroundImage", "none"], ["backgroundColor", "var(--list-background-color,#ffffff)"]]))], ["uni-flex", _pS(_uM([["flexDirection", "row"]]))], ["uni-flex-item", _pS(_uM([["flexGrow", 1], ["flexShrink", 1], ["flexBasis", "0%"]]))], ["uni-row", _pS(_uM([["flexDirection", "row"]]))], ["uni-column", _pS(_uM([["flexDirection", "column"]]))], ["uni-bg-red", _pS(_uM([["backgroundImage", "none"], ["backgroundColor", "#F76260"]]))], ["uni-bg-green", _pS(_uM([["backgroundImage", "none"], ["backgroundColor", "#09BB07"]]))], ["uni-bg-blue", _pS(_uM([["backgroundImage", "none"], ["backgroundColor", "#007AFF"]]))], ["uni-btn-v", _pS(_uM([["paddingTop", 5], ["paddingRight", 0], ["paddingBottom", 5], ["paddingLeft", 0]]))], ["uni-btn", _pS(_uM([["marginTop", 10]]))], ["uni-link", _pS(_uM([["color", "#576B95"], ["fontSize", 13]]))], ["uni-center", _pS(_uM([["flexDirection", "row"], ["justifyContent", "center"]]))], ["uni-textarea", _pS(_uM([["paddingTop", 9], ["paddingRight", 9], ["paddingBottom", 9], ["paddingLeft", 9], ["lineHeight", 1.6], ["fontSize", 14]]))], ["uni-icon-size", _pS(_uM([["width", 14], ["height", 14]]))], ["uni-container", _pS(_uM([["paddingTop", 15], ["paddingRight", 15], ["paddingBottom", 15], ["paddingLeft", 15], ["backgroundColor", "var(--background-color,#f8f8f8)"]]))], ["uni-header-logo", _pS(_uM([["paddingTop", 15], ["paddingRight", 15], ["paddingBottom", 15], ["paddingLeft", 15], ["flexDirection", "column"], ["justifyContent", "center"], ["alignItems", "center"], ["marginTop", 5]]))], ["uni-header-image", _pS(_uM([["width", 80], ["height", 80]]))], ["uni-text-box", _pS(_uM([["marginBottom", 20]]))], ["hello-text", _pS(_uM([["color", "var(--text-color, #333333)"], ["fontSize", 14], ["lineHeight", "20px"]]))], ["uni-panel", _pS(_uM([["marginBottom", 12]]))], ["text-disabled", _pS(_uM([["!color", "var(--active-color)"]]))], ["uni-panel-h", _pS(_uM([["backgroundColor", "var(--list-background-color)"], ["!flexDirection", "row"], ["!justifyContent", "space-between"], ["!alignItems", "center"], ["paddingTop", 12], ["paddingRight", 12], ["paddingBottom", 12], ["paddingLeft", 12]]))], ["uni-panel-h-on", _pS(_uM([["backgroundColor", "#f0f0f0"]]))], ["uni-panel-text", _pS(_uM([["color", "var(--text-color, #333333)"], ["fontSize", 14], ["fontWeight", "normal"]]))], ["uni-navigate-item", _pS(_uM([["flexDirection", "row"], ["alignItems", "center"], ["backgroundColor", "var(--list-background-color)"], ["borderTopStyle", "solid"], ["borderTopColor", "#f0f0f0"], ["borderTopWidth", 1], ["paddingTop", 12], ["paddingRight", 12], ["paddingBottom", 12], ["paddingLeft", 12], ["justifyContent", "space-between"]]))], ["is--active", _pS(_uM([["backgroundColor", "var(--active-background-color)"]]))], ["uni-navigate-text", _pS(_uM([["color", "var(--text-color, #333333)"], ["fontSize", 14], ["fontWeight", "normal"]]))], ["left-win-active", _pS(_uM([["!color", "#007AFF"]]))], ["page-scroll-view", _pS(_uM([["flexGrow", 1], ["flexShrink", 1], ["flexBasis", "0%"]]))], ["global-text", _pS(_uM([["color", "#007AFF"], ["fontSize", 18], ["fontWeight", "bold"]]))], ["global-box", _pS(_uM([["backgroundColor", "#E1F5FF"], ["paddingTop", 10], ["paddingRight", 10], ["paddingBottom", 10], ["paddingLeft", 10], ["marginTop", 10], ["marginRight", 10], ["marginBottom", 10], ["marginLeft", 10], ["borderTopLeftRadius", 8], ["borderTopRightRadius", 8], ["borderBottomRightRadius", 8], ["borderBottomLeftRadius", 8], ["borderTopWidth", 2], ["borderRightWidth", 2], ["borderBottomWidth", 2], ["borderLeftWidth", 2], ["borderTopStyle", "solid"], ["borderRightStyle", "solid"], ["borderBottomStyle", "solid"], ["borderLeftStyle", "solid"], ["borderTopColor", "#007AFF"], ["borderRightColor", "#007AFF"], ["borderBottomColor", "#007AFF"], ["borderLeftColor", "#007AFF"]]))], ["global-important-class", _pS(_uM([["!backgroundColor", "#c6deff"], ["!borderTopColor", "#3d7cf5"], ["!borderRightColor", "#3d7cf5"], ["!borderBottomColor", "#3d7cf5"], ["!borderLeftColor", "#3d7cf5"]]))], ["global-important-box", _pS(_uM([["!backgroundColor", "#fff6c2"], ["!borderTopWidth", 3], ["!borderRightWidth", 3], ["!borderBottomWidth", 3], ["!borderLeftWidth", 3], ["!borderTopStyle", "solid"], ["!borderRightStyle", "solid"], ["!borderBottomStyle", "solid"], ["!borderLeftStyle", "solid"], ["!borderTopColor", "#fcdf02"], ["!borderRightColor", "#fcdf02"], ["!borderBottomColor", "#fcdf02"], ["!borderLeftColor", "#fcdf02"]]))], ["issue-27180-box", _pS(_uM([["backgroundColor", "#FF0000"]]))]])]
