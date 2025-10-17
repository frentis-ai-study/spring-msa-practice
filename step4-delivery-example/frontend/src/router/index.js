import { createRouter, createWebHashHistory } from 'vue-router';

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    {
      path: '/',
      component: () => import('../components/pages/Index.vue'),
    },
    {
      path: '/orders',
      component: () => import('../components/ui/OrderGrid.vue'),
    },
    {
      path: '/cookings',
      component: () => import('../components/ui/CookingGrid.vue'),
    },
    {
      path: '/deilveries',
      component: () => import('../components/ui/DeilveryGrid.vue'),
    },
  ],
})

export default router;
