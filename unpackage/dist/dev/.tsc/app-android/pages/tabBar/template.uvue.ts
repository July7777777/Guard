import _easycom_u_link from '@/components/u-link/u-link.vue'
import { state } from '@/store/index.uts'

  type Page = { __$originalPosition?: UTSSourceMapPosition<"Page", "pages/tabBar/template.uvue", 55, 8>;
    name : string
    enable ?: boolean
    url : string
  }

  type ListItem = { __$originalPosition?: UTSSourceMapPosition<"ListItem", "pages/tabBar/template.uvue", 61, 8>;
    id : string
    name : string
    open : boolean
    pages : Page[]
    url ?: string
    enable ?: boolean
  }
  
const __sfc__ = defineComponent({
  __name: 'template',

    styleIsolation: 'app'
  ,
  setup(__props) {
const __ins = getCurrentInstance()!;
const _ctx = __ins.proxy as InstanceType<typeof __sfc__>;
const _cache = __ins.renderCache;





  

  const activeIndex = inject<Ref<number>>('tabBarCurrentIndex', ref(0))

  const instance = getCurrentInstance()?.proxy

  const list = ref<ListItem[]>([





































    {
      id: 'long-list',
      url: 'long-list',
      name: '左右滑动长列表',
      open: false,
      enable: true,
      pages: [







        {
          name: '顶部banner长列表（嵌套滚动）',
          url: 'long-list-nested'
        },
        {
          name: '顶部banner瀑布流长列表（嵌套滚动）',
          url: 'long-waterflow-nested'
        },

        {
          name: '顶部搜索框随时下移长列表',
          url: 'long-list'
        }
      ] as Page[],
    },
    {
      id: 'list-news',
      url: 'list-news',
      name: '列表到详情（吸顶）',
      open: false,
      pages: [] as Page[],
    },

    {
      id: 'long-list-deleteable',
      url: 'long-list-deleteable',
      name: '带删除的不等高长列表',
      open: false,
      pages: [] as Page[],
    },


    {
      id: 'long-list-batch',
      url: 'long-list-batch',
      name: '分批加载长列表',
      open: false,
      pages: [] as Page[],
    },
    {
      id: 'custom-long-list',
      url: 'custom-long-list',
      name: '回收复用长列表',
      open: false,
      pages: [] as Page[],
    },

    {
      id: 'swiper-list',
      url: 'swiper-list',
      name: 'swiper-list',
      open: false,
      pages: [
        {
          name: '下划线样式',
          url: 'swiper-list'
        },
        {
          name: '字体放大样式',
          url: 'swiper-list2'
        },
      ] as Page[],
    },
    {
      id: 'scroll-fold-nav',
      url: 'scroll-fold-nav',
      name: '随滚动折叠的导航栏',
      open: false,
      pages: [] as Page[],
    },

    {
      id: 'pull-zoom-image',
      url: 'pull-zoom-image',
      name: '下拉缩放顶部封面图',
      open: false,
      pages: [] as Page[],
    },
    {
      id: 'scroll-sticky',
      url: 'scroll-sticky',
      name: 'scroll-view自定义滚动吸顶',
      open: false,
      pages: [] as Page[],
    },

    {
      id: 'navbar-lite',
      url: 'navbar-lite',
      name: '自定义导航栏',
      open: false,
      pages: [] as Page[],
    },
    {
      id: 'nav-transparent',
      url: 'nav-transparent',
      name: '自定义透明渐变导航栏',
      open: false,
      pages: [] as Page[],
    },
    {
      id: 'custom-tab-bar',
      url: 'custom-tab-bar',
      name: '自定义TabBar',
      open: false,
      enable: true,
      pages: [] as Page[],
    },{
      id: 'swiper-vertical-video',
      url: 'swiper-vertical-video',
      name: '竖滑视频',
      open: false,
      pages: [] as Page[],
    },

    {
      id: 'ai-chat',
      url: 'ai-chat',
      name: 'ai-chat聊天示例',
      open: false,
      pages: [] as Page[],
    },

    {
      id: 'half-screen',
      url: 'half-screen',
      name: '半屏弹窗',
      open: false,
      pages: [] as Page[],
    },
    {
      id: 'drop-card',
      url: 'drop-card',
      name: '划走式卡片',
      open: false,
      pages: [] as Page[],
    },
    {
      id: 'calendar',

      url: 'calendar',




      name: '日历',
      open: false,
      pages: [] as Page[],
    },

    {
      id: 'schema',
      url: 'schema',
      name: '打开外部链接',
      open: false,
      pages: [] as Page[],
    },


























    {
      id: 'about',
      url: 'about',
      name: '关于',
      open: false,
      pages: [] as Page[],
    }
  ] as ListItem[])
  const arrowUpIcon = ref('/static/icons/arrow-up.png')
  const arrowDownIcon = ref('/static/icons/arrow-down.png')
  const arrowRightIcon = ref('/static/icons/arrow-right.png')

  const hasLeftWin = computed(() : boolean => {
    return !state.noMatchLeftWindow
  })
  const leftWinActive = computed(() : string => {
    return state.leftWinActive.split('/')[3]
  })
  const isDarkMode = computed(() : boolean => {
    return state.isDarkMode
  })
  const netless = computed(() : boolean => {
    return state.netless
  })

  function goDetailPage(e : Page) {
    if (e.enable == false) {
      uni.showToast({
        icon: 'none',
        title: '暂不支持',
      })
      return
    }
    const url =
      e.url.indexOf('platform') > -1
        ? e.url
        : `/pages/template/${e.url}/${e.url}`
    if (hasLeftWin.value) {
      uni.reLaunch({ url })
    } else {
      uni.navigateTo({ url
      ,fail() {
        console.log('页面跳转失败：' + url, " at pages/tabBar/template.uvue:348")
      }
      })
    }
  }

  function triggerCollapse(index : number, item : ListItem) {
    if (item.pages.length == 0) {
      const page : Page = {
        name: item.name,
        enable: item.enable,
        url: item.url!,
      }
      goDetailPage(page)
      return
    }
    for (var i = 0; i < list.value.length; ++i) {
      if (index == i) {
        list.value[i].open = !list.value[i].open
      } else {
        list.value[i].open = false
      }
    }
  }




























  onMounted(() => {





    // 预请求网络，只发送head请求，预先完成dns解析和tcp握手，提升后续请求速度
    uni.request({
      url: 'https://unidemo.dcloud.net.cn', // 替换为实际请求的URL
      method: 'HEAD',
      success: (res) => {
        console.log('预热网络成功', res, " at pages/tabBar/template.uvue:411")
      },
      fail: (err) => {
        console.log('预热网络失败', err, " at pages/tabBar/template.uvue:414");
      }
    })
  })

return (): any | null => {

const _component_u_link = resolveEasyComponent("u-link",_easycom_u_link)

  return _cE("scroll-view", _uM({
    style: _nS(_uM({"flex":"1"})),
    "enable-back-to-top": "true"
  }), [
    _cE("view", _uM({
      class: _nC(["uni-container", unref(isDarkMode) ? 'theme-dark' : 'theme-light'])
    }), [
      isTrue(!unref(hasLeftWin))
        ? _cE("view", _uM({
            key: 0,
            class: "uni-header-logo"
          }), [
            _cE("image", _uM({
              class: "uni-header-image",
              src: "/static/templateIndex.png"
            }))
          ])
        : _cC("v-if", true),
      isTrue(!unref(hasLeftWin))
        ? _cE("view", _uM({
            key: 1,
            class: "uni-text-box"
          }), [
            _cE("text", _uM({ class: "hello-text" }), "以下是部分模板示例，更多模板见插件市场："),
            _cV(_component_u_link, _uM({
              class: "hello-text",
              href: "https://ext.dcloud.net.cn",
              text: 'https://ext.dcloud.net.cn',
              inWhiteList: true
            }), null, 8 /* PROPS */, ["text"])
          ])
        : _cC("v-if", true),
      _cE(Fragment, null, RenderHelpers.renderList(unref(list), (item, index, __index, _cached): any => {
        return _cE("view", _uM({
          class: "uni-panel",
          key: item.id
        }), [
          _cE("view", _uM({
            "hover-class": "is--active",
            class: "uni-panel-h",
            onClick: () => {triggerCollapse(index, item)}
          }), [
            _cE("text", _uM({
              class: _nC(["uni-panel-text", item.enable == false || item.open == true ? 'text-disabled' : '',item.url == unref(leftWinActive) && item.pages.length == 0 ? 'left-win-active' : ''])
            }), _tD(item.name), 3 /* TEXT, CLASS */),
            _cE("image", _uM({
              src: 
              item.pages.length > 0
                ? item.open
                  ? unref(arrowUpIcon)
                  : unref(arrowDownIcon)
                : unref(arrowRightIcon)
            ,
              class: "uni-icon-size"
            }), null, 8 /* PROPS */, ["src"])
          ], 8 /* PROPS */, ["onClick"]),
          isTrue(item.open)
            ? _cE("view", _uM({ key: 0 }), [
                _cE(Fragment, null, RenderHelpers.renderList(item.pages, (page, key, __index, _cached): any => {
                  return _cE("view", _uM({
                    style: _nS(_uM({"padding-left":"18px"})),
                    class: "uni-navigate-item",
                    "hover-class": page.enable == false ? '' : 'is--active',
                    key: key,
                    onClick: () => {goDetailPage(page)}
                  }), [
                    _cE("text", _uM({
                      class: _nC(["uni-navigate-text", _uM({'left-win-active': unref(leftWinActive) === page.url  && unref(hasLeftWin),'text-disabled' : page.enable == false})])
                    }), _tD(page.name), 3 /* TEXT, CLASS */),
                    _cE("image", _uM({
                      src: unref(arrowRightIcon),
                      class: "uni-icon-size"
                    }), null, 8 /* PROPS */, ["src"])
                  ], 12 /* STYLE, PROPS */, ["hover-class", "onClick"])
                }), 128 /* KEYED_FRAGMENT */)
              ])
            : _cC("v-if", true)
        ])
      }), 128 /* KEYED_FRAGMENT */)
    ], 2 /* CLASS */)
  ], 4 /* STYLE */)
}
}

})
export default __sfc__
const GenPagesTabBarTemplateStyles = [_uM([["uni-panel-h", _pS(_uM([["paddingTop", 12], ["paddingRight", 18], ["paddingBottom", 12], ["paddingLeft", 18]]))]])]
