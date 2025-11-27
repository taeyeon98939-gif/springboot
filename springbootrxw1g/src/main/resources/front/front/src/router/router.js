import VueRouter from 'vue-router'

//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import yonghuList from '../pages/yonghu/list'
import yonghuDetail from '../pages/yonghu/detail'
import yonghuAdd from '../pages/yonghu/add'
import weixiugongList from '../pages/weixiugong/list'
import weixiugongDetail from '../pages/weixiugong/detail'
import weixiugongAdd from '../pages/weixiugong/add'
import baoxiuleixingList from '../pages/baoxiuleixing/list'
import baoxiuleixingDetail from '../pages/baoxiuleixing/detail'
import baoxiuleixingAdd from '../pages/baoxiuleixing/add'
import yonghubaoxiuList from '../pages/yonghubaoxiu/list'
import yonghubaoxiuDetail from '../pages/yonghubaoxiu/detail'
import yonghubaoxiuAdd from '../pages/yonghubaoxiu/add'
import baoxiufenpeiList from '../pages/baoxiufenpei/list'
import baoxiufenpeiDetail from '../pages/baoxiufenpei/detail'
import baoxiufenpeiAdd from '../pages/baoxiufenpei/add'
import weixiuxinxiList from '../pages/weixiuxinxi/list'
import weixiuxinxiDetail from '../pages/weixiuxinxi/detail'
import weixiuxinxiAdd from '../pages/weixiuxinxi/add'
import pingjiafankuiList from '../pages/pingjiafankui/list'
import pingjiafankuiDetail from '../pages/pingjiafankui/detail'
import pingjiafankuiAdd from '../pages/pingjiafankui/add'
import haocaixinxiList from '../pages/haocaixinxi/list'
import haocaixinxiDetail from '../pages/haocaixinxi/detail'
import haocaixinxiAdd from '../pages/haocaixinxi/add'
import haocaishiyongjiluList from '../pages/haocaishiyongjilu/list'
import haocaishiyongjiluDetail from '../pages/haocaishiyongjilu/detail'
import haocaishiyongjiluAdd from '../pages/haocaishiyongjilu/add'
import tongzhigonggaoList from '../pages/tongzhigonggao/list'
import tongzhigonggaoDetail from '../pages/tongzhigonggao/detail'
import tongzhigonggaoAdd from '../pages/tongzhigonggao/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'yonghu',
					component: yonghuList
				},
				{
					path: 'yonghuDetail',
					component: yonghuDetail
				},
				{
					path: 'yonghuAdd',
					component: yonghuAdd
				},
				{
					path: 'weixiugong',
					component: weixiugongList
				},
				{
					path: 'weixiugongDetail',
					component: weixiugongDetail
				},
				{
					path: 'weixiugongAdd',
					component: weixiugongAdd
				},
				{
					path: 'baoxiuleixing',
					component: baoxiuleixingList
				},
				{
					path: 'baoxiuleixingDetail',
					component: baoxiuleixingDetail
				},
				{
					path: 'baoxiuleixingAdd',
					component: baoxiuleixingAdd
				},
				{
					path: 'yonghubaoxiu',
					component: yonghubaoxiuList
				},
				{
					path: 'yonghubaoxiuDetail',
					component: yonghubaoxiuDetail
				},
				{
					path: 'yonghubaoxiuAdd',
					component: yonghubaoxiuAdd
				},
				{
					path: 'baoxiufenpei',
					component: baoxiufenpeiList
				},
				{
					path: 'baoxiufenpeiDetail',
					component: baoxiufenpeiDetail
				},
				{
					path: 'baoxiufenpeiAdd',
					component: baoxiufenpeiAdd
				},
				{
					path: 'weixiuxinxi',
					component: weixiuxinxiList
				},
				{
					path: 'weixiuxinxiDetail',
					component: weixiuxinxiDetail
				},
				{
					path: 'weixiuxinxiAdd',
					component: weixiuxinxiAdd
				},
				{
					path: 'pingjiafankui',
					component: pingjiafankuiList
				},
				{
					path: 'pingjiafankuiDetail',
					component: pingjiafankuiDetail
				},
				{
					path: 'pingjiafankuiAdd',
					component: pingjiafankuiAdd
				},
				{
					path: 'haocaixinxi',
					component: haocaixinxiList
				},
				{
					path: 'haocaixinxiDetail',
					component: haocaixinxiDetail
				},
				{
					path: 'haocaixinxiAdd',
					component: haocaixinxiAdd
				},
				{
					path: 'haocaishiyongjilu',
					component: haocaishiyongjiluList
				},
				{
					path: 'haocaishiyongjiluDetail',
					component: haocaishiyongjiluDetail
				},
				{
					path: 'haocaishiyongjiluAdd',
					component: haocaishiyongjiluAdd
				},
				{
					path: 'tongzhigonggao',
					component: tongzhigonggaoList
				},
				{
					path: 'tongzhigonggaoDetail',
					component: tongzhigonggaoDetail
				},
				{
					path: 'tongzhigonggaoAdd',
					component: tongzhigonggaoAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
