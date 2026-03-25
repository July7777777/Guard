import _easycom_u_link from '@/components/u-link/u-link.vue'
import _easycom_uni_collapse_item from '@/components/uni-collapse-item/uni-collapse-item.vue'
import _easycom_uni_collapse from '@/components/uni-collapse/uni-collapse.vue'
import _easycom_api_set_tabbar from '@/components/api-set-tabbar/api-set-tabbar.vue'
import { generateMenu, MenuItem } from './generateMenu.uts'
  import { state } from '@/store/index.uts'

  // Template refs
  
const __sfc__ = defineComponent({
  __name: 'API',

    styleIsolation: 'app'
  ,
  setup(__props, __setupCtx: SetupContext) {
const __expose = __setupCtx.expose
const __ins = getCurrentInstance()!;
const _ctx = __ins.proxy as InstanceType<typeof __sfc__>;
const _cache = __ins.renderCache;

  

  const activeIndex = inject<Ref<number>>('tabBarCurrentIndex', ref(0))

  const instance = getCurrentInstance()!.proxy!

  const menuData = generateMenu('pages/API')
  const popRef = ref<UniElement | null>(null)
  const categoryRef = ref<ComponentPublicInstance[] | null>(null)

  const menu = ref(menuData as MenuItem[])
  const arrowRightIcon = ref('/static/icons/arrow-right.png')

  const hasLeftWin = computed((): boolean => {
    return !state.noMatchLeftWindow
  })

  const leftWinActive = computed((): string => {
    return state.leftWinActive.slice(1)
  })

  const windowWidth = computed((): number => {
    return uni.getWindowInfo().windowWidth
  })

  const isDarkMode = computed((): boolean => {
    return state.isDarkMode
  })

  const netless = computed((): boolean => {
    return state.netless
  })

  function showPop() {
    const popElement = popRef.value
    if (popElement != null) {
      popElement.style.setProperty("display", "flex")
    }
  }

  function goPage(url : string) {
    if (url == '/set-tab-bar') {
      showPop()
    }else {
      if (hasLeftWin.value) {
        uni.reLaunch({ url })
      } else {
        uni.navigateTo({ url })
      }
    }
  }

  function hidePop() {
    const popElement = popRef.value
    if (popElement != null) {
      popElement.style.setProperty("display", "none")
    }
  }

  function stopClickPop(e : PointerEvent) {
    e.stopPropagation() //点击到pop的非灰色区域，拦截点击事件
  }

  function stopPropagation() {

  }





























  const testOpenDialogPage = () => {
    uni.openDialogPage({
      url: '/pages/API/dialog-page/dialog-5'
    });
  }

  const testCloseDialogPage = () => {
    uni.closeDialogPage();
  }

  __expose({
    testOpenDialogPage,
    testCloseDialogPage
  })


return (): any | null => {

const _component_u_link = resolveEasyComponent("u-link",_easycom_u_link)
const _component_uni_collapse_item = resolveEasyComponent("uni-collapse-item",_easycom_uni_collapse_item)
const _component_uni_collapse = resolveEasyComponent("uni-collapse",_easycom_uni_collapse)
const _component_api_set_tabbar = resolveEasyComponent("api-set-tabbar",_easycom_api_set_tabbar)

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
              src: "/static/apiIndex.png"
            }))
          ])
        : _cC("v-if", true),
      isTrue(!unref(hasLeftWin))
        ? _cE("view", _uM({
            key: 1,
            class: "uni-text-box"
          }), [
            _cE("text", _uM({ class: "hello-text" }), "以下将演示uni-app x接口能力，详细文档见："),
            _cV(_component_u_link, _uM({
              class: "hello-text",
              href: 'https://doc.dcloud.net.cn/uni-app-x/api/',
              text: 'https://doc.dcloud.net.cn/uni-app-x/api/',
              inWhiteList: true
            }), null, 8 /* PROPS */, ["href", "text"])
          ])
        : _cC("v-if", true),
      _cV(_component_uni_collapse, null, _uM({
        default: withSlotCtx((): any[] => [
          _cE(Fragment, null, RenderHelpers.renderList(unref(menu), (menuItem, __key, __index, _cached): any => {
            return _cV(_component_uni_collapse_item, _uM({
              ref_for: true,
              ref_key: "categoryRef",
              ref: categoryRef,
              key: menuItem.id,
              title: menuItem.name,
              class: "uni-panel"
            }), _uM({
              default: withSlotCtx((): any[] => [
                _cE(Fragment, null, RenderHelpers.renderList(menuItem.items, (childMenuItem, __key, __index, _cached): any => {
                  return _cE(Fragment, _uM({
                    key: childMenuItem.id
                  }), [
                    childMenuItem.items.length==0
                      ? _cE("view", _uM({
                          key: 0,
                          class: _nC(["pl", _uM({'uni-navigate-item':childMenuItem.path !== 'set-tab-bar' || unref(windowWidth) <= 768})]),
                          "hover-class": "is--active",
                          onClick: () => {goPage(`/${childMenuItem.path}`)}
                        }), [
                          isTrue(childMenuItem.path !== 'set-tab-bar' || unref(windowWidth) <= 768)
                            ? _cE(Fragment, _uM({ key: 0 }), [
                                _cE("text", _uM({
                                  class: _nC(["uni-navigate-text", _uM({'left-win-active': unref(leftWinActive) === childMenuItem.path && unref(hasLeftWin)})])
                                }), _tD(childMenuItem.style["navigationBarTitleText"]), 3 /* TEXT, CLASS */),
                                _cE("image", _uM({
                                  src: unref(arrowRightIcon),
                                  class: "uni-icon-size"
                                }), null, 8 /* PROPS */, ["src"])
                              ], 64 /* STABLE_FRAGMENT */)
                            : _cC("v-if", true)
                        ], 10 /* CLASS, PROPS */, ["onClick"])
                      : _cV(_component_uni_collapse, _uM({
                          key: 1,
                          style: _nS(_uM({"width":"100%","border-top":"1px solid #f0f0f0"}))
                        }), _uM({
                          default: withSlotCtx((): any[] => [
                            _cV(_component_uni_collapse_item, _uM({
                              title: childMenuItem.name,
                              class: "uni-panel",
                              style: _nS(_uM({"margin-bottom":"0"}))
                            }), _uM({
                              default: withSlotCtx((): any[] => [
                                _cE(Fragment, null, RenderHelpers.renderList(childMenuItem.items, (grandChildMenuItem, __key, __index, _cached): any => {
                                  return _cE("view", _uM({
                                    class: "uni-navigate-item pl",
                                    "hover-class": "is--active",
                                    key: grandChildMenuItem.path,
                                    onClick: () => {goPage(`/${grandChildMenuItem.path}`)}
                                  }), [
                                    _cE("text", _uM({
                                      class: _nC(["uni-navigate-text", _uM({
                      'left-win-active':
                        unref(leftWinActive) === grandChildMenuItem.path && unref(hasLeftWin),
                    })])
                                    }), _tD(grandChildMenuItem.style["navigationBarTitleText"]), 3 /* TEXT, CLASS */),
                                    _cE("image", _uM({
                                      src: unref(arrowRightIcon),
                                      class: "uni-icon-size"
                                    }), null, 8 /* PROPS */, ["src"])
                                  ], 8 /* PROPS */, ["onClick"])
                                }), 128 /* KEYED_FRAGMENT */)
                              ]),
                              _: 2 /* DYNAMIC */
                            }), 1032 /* PROPS, DYNAMIC_SLOTS */, ["title", "style"])
                          ]),
                          _: 2 /* DYNAMIC */
                        }), 1032 /* PROPS, DYNAMIC_SLOTS */, ["style"])
                  ], 64 /* STABLE_FRAGMENT */)
                }), 128 /* KEYED_FRAGMENT */)
              ]),
              _: 2 /* DYNAMIC */
            }), 1032 /* PROPS, DYNAMIC_SLOTS */, ["title"])
          }), 128 /* KEYED_FRAGMENT */)
        ]),
        _: 1 /* STABLE */
      })),
      isTrue(!unref(hasLeftWin))
        ? _cE("view", _uM({
            key: 2,
            ref_key: "popRef",
            ref: popRef,
            onClick: () => {hidePop()},
            class: "popup"
          }), [
            _cE("view", _uM({
              style: _nS(_uM({"width":"90%","background-color":"white"})),
              onClick: withModifiers(stopClickPop, ["stop"])
            }), [
              _cV(_component_api_set_tabbar)
            ], 4 /* STYLE */)
          ], 8 /* PROPS */, ["onClick"])
        : _cC("v-if", true)
    ], 2 /* CLASS */)
  ], 4 /* STYLE */)
}
}

})
export default __sfc__
const GenPagesTabBarAPIStyles = [_uM([["pl", _pS(_uM([["paddingLeft", 18]]))], ["popup", _pS(_uM([["position", "fixed"], ["top", 0], ["bottom", 0], ["left", 0], ["right", 0], ["alignItems", "center"], ["justifyContent", "center"], ["display", "none"], ["backgroundColor", "rgba(16,16,16,0.5)"]]))]])]
