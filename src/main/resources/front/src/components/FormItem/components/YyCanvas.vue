<script setup>
/**
 * @description 画布/画图/签名
 */
defineOptions({
  inheritAttrs: false,
})
import { ref, onMounted, watch } from 'vue'
import { useElementSize } from '@vueuse/core'

import { uploadFileAPI } from '@/api/common'
import { getFirstFilePath } from '@/utils/getFilePath'

const { column, ruleForm, disabled, tableName } = defineProps({
  column: {
    type: Object,
    required: true,
  },
  ruleForm: {
    type: Object,
    required: true,
  },
  disabled: {
    type: Boolean,
    default: false,
  },
  tableName: {
    type: String,
  },
})

const isDrawing = ref(false)
const canvasRef = ref(null)

const { columnName } = column

const { width, height } = useElementSize(canvasRef)
watch([width, height], () => {
  resizeCanvas()
})

function resizeCanvas() {
  if (!canvasRef.value) return
  const canvas = canvasRef.value
  canvas.width = canvas.offsetWidth
  canvas.height = canvas.offsetHeight
  fillCanvasWhite() // 保持白色背景，避免透明
}

function fillCanvasWhite() {
  if (!canvasRef.value) return
  let context = canvasRef.value.getContext('2d')
  context.save()
  context.globalCompositeOperation = 'source-over'
  context.fillStyle = '#fff'
  context.fillRect(0, 0, canvasRef.value.width, canvasRef.value.height)
  context.restore()
  context.beginPath() // 填充后重置路径，防止残留
}

function getCanvasCoordinates(event) {
  const canvas = canvasRef.value
  const rect = canvas.getBoundingClientRect()
  const scaleX = canvas.width / rect.width
  const scaleY = canvas.height / rect.height
  return {
    x: (event.clientX - rect.left) * scaleX,
    y: (event.clientY - rect.top) * scaleY,
  }
}

function startDrawing(event) {
  isDrawing.value = true
  draw(event)
}

function draw(event) {
  if (!isDrawing.value) return
  let context = canvasRef.value.getContext('2d')
  const { x, y } = getCanvasCoordinates(event)
  context.lineWidth = 5 // 线宽
  context.lineCap = 'round' // 线端点样式
  context.strokeStyle = '#000' // 线条颜色
  context.lineTo(x, y) // 绘制到当前鼠标位置
  context.stroke() // 绘制线条
  context.beginPath() // 开始新路径，移动到当前鼠标位置以供下一次绘制使用
  context.moveTo(x, y)
}

function stopDrawing() {
  isDrawing.value = false
  let context = canvasRef.value.getContext('2d')
  context.beginPath() // 停止绘制时重置路径，以防下次绘制出现问题
}

function uploadImage() {
  const canvas = canvasRef.value
  // 将canvas转换为Blob二进制文件流
  canvas.toBlob(
    blob => {
      if (blob) {
        uploadToServer(blob)
      } else {
        console.error('Failed to convert canvas to blob')
      }
    },
    'image/png' // 指定图片格式为PNG
  )
}

async function uploadToServer(blob) {
  const formData = new FormData()
  // 将Blob对象作为文件添加到FormData中，这样会以二进制文件流形式上传
  formData.append('file', blob, 'drawing.png') // 第三个参数是文件名

  // 使用axios上传图像到服务器
  let res = await uploadFileAPI(formData)
  ruleForm[columnName] = 'upload/' + res.file
}
</script>
<template>
  <div class="yy-canvas">
    <template v-if="ruleForm[columnName]">
      <div class="yy-canvas-image">
        <img :src="getFirstFilePath(ruleForm[columnName])" draggable="false" />
      </div>
    </template>
    <template v-else>
      <canvas
        ref="canvasRef"
        @mousedown="startDrawing"
        @mouseup="stopDrawing"
        @mousemove="draw"
        @mouseout="stopDrawing"
      ></canvas>
      <el-button type="primary" size="small" plain @click="uploadImage">保存</el-button>
      <el-button type="info" size="small" plain @click="resizeCanvas">清空</el-button>
    </template>
  </div>
</template>
<style>
.yy-canvas {
  canvas {
    border: 1px solid #ccc;
    width: 100%;
    height: 200px;
  }
  .yy-canvas-image {
    width: 100%;
    height: 200px;
    overflow: hidden;
    .img {
      width: 100%;
      height: 100%;
      object-fit: contain;
    }
  }
}
</style>
