import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8082/api',
  timeout: 30000
})

export const blessingApi = {
  generate(name) {
    return api.post('/blessing/generate', { name })
  },

  getRedPacket(name) {
    return api.get(`/blessing/redpacket/${encodeURIComponent(name)}`)
  }
}
