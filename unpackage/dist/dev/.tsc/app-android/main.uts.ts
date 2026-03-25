import 'D:/HBuilderX/plugins/uniapp-cli-vite/node_modules/@dcloudio/uni-console/src/runtime/app/index.ts';// 仅测试 console.log 时机问题
import './test-main-console.uts'

import { uniStat } from '@/uni_modules/uni-stat/plugin.uts'

import App from './App.uvue'

import { createSSRApp } from 'vue'

// 统计配置
const uniStatcollectItems = {
	uniStatPageLog: true
}

const uniStatOptions = {
  enable: process.env.NODE_ENV == 'production',
	debug: false,
	collectItems: uniStatcollectItems,
}

export function createApp() {
  const app = createSSRApp(App)

  app.use(uniStat, uniStatOptions)

  // app.mixin({
  //   onReady() {
  //     setTimeout(() => {
  //       __f__('log','at main.uts:29',(this as BasePage).$nativePage!.getDomJson())
  //     }, 100)
  //   }
  // })
  return {
    app
  }
}
// 此注释必须放在此文件的最后一行，用于测试issue#18520

export function main(app: IApp) {
    enableStyleIsolation();
    definePageRoutes();
    defineAppConfig();
    (createApp()['app'] as VueApp).mount(app, GenUniApp());
}

export class UniAppConfig extends io.dcloud.uniapp.appframe.AppConfig {
    override name: string = "Guard"
    override appid: string = "__UNI__1F19CB4"
    override versionName: string = "2.0.2"
    override versionCode: string = "20002"
    override uniCompilerVersion: string = "5.05"
    
    constructor() { super() }
}

import GenPagesTabBarComponentClass from './pages/tabBar/component.uvue'
import GenPagesTabBarAPIClass from './pages/tabBar/API.uvue'
import GenPagesTabBarCSSClass from './pages/tabBar/CSS.uvue'
import GenPagesTabBarTemplateClass from './pages/tabBar/template.uvue'
import GenPagesComponentMapMapClass from './pages/component/map/map.uvue'
function definePageRoutes() {
__uniRoutes.push({ path: "pages/tabBar/component", component: GenPagesTabBarComponentClass, meta: { isQuit: true } as UniPageMeta, style: _uM([["navigationBarTitleText","内置组件"],["backgroundColorContent","@tabBarPagebackgroundColorContent"]]) } as UniPageRoute)
__uniRoutes.push({ path: "pages/tabBar/API", component: GenPagesTabBarAPIClass, meta: { isQuit: false } as UniPageMeta, style: _uM([["navigationBarTitleText","接口"],["backgroundColorContent","@tabBarPagebackgroundColorContent"]]) } as UniPageRoute)
__uniRoutes.push({ path: "pages/tabBar/CSS", component: GenPagesTabBarCSSClass, meta: { isQuit: false } as UniPageMeta, style: _uM([["navigationBarTitleText","CSS"],["backgroundColorContent","@tabBarPagebackgroundColorContent"]]) } as UniPageRoute)
__uniRoutes.push({ path: "pages/tabBar/template", component: GenPagesTabBarTemplateClass, meta: { isQuit: false } as UniPageMeta, style: _uM([["navigationBarTitleText","模板"],["backgroundColorContent","@tabBarPagebackgroundColorContent"]]) } as UniPageRoute)
__uniRoutes.push({ path: "pages/component/map/map", component: GenPagesComponentMapMapClass, meta: { isQuit: false } as UniPageMeta, style: _uM([["navigationBarTitleText","map | 地图"]]) } as UniPageRoute)
}
const __uniTabBar: Map<string, any | null> | null = _uM([["color","@tabBarColor"],["selectedColor","@tabBarSelectedColor"],["borderStyle","@tabBarBorderStyle"],["backgroundColor","@tabBarBackgroundColor"],["list",[_uM([["pagePath","pages/tabBar/component"],["iconPath","@tabBarComponentIconPath"],["selectedIconPath","@tabBarComponentSelectedIconPath"],["text","组件"]]),_uM([["pagePath","pages/tabBar/API"],["iconPath","@tabBarAPIIconPath"],["selectedIconPath","@tabBarAPISelectedIconPath"],["text","接口"]]),_uM([["pagePath","pages/tabBar/CSS"],["iconPath","@tabBarCSSIconPath"],["selectedIconPath","@tabBarCSSSelectedIconPath"],["text","CSS"]]),_uM([["pagePath","pages/tabBar/template"],["iconPath","@tabBarTemplateIconPath"],["selectedIconPath","@tabBarTemplateSelectedIconPath"],["text","模板"]])]]])
const __uniLaunchPage: Map<string, any | null> = _uM([["url","pages/tabBar/component"],["style",_uM([["navigationBarTitleText","内置组件"],["backgroundColorContent","@tabBarPagebackgroundColorContent"]])]])
function defineAppConfig(){
  __uniConfig.entryPagePath = '/pages/tabBar/component'
  __uniConfig.globalStyle = _uM([["pageOrientation","portrait"],["navigationBarTitleText","Hello uniapp x"],["navigationBarTextStyle","@navigationBarTextStyle"],["navigationBarBackgroundColor","@navigationBarBackgroundColor"],["backgroundColorContent","@backgroundColorContent"],["backgroundColor","@backgroundColor"],["backgroundTextStyle","@backgroundTextStyle"]])
  __uniConfig.getTabBarConfig = ():Map<string, any> | null =>  _uM([["color","@tabBarColor"],["selectedColor","@tabBarSelectedColor"],["borderStyle","@tabBarBorderStyle"],["backgroundColor","@tabBarBackgroundColor"],["list",[_uM([["pagePath","pages/tabBar/component"],["iconPath","@tabBarComponentIconPath"],["selectedIconPath","@tabBarComponentSelectedIconPath"],["text","组件"]]),_uM([["pagePath","pages/tabBar/API"],["iconPath","@tabBarAPIIconPath"],["selectedIconPath","@tabBarAPISelectedIconPath"],["text","接口"]]),_uM([["pagePath","pages/tabBar/CSS"],["iconPath","@tabBarCSSIconPath"],["selectedIconPath","@tabBarCSSSelectedIconPath"],["text","CSS"]]),_uM([["pagePath","pages/tabBar/template"],["iconPath","@tabBarTemplateIconPath"],["selectedIconPath","@tabBarTemplateSelectedIconPath"],["text","模板"]])]]])
  __uniConfig.tabBar = __uniConfig.getTabBarConfig()
  __uniConfig.conditionUrl = ''
  __uniConfig.uniIdRouter = new Map()
  __uniConfig.themeConfig = _uM([["light",_uM([["navigationBarTextStyle","white"],["navigationBarBackgroundColor","#007AFF"],["backgroundColorContent","#efeff4"],["tabBarPagebackgroundColorContent","#efeff4"],["backgroundColor","#efeff4"],["backgroundTextStyle","dark"],["tabBarColor","#7A7E83"],["tabBarSelectedColor","#007AFF"],["tabBarBorderStyle","black"],["tabBarBackgroundColor","#F8F8F8"],["tabBarComponentIconPath","static/component.png"],["tabBarComponentSelectedIconPath","static/componentHL.png"],["tabBarAPIIconPath","static/api.png"],["tabBarAPISelectedIconPath","static/apiHL.png"],["tabBarCSSIconPath","static/css.png"],["tabBarCSSSelectedIconPath","static/cssHL.png"],["tabBarTemplateIconPath","static/template.png"],["tabBarTemplateSelectedIconPath","static/templateHL.png"]])],["dark",_uM([["navigationBarTextStyle","white"],["navigationBarBackgroundColor","#1F1F1F"],["backgroundColor","#1F1F1F"],["backgroundColorContent","#646464"],["tabBarPagebackgroundColorContent","#1F1F1F"],["backgroundTextStyle","light"],["tabBarColor","#cacaca"],["tabBarSelectedColor","#007AFF"],["tabBarBorderStyle","white"],["tabBarBackgroundColor","#1F1F1F"],["tabBarComponentIconPath","static/component.png"],["tabBarComponentSelectedIconPath","static/componentHL.png"],["tabBarAPIIconPath","static/api.png"],["tabBarAPISelectedIconPath","static/apiHL.png"],["tabBarCSSIconPath","static/css.png"],["tabBarCSSSelectedIconPath","static/cssHL.png"],["tabBarTemplateIconPath","static/template.png"],["tabBarTemplateSelectedIconPath","static/templateHL.png"]])]])
  __uniConfig.ready = true
}
