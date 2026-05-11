<script setup>
/**
 * @description 总数统计
 * @param { Array } roleCountList 列表数据
 * @param { object } item 数据
 * @param { string } item.comments 表名
 * @param { number } item.count 数量
 */
import { inject } from 'vue'
const { roleCountList } = inject('home')
</script>
<template>
  <div class="statis-wrapper" v-if="roleCountList.length">
    <div v-for="(item, index) in roleCountList" :key="item.comments" class="statis-box-common">
      <!-- 图标 -->
      <div class="icon-box" :class="'icon-box' + (index + 1)"></div>

      <!-- 文字 -->
      <div class="info-box">
        <div class="label">
          {{ item.comments }}
          <span>总数</span>
        </div>
        <div class="count">{{ item.count }}</div>
      </div>
    </div>
  </div>
</template>
<style>
.statis-box-common {
  flex: none;
  display: flex;
  flex-wrap: wrap;
  box-shadow: none;
  padding: 20px;
  border-radius: 4px;
  background: #fff;
  width: calc(20% - 16px);

  .icon-box {
    flex: 0 0 auto;
    order: 2;
    display: flex;
    align-items: center;
    justify-content: center;
    background: none;
    width: 66px;
    height: 66px;
    background: url(http://codegen.caihongy.cn/20250909/479f76ed133f4229b74525607d190cd9.png)
      no-repeat;
  }
  .icon-box2 {
    background: url(http://codegen.caihongy.cn/20250909/3bca9867efd341e0a74e7ab04250fb3d.png)
      no-repeat;
  }
  .icon-box3 {
    background: url(http://codegen.caihongy.cn/20250909/fd11f6d3f7954fd8a40bdc51f925f3d3.png)
      no-repeat;
  }
  .icon-box4 {
    background: url(http://codegen.caihongy.cn/20250909/50e5ae28c2b34541ba7faf8fe2b37ff1.png)
      no-repeat;
  }

  .icon {
    color: var(--btn-bg-color-);
    font-size: 46px;
  }

  .info-box {
    flex: 1 1 auto;
    width: auto;
    display: flex;
    align-items: flex-start;
    flex-direction: column;
    justify-content: center;
    order: 1;
    gap: 10px;

    .count {
      margin: 0;
      font-size: 20px;
      color: #0b1b59;
      font-weight: bold;
      height: auto;

      span {
        font-size: 14px;
        font-weight: 500;
      }
    }

    .label {
      font-size: 14px;
      color: #000000;
      height: auto;
    }
  }
}
</style>

