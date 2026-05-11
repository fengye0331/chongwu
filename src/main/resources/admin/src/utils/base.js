export const apiBaseUrl = 'http://localhost:8080'
export const isPreviewEnv = apiBaseUrl != 'http://localhost:8080'
const base = {
  get() {
    return {
      url: apiBaseUrl + '/chongwufxn170ga/',
      name: 'chongwufxn170ga',
      frontUrl: 'http://localhost:8080/chongwufxn170ga/front/dist/index.html',
    }
  },
}
export default base