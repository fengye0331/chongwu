export const apiBaseUrl = 'http://localhost:8080'
export const isPreviewEnv = apiBaseUrl != 'http://localhost:8080'
const base = {
  get() {
    return {
      url: apiBaseUrl + '/chongwufxn170ga/',
      name: 'chongwufxn170ga',
    }
  },
}
export default base