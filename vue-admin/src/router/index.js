import Vue from 'vue'
import Router from 'vue-router'

Vue.use(Router)

/* Layout */
import Layout from '@/layout'
import {title} from '@/settings'

/**
 * Note: sub-menu only appear when route children.length >= 1
 * Detail see: https://panjiachen.github.io/vue-element-admin-site/guide/essentials/router-and-nav.html
 *
 * hidden: true                   if set true, item will not show in the sidebar(default is false)
 * alwaysShow: true               if set true, will always show the root menu
 *                                if not set alwaysShow, when item has more than one children route,
 *                                it will becomes nested mode, otherwise not show the root menu
 * redirect: noRedirect           if set noRedirect will no redirect in the breadcrumb
 * name:'router-name'             the name is used by <keep-alive> (must set!!!)
 * meta : {
    roles: ['admin','editor']    control the page roles (you can set multiple roles)
    title: 'title'               the name show in sidebar and breadcrumb (recommend set)
    icon: 'svg-name'/'el-icon-x' the icon show in the sidebar
    breadcrumb: false            if set false, the item will hidden in breadcrumb(default is true)
    activeMenu: '/example/list'  if set path, the sidebar will highlight the path you set
  }
 */

/**
 * constantRoutes
 * a base page that does not have permission requirements
 * all roles can be accessed
 */
export const constantRoutes = [
  {
    path: '/login',
    component: () => import('@/views/login/index'),
    hidden: true
  },

  {
    path: '/404',
    component: () => import('@/views/404'),
    hidden: true
  },

  {
    path: '/',
    component: Layout,
    meta: {title: '车辆管理系统', icon: 'dashboard'},
    children: [{
      path: '/',
      name: 'index',
      component: () => import('@/views/dashboard/index'),
      meta: {title: '首页', icon: 'dashboard'}
    }, {
      path: '/user',
      name: 'user',
      component: () => import('@/views/user/index'),
      meta: {title: '用户管理', icon: 'dashboard'}
    }, {
      path: '/comment',
      name: 'comment',
      component: () => import('@/views/comment/index'),
      meta: {title: '评论管理', icon: 'dashboard'}
    },
    {
      path: '/order',
      name: 'order',
      component: () => import('@/views/order/index'),
      meta: {title: '订单管理', icon: 'dashboard'}
    }, {
      path: '/orderInfo',
      name: 'orderInfo',
      component: () => import('@/views/order/orderInfo'),
      hidden: true,
      meta: {title: '订单详情管理', icon: 'dashboard'}
    }, {
      path: '/userInfo',
      name: 'userInfo',
      component: () => import('@/views/user/userInfo'),
      hidden: true,
      meta: {title: '用户信息', icon: 'dashboard'}
    },
    {
      path: '/car',
      name: 'car',
      component: () => import('@/views/car/index'),
      meta: {title: '车辆系列管理', icon: 'dashboard'}
    }, {
      path: '/carInfo',
      name: 'carInfo',
      component: () => import('@/views/car/carInfo'),
      hidden: true,
      meta: {title: '车辆管理', icon: 'dashboard'}
    },
    {
      path: '/accessory',
      name: 'Accessory',
      component: () => import('@/views/accessory/index'),
      meta: {title: '车辆配件管理', icon: 'dashboard'}
    },
    {
      path: '/insurance',
      name: 'Insurance',
      component: () => import('@/views/insurance/index'),
      meta: {title: '商业保险管理', icon: 'dashboard'}
    },
    {
      path: '/necessaryExpenses',
      name: 'necessaryExpenses',
      component: () => import('@/views/necessaryExpenses/index'),
      meta: {title: '必要花费管理', icon: 'dashboard'}
    },
    {
      path: '/subsidy',
      name: 'subsidy',
      component: () => import('@/views/subsidy/index'),
      meta: {title: '国补管理', icon: 'dashboard'}
    },
  ]
  },

  // 404 page must be placed at the end !!!
  {path: '*', redirect: '/404', hidden: true}
]

const createRouter = () => new Router({
  mode: 'history', // require service support
  scrollBehavior: () => ({y: 0}),
  routes: constantRoutes
})

const router = createRouter()

// Detail see: https://github.com/vuejs/vue-router/issues/1234#issuecomment-357941465
export function resetRouter() {
  const newRouter = createRouter()
  router.matcher = newRouter.matcher // reset router
}

export default router
