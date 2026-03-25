export const pages = [
	{
		path: "pages/tabBar/component",
		style: {
			navigationBarTitleText: "内置组件",
			backgroundColorContent: "@tabBarPagebackgroundColorContent"
		}
	},
	{
		path: "pages/tabBar/API",
		style: {
			navigationBarTitleText: "接口",
			backgroundColorContent: "@tabBarPagebackgroundColorContent"
		}
	},
	{
		path: "pages/tabBar/CSS",
		style: {
			navigationBarTitleText: "CSS",
			backgroundColorContent: "@tabBarPagebackgroundColorContent"
		}
	},
	{
		path: "pages/tabBar/template",
		style: {
			navigationBarTitleText: "模板",
			backgroundColorContent: "@tabBarPagebackgroundColorContent"
		}
	},
	{
		path: "pages/component/map/map",
		group: "0,6",
		style: {
			navigationBarTitleText: "map | 地图"
		}
	}
];
export const globalStyle = {
	pageOrientation: "portrait",
	navigationBarTitleText: "Hello uniapp x",
	navigationBarTextStyle: "@navigationBarTextStyle",
	navigationBarBackgroundColor: "@navigationBarBackgroundColor",
	backgroundColorContent: "@backgroundColorContent",
	backgroundColor: "@backgroundColor",
	backgroundTextStyle: "@backgroundTextStyle"
};
export const tabBar = {
	color: "@tabBarColor",
	selectedColor: "@tabBarSelectedColor",
	borderStyle: "@tabBarBorderStyle",
	backgroundColor: "@tabBarBackgroundColor",
	list: [
		{
			pagePath: "pages/tabBar/component",
			iconPath: "@tabBarComponentIconPath",
			selectedIconPath: "@tabBarComponentSelectedIconPath",
			text: "组件"
		},
		{
			pagePath: "pages/tabBar/API",
			iconPath: "@tabBarAPIIconPath",
			selectedIconPath: "@tabBarAPISelectedIconPath",
			text: "接口"
		},
		{
			pagePath: "pages/tabBar/CSS",
			iconPath: "@tabBarCSSIconPath",
			selectedIconPath: "@tabBarCSSSelectedIconPath",
			text: "CSS"
		},
		{
			pagePath: "pages/tabBar/template",
			iconPath: "@tabBarTemplateIconPath",
			selectedIconPath: "@tabBarTemplateSelectedIconPath",
			text: "模板"
		}
	]
};
export const groups = [
	{
		id: "component",
		name: "组件",
		children: [
			{
				id: "component.global-properties-events",
				name: "全局属性和事件"
			},
			{
				id: "component.view-container",
				name: "视图容器"
			},
			{
				id: "component.basic",
				name: "基础内容"
			},
			{
				id: "component.form",
				name: "表单组件"
			},
			{
				id: "component.navigation",
				name: "导航"
			},
			{
				id: "component.media",
				name: "媒体组件"
			},
			{
				id: "component.map",
				name: "地图"
			},
			{
				id: "component.canvas",
				name: "画布"
			},
			{
				id: "component.web-view",
				name: "网页"
			},
			{
				id: "component.page-meta",
				name: "page-meta"
			},
			{
				id: "component.unicloud",
				name: "unicloud"
			}
		]
	},
	{
		id: "API",
		name: "API",
		children: [
			{
				id: "api.global",
				name: "全局"
			},
			{
				id: "api.base",
				name: "基础"
			},
			{
				id: "api.page",
				name: "页面和路由"
			},
			{
				id: "api.network",
				name: "网络"
			},
			{
				id: "api.ui",
				name: "界面"
			},
			{
				id: "api.storage",
				name: "数据存储"
			},
			{
				id: "api.device",
				name: "设备"
			},
			{
				id: "api.media",
				name: "媒体"
			},
			{
				id: "api.file",
				name: "文件"
			},
			{
				id: "api.location",
				name: "位置"
			},
			{
				id: "api.payment",
				name: "支付"
			},
			{
				id: "api.share",
				name: "分享"
			}
		]
	}
];
export const subPackages = [
];
export const condition = {
	current: 0,
	list: [
		{
			name: "",
			path: "",
			query: ""
		}
	]
};
export default {
	pages: pages,
	globalStyle: globalStyle,
	tabBar: tabBar,
	groups: groups,
	subPackages: subPackages,
	condition: condition
};
