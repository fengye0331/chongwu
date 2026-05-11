<script setup>
/**
 * @description 关于我们
 * title 标题
 * subtitle 副标题
 * picture1 图1
 * picture2 图2
 * picture3 图4
 * content 内容
 */
import { inject, onUnmounted, ref } from 'vue'
import { useIntersectionObserver } from '@vueuse/core'
let { data } = defineProps(['data'])
let { aboutUsData } = inject('start')

const boxRef = ref(null)
const animateClass = ref('')
// 元素可见时，增加动画
let { stop: aboutusStop } = useIntersectionObserver(
  boxRef,
  ([{ isIntersecting }]) => {
    if (isIntersecting) {
      // 这里修改 动画，https://animate.style/
      animateClass.value = 'animate__animated animate__fadeInUp'

    }
    //else {
      //animateClass.value = ''
    //}
  },
  // 0.01 目标元素与视口的交叉比例达到 ‌1%‌ 时触发回调函数
  { threshold: 0 }
)
onUnmounted(() => {
  aboutusStop()
})

</script>

<template>
  <div class="aboutus-default" ref="boxRef">
    <div class="biaoti">
      <div class="subtitle">{{ data.subtitle }}</div>
      <div class="title">{{ data.title }}</div>
      <i></i>
    </div>
    <div class="content">
      <div class="img-box">
        <img class="img1" :src="data.picture1" draggable="false" />
      </div>
      <div class="desc">
        <div class="ql-snow ql-editor" v-html="data.content"></div>
      </div>
    </div>
  </div>
</template>

<style>
.aboutus-default {
  width: 100%;
  padding-top: 30px;
  padding-bottom: 30px;
  background: #F9F9F9;
  border-top: 1px solid #ddd;
  border-bottom: 1px solid #ddd;
}

.aboutus-default .content {
    width: 100%;
    height: auto;
    padding: 20px 10%;
    margin: 0 auto;
    display: flex;
    flex-wrap: wrap;
    position:relative;
}

 .aboutus-default .content .img-box {
    width: 40%;
    padding: 0 50px 0 0;
    margin: 0;
    display: flex;
    justify-content: space-between;
    gap: 0px;
    height: 300px;
}
.aboutus-default .content .img-box .img1{
      flex: auto;
      width: 0;
      height: 100%;
      padding: 0;
      margin: 0% 0 0;
      object-fit: cover;
  }
.aboutus-default .content .img-box .img2{
      flex: auto;
      width: 0;
      height: 100%;
      padding: 0;
      margin: 0;
      object-fit: cover;
  }
.aboutus-default .content .img-box .img3{
      flex: auto;
      width: 0;
      height: 100%;
      padding: 0;
      margin: 0 0 0;
      object-fit: cover;
  }

.aboutus-default .content .desc {
    width: 60%;
    flex:auto;
    padding: 0px;
    margin: 0;
    border: 0px solid #150572;
    color: #333;
    font-size: inherit;
  }
 .aboutus-default .content .desc .ql-editor{
     line-height: 1.8;
     padding:0;
 }
</style>
