/**
 * @description: 路由页面列表
 */

const ListPage = () => import("@/views/list/list.vue");

const routes = [
  {
    path: '/',
    component: () => import('@/views/layout/layout.vue'),
    redirect: '/login',
    children: [
      {
        path: '/home',
        component: () => import('@/views/home/home.vue'),
        meta: {
          title: '首页'
        },        
      },
      {
        path: '/center',
        component: () => import('@/views/center.vue'),
        meta: {
          title: '个人信息'
        },
      },
      {
        path: '/updatePassword',
        component: () => import('@/views/updatePassword.vue'),
        meta: {
          title: '修改密码',
        },
      },
      {
        path: '/config/:type',
        component: ListPage,
      },
      {
        path: '/yonghu',
        component: ListPage,
        meta: {
          title: "用户",
        },        
      },  
      {
        path: '/jiuzhuzhe',
        component: ListPage,
        meta: {
          title: "救助者",
        },        
      },  
      {
        path: '/chongwuzhonglei',
        component: ListPage,
        meta: {
          title: "宠物种类",
        },        
      },  
      {
        path: '/liulangdongwu',
        component: ListPage,
        meta: {
          title: "流浪动物",
        },        
      },  
      {
        path: '/lingyangxinxi',
        component: ListPage,
        meta: {
          title: "领养信息",
        },        
      },  
      {
        path: '/lingyanghetong',
        component: ListPage,
        meta: {
          title: "领养合同",
        },        
      },  
      {
        path: '/huifangjilu',
        component: ListPage,
        meta: {
          title: "回访记录",
        },        
      },  
      {
        path: '/jiuzhuxinxi',
        component: ListPage,
        meta: {
          title: "救助信息",
        },        
      },  
      {
        path: '/jiuzhuchuli',
        component: ListPage,
        meta: {
          title: "救助处理",
        },        
      },  
      {
        path: '/tongzhigonggao',
        component: ListPage,
        meta: {
          title: "通知公告",
        },        
      },  
      {
        path: '/forum',
        component: ListPage,
        meta: {
          title: "论坛",
        },        
      },  
      {
        path: '/forumtype',
        component: ListPage,
        meta: {
          title: "论坛类型",
        },        
      },  
      {
        path: '/chat',
        component: ListPage,
        meta: {
          title: "在线咨询",
        },        
      },  
      {
        path: '/syslog',
        component: ListPage,
        meta: {
          title: "系统日志",
        },        
      },  
      {
        path: '/storeup',
        component: ListPage,
        meta: {
          title: "收藏表",
        },        
      },  
      {
        path: '/aboutus',
        component: ListPage,
        meta: {
          title: "关于我们",
        },        
      },  
      {
        path: '/sensitivewords',
        component: ListPage,
        meta: {
          title: "敏感词",
        },        
      },  
      {
        path: '/users',
        component: ListPage,
        meta: {
          title: "管理员",
        },        
      },  
      {
        path: '/menu',
        component: () => import("@/views/menu.vue"),      
      }, 
      {
        path: '/discussliulangdongwu',
        component: ListPage,
        meta: {
          title: "流浪动物评论",
        },        
      },  
      {
        path: '/discussjiuzhuchuli',
        component: ListPage,
        meta: {
          title: "救助处理评论",
        },        
      },  
    ],
  },
  {
    path: '/login',
    component: () => import('@/views/login/login.vue'),
    meta: {
      title: "登录",
    },
  },
  {
    path: '/register',
    component: () => import('@/views/register/register.vue'),
    meta: {
      title: "注册",
    },
  },
  {
    path: '/forgetPassword',
    component: () => import('@/views/forgetPassword.vue'),
    meta: {
      title: '忘记密码',
    },
  },
]


export default routes