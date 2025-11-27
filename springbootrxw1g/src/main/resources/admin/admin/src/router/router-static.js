import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
    import news from '@/views/modules/news/list'
    import yonghubaoxiu from '@/views/modules/yonghubaoxiu/list'
    import aboutus from '@/views/modules/aboutus/list'
    import baoxiufenpei from '@/views/modules/baoxiufenpei/list'
    import baoxiuleixing from '@/views/modules/baoxiuleixing/list'
    import haocaixinxi from '@/views/modules/haocaixinxi/list'
    import weixiuxinxi from '@/views/modules/weixiuxinxi/list'
    import weixiugong from '@/views/modules/weixiugong/list'
    import systemintro from '@/views/modules/systemintro/list'
    import yonghu from '@/views/modules/yonghu/list'
    import tongzhigonggao from '@/views/modules/tongzhigonggao/list'
    import pingjiafankui from '@/views/modules/pingjiafankui/list'
    import config from '@/views/modules/config/list'
    import haocaishiyongjilu from '@/views/modules/haocaishiyongjilu/list'


//2.配置路由   注意：名字
const routes = [{
    path: '/index',
    name: '系统首页',
    component: Index,
    children: [{
      // 这里不设置值，是把main作为默认页面
      path: '/',
      name: '系统首页',
      component: Home,
      meta: {icon:'', title:'center'}
    }, {
      path: '/updatePassword',
      name: '修改密码',
      component: UpdatePassword,
      meta: {icon:'', title:'updatePassword'}
    }, {
      path: '/pay',
      name: '支付',
      component: pay,
      meta: {icon:'', title:'pay'}
    }, {
      path: '/center',
      name: '个人信息',
      component: center,
      meta: {icon:'', title:'center'}
    }
      ,{
	path: '/news',
        name: '校园信息',
        component: news
      }
      ,{
	path: '/yonghubaoxiu',
        name: '用户报修',
        component: yonghubaoxiu
      }
      ,{
	path: '/aboutus',
        name: '关于我们',
        component: aboutus
      }
      ,{
	path: '/baoxiufenpei',
        name: '报修分配',
        component: baoxiufenpei
      }
      ,{
	path: '/baoxiuleixing',
        name: '报修类型',
        component: baoxiuleixing
      }
      ,{
	path: '/haocaixinxi',
        name: '耗材信息',
        component: haocaixinxi
      }
      ,{
	path: '/weixiuxinxi',
        name: '维修信息',
        component: weixiuxinxi
      }
      ,{
	path: '/weixiugong',
        name: '维修工',
        component: weixiugong
      }
      ,{
	path: '/systemintro',
        name: '系统简介',
        component: systemintro
      }
      ,{
	path: '/yonghu',
        name: '用户',
        component: yonghu
      }
      ,{
	path: '/tongzhigonggao',
        name: '通知公告',
        component: tongzhigonggao
      }
      ,{
	path: '/pingjiafankui',
        name: '评价反馈',
        component: pingjiafankui
      }
      ,{
	path: '/config',
        name: '轮播图管理',
        component: config
      }
      ,{
	path: '/haocaishiyongjilu',
        name: '耗材使用记录',
        component: haocaishiyongjilu
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: Login,
    meta: {icon:'', title:'login'}
  },
  {
    path: '/register',
    name: 'register',
    component: register,
    meta: {icon:'', title:'register'}
  },
  {
    path: '/',
    name: '系统首页',
    redirect: '/index'
  }, /*默认跳转路由*/
  {
    path: '*',
    component: NotFound
  }
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
  mode: 'hash',
  /*hash模式改为history*/
  routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
   return originalPush.call(this, location).catch(err => err)
}
export default router;
