/**
 * @description 菜单
 * 每次初始化,更新菜单到localStorage,其它功能默认从localStorage读取
 */

import { getListAPI } from '@/api/list'

/**
 * @description 把菜单保存到localStorage
 * @returns 
 */
export async function initMenus() {

  let res = await getListAPI('menu')
  localStorage.setItem('menus', res.data.list[0].menujson)
}


