import _easycom_u_link from '@/components/u-link/u-link.vue'
import _easycom_uni_collapse_item from '@/components/uni-collapse-item/uni-collapse-item.vue'
import _easycom_uni_collapse from '@/components/uni-collapse/uni-collapse.vue'
import { generateMenu, MenuItem } from './generateMenu.uts'
  import checkUpdate from '@/uni_modules/uni-upgrade-center-app/utils/check-update'

  import { state } from '@/store/index.uts'

  // Template refs
  
const __sfc__ = defineComponent({
  __name: 'component',

    styleIsolation: 'app'
  ,
  setup(__props) {
const __ins = getCurrentInstance()!;
const _ctx = __ins.proxy as InstanceType<typeof __sfc__>;
const _cache = __ins.renderCache;

  

  const activeIndex = inject<Ref<number>>('tabBarCurrentIndex', ref(0))

  const instance = getCurrentInstance()!.proxy!

  const menuData = generateMenu('pages/component')

  const categoryRef = ref<ComponentPublicInstance[] | null>(null)

  const menu = ref(menuData as MenuItem[])
  const arrowRightIcon = ref('/static/icons/arrow-right.png' as string.ImageURIString)
  const pageHiden = ref(false)

  const hasLeftWin = computed((): boolean => {
    return !state.noMatchLeftWindow
  })

  const leftWinActive = computed((): string => {
    return state.leftWinActive.slice(1)
  })

  const isDarkMode = computed((): boolean => {
    return state.isDarkMode
  })

  const netless = computed((): boolean => {
    return state.netless
  })

  function goPage(url : string) {
    if (hasLeftWin.value) {
      uni.reLaunch({ url })
    } else {
      uni.navigateTo({ url })
    }
  }











  onReady(() => {

    if (process.env.NODE_ENV !== 'development') {
      uni.getPrivacySetting({
        success(res) {
          if (res.needAuthorization) {
            let cbId: number = 0
            cbId = uni.onPrivacyAuthorizationChange(() => {
              checkUpdate()
              uni.offPrivacyAuthorizationChange(cbId)
            })
          } else {
            checkUpdate()
          }
        }
      })
    }

  })

  onPageShow(() => {
    pageHiden.value = false
  })

  onHide(() => {
    pageHiden.value = true
  })

  onBeforeUnmount(() => {
    uni.showTabBar()?.catch(_ => { })
  })


















return (): any | null => {

const _component_u_link = resolveEasyComponent("u-link",_easycom_u_link)
const _component_uni_collapse_item = resolveEasyComponent("uni-collapse-item",_easycom_uni_collapse_item)
const _component_uni_collapse = resolveEasyComponent("uni-collapse",_easycom_uni_collapse)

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
              src: "/static/componentIndex.png"
            }))
          ])
        : _cC("v-if", true),
      isTrue(!unref(hasLeftWin))
        ? _cE("view", _uM({
            key: 1,
            class: "uni-text-box"
          }), [
            _cE("text", _uM({ class: "hello-text" }), "uni-app x内置组件，展示样式仅供参考，文档详见："),
            _cV(_component_u_link, _uM({
              class: "hello-text",
              href: 'https://doc.dcloud.net.cn/uni-app-x/component/',
              text: 'https://doc.dcloud.net.cn/uni-app-x/component/',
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
                          class: "uni-navigate-item pl",
                          "hover-class": "is--active",
                          onClick: () => {goPage(`/${childMenuItem.path}`)}
                        }), [
                          _cE("text", _uM({
                            class: _nC(["uni-navigate-text", _uM({
                  'left-win-active': unref(leftWinActive) === childMenuItem.path && unref(hasLeftWin),
                })])
                          }), _tD(childMenuItem.style["navigationBarTitleText"]), 3 /* TEXT, CLASS */),
                          _cE("image", _uM({
                            src: unref(arrowRightIcon),
                            class: "uni-icon-size"
                          }), null, 8 /* PROPS */, ["src"])
                        ], 8 /* PROPS */, ["onClick"])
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
      }))
    ], 2 /* CLASS */)
  ], 4 /* STYLE */)
}
}

})
export default __sfc__
const GenPagesTabBarComponentStyles = [_uM([["pl", _pS(_uM([["paddingLeft", 18]]))]])]
