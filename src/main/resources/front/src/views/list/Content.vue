<script setup>
/**
 * @description 列表
 *
 * data.title 标题
 * data.subtitle 副标题
 * data.tableName 表名
 * data.list 单个列表的数据
 * data.hasMusic 音乐
 * data.musicEvent 音乐点击事件
 *
 * item.img 图片
 * item.titles 标题列表,可能多个标题
 * item.price 价格,可能没有 undefined判断
 * item.user 发布人,可能没有 undefined判断
 * item.addtime 发布时间
 * item.thumbsupnum 点赞,可能没有 undefined判断
 * item.storeupnum 收藏,可能没有 undefined判断
 * item.clicknum 查看量,可能没有 undefined判断
 * item.browseduration 浏览时长,可能没有 undefined判断
 *
 * hideHeader 隐藏头部
 * detailEvent 点击详情事件
 * moreEvent 更多事件
 */
import { inject } from 'vue'
import dayjs from 'dayjs'

let { data, hideHeader } = defineProps(['data', 'hideHeader'])
let { detailEvent, moreEvent } = inject('start')
</script>

<template>
  <div class="listfront-default">
    <div
      class="item"
      v-for="item in data.list"
      :key="item.id"
      @click="detailEvent(data.tableName, item.id)"
    >
      <div class="item-inner">
        <div class="img-box" v-if="item.img || data.hasMusic">
          <img
            v-if="data.hasMusic"
            class="music"
            src="http://codegen.caihongy.cn/20251230/096adf8336ff4c9397450b81c24cc10f.png"
            @click.stop="data.musicEvent(item)"
          />
          <img class="cover" v-if="item.img" :src="item.img" draggable="false" />
        </div>
        <div class="info-box">
          <div class="goodtitle" v-for="title in item.titles">{{ title }}</div>
          <div class="price" v-if="item.price !== undefined">￥ {{ item.price }}</div>
          <div class="user" v-if="item.user !== undefined">
            <span>发布人:</span>
            <span>{{ item.user }}</span>
          </div>
          <div class="time">
            <span>发布时间:</span>
            <span>{{ dayjs(item.addtime).format('YYYY-MM-DD') }}</span>
          </div>
          <div class="other" v-if="item.thumbsupnum !== undefined">
            <span>点赞:</span>
            <span>{{ item.thumbsupnum }}</span>
          </div>
          <div class="other" v-if="item.storeupnum !== undefined">
            <span>收藏:</span>
            <span>{{ item.storeupnum }}</span>
          </div>
          <div class="other" v-if="item.clicknum !== undefined">
            <span>查看:</span>
            <span>{{ item.clicknum }}</span>
          </div>
          <div class="other" v-if="item.browseduration !== undefined">
            <span>时长:</span>
            <span>{{ item.browseduration }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style>
.listfront-default {
  width: 100%;
  height: auto;
  padding: 20px 0;
  margin: 0;
  display: flex;
  flex-wrap: wrap;
  justify-content: flex-start;
  align-items: flex-start;
  gap: 20px;
  font-size: 14px;
  color: #999;
}

.listfront-default .item {
  flex: 0 0 auto;
  width: calc(33.33% - 20px);
  height: auto;
  padding: 0px;
  border: 0px solid #eee;
  position: relative;
  cursor: pointer;
  background: #fff;
  transition: boxShadow 0.3s linear, transform 0.3s linear;
  border-radius: 0px;
}

.listfront-default .item .item-inner {
  display: block;
  gap: 0px;
}

.listfront-default .item .item-inner .img-box {
  width: 100%;
  max-height: 320px;
  overflow: hidden;
  position: relative;
  border-radius: 0px 0px 0 0;
  .music {
    position: absolute;
    left: 50%;
    top: 50%;
    transform: translate(-50%, -50%);
    width: 60px;
    height: 60px;
    z-index: 9;
  }
}
.listfront-default .item .item-inner .img-box .cover {
  width: 100%;
  height: 100%;
  object-fit: cover;
  border-radius: 0px 0px 0 0;
}

.listfront-default .item .img-box .cover {
  width: 100%;
  height: 320px;
  object-fit: cover;
  transition: transform 0.3s linear;
}
.listfront-default .item:hover .img-box .cover {
  transform: scale(1.05);
}

.listfront-default .item .item-inner .info-box {
  width: 100%;
  height: auto;
  text-decoration: none;
  cursor: pointer;
  line-height: 24px;
}

.listfront-default .item .item-inner .info-box .goodtitle {
  width: 100%;
  font-size: 16px;
  color: #333;
  font-weight: 600;
  margin-bottom: 0px;
}
.listfront-default .item .item-inner .info-box .price {
  width: 100%;
  color: #e72c59;
  font-size: 16px;
  font-weight: 600;
  margin: 0 0 0px;
}
.listfront-default .item .item-inner .info-box .user {
  margin: 0 0 0px;
}
.listfront-default .item .item-inner .info-box .time {
  margin: 0 0 0px;
}
.listfront-default .item .item-inner .info-box .other {
  margin: 0 6px 0px 0;
  display: inline-block;
}
</style>
