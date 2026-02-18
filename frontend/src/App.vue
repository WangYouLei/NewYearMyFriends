<template>
  <div class="app-container">
    <header class="header-decoration">
      <svg class="cloud cloud-1" viewBox="0 0 200 100">
        <path d="M30,60 Q50,30 80,50 T130,45 T170,60 Q180,80 150,85 T100,80 T50,85 Q20,80 30,60" 
              fill="none" stroke="rgba(212, 175, 55, 0.3)" stroke-width="2"/>
      </svg>
      <svg class="cloud cloud-2" viewBox="0 0 200 100">
        <path d="M40,55 Q60,25 90,45 T140,40 T180,55 Q190,75 160,80 T110,75 T60,80 Q30,75 40,55" 
              fill="none" stroke="rgba(192, 0, 0, 0.2)" stroke-width="2"/>
      </svg>
      <div class="lantern lantern-left"></div>
      <div class="lantern lantern-right"></div>
    </header>

    <div class="couplet-container">
      <div class="couplet couplet-left">
        <div class="couplet-text">龙腾盛世千家喜</div>
      </div>
      <div class="couplet couplet-right">
        <div class="couplet-text">马跃新春万事兴</div>
      </div>
    </div>

    <main class="main-content">
      <h1 class="title">马年祝福生成器</h1>

      <div class="input-section">
        <input
          v-model="name"
          type="text"
          placeholder="请输入姓名"
          class="name-input"
          @keyup.enter="generateBlessing"
        />
        <button
          @click="generateBlessing"
          class="generate-btn"
          :disabled="loading"
        >
          {{ loading ? '生成中...' : '生成祝福' }}
        </button>
      </div>

      <div v-if="blessing" class="blessing-display">
        <div class="blessing-card">
          <div class="blessing-text">{{ blessing.blessingText }}</div>
        </div>
        
        <div v-if="blessing.userExists" class="redpacket-section">
          <button
            v-if="!showRedPacket"
            @click="openRedPacket"
            class="redpacket-btn"
          >
            获取随机红包
          </button>
          
          <div v-if="showRedPacket" class="redpacket-container" @click="revealRedPacket">
            <div class="redpacket-envelope" :class="{ opened: redPacketOpened }">
              <div class="redpacket-front" v-if="!redPacketOpened">
                <div class="redpacket-pattern"></div>
                <div class="redpacket-title">随机红包</div>
                <div class="open-btn">
                  <span>开</span>
                </div>
              </div>
              <div class="redpacket-content" v-if="redPacketOpened">
                <div class="amount-display">
                  <span class="currency">¥</span>
                  <span class="amount">{{ redPacketAmount }}</span>
                </div>
                <div class="congrats-text">恭喜发财 大吉大利</div>
              </div>
            </div>
          </div>

          <div v-if="redPacketOpened && !showClaimSection" class="claim-btn-section">
            <button @click="showClaimSection = true" class="claim-btn">
              领取
            </button>
          </div>

          <div v-if="showClaimSection" class="claim-section">
            <img :src="wechatImage" alt="添加微信" class="wechat-image" />
            <p class="wechat-note">添加微信领取红包，如果已添加请等待一会，红包正在来的路上~</p>
          </div>
        </div>
      </div>

      <div v-if="error" class="error-message">
        {{ error }}
      </div>
    </main>

    <footer class="footer-decoration">
      <div class="fu-character">福</div>
      <svg class="ribbon" viewBox="0 0 300 50">
        <path d="M0,25 Q75,10 150,25 T300,25" 
              fill="none" stroke="rgba(212, 175, 55, 0.4)" stroke-width="3"/>
        <path d="M0,30 Q75,15 150,30 T300,30" 
              fill="none" stroke="rgba(192, 0, 0, 0.3)" stroke-width="2"/>
      </svg>
    </footer>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { blessingApi } from './api/blessing'
import wechatImage from './20260216200513_24_63.png'

const name = ref('')
const blessing = ref(null)
const loading = ref(false)
const error = ref('')
const showRedPacket = ref(false)
const redPacketOpened = ref(false)
const redPacketAmount = ref('0.00')
const showClaimSection = ref(false)

const generateBlessing = async () => {
  if (!name.value.trim()) {
    error.value = '请输入姓名'
    return
  }

  loading.value = true
  error.value = ''
  blessing.value = null
  showRedPacket.value = false
  redPacketOpened.value = false
  showClaimSection.value = false

  try {
    const response = await blessingApi.generate(name.value.trim())
    blessing.value = response.data.data
  } catch (err) {
    error.value = `生成祝福失败：${err.response?.data?.message || err.message || '请稍后重试'}`
  } finally {
    loading.value = false
  }
}

const openRedPacket = () => {
  showRedPacket.value = true
}

const revealRedPacket = async () => {
  if (redPacketOpened.value) return
  
  try {
    const response = await blessingApi.getRedPacket(name.value.trim())
    const data = response.data.data
    if (data && data.redPacketAmount !== null && data.redPacketAmount !== undefined) {
      redPacketAmount.value = parseFloat(data.redPacketAmount).toFixed(2)
    }
    redPacketOpened.value = true
  } catch (err) {
    error.value = `获取红包失败：${err.response?.data?.message || err.message || '请稍后重试'}`
  }
}
</script>

<style scoped>
.app-container {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
  background: linear-gradient(135deg, #F9F7F2 0%, #E8E5E0 100%);
  position: relative;
  overflow: hidden;
}

.app-container::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(45deg,
    rgba(212, 175, 55, 0.03) 0%,
    rgba(212, 175, 55, 0.08) 50%,
    rgba(212, 175, 55, 0.03) 100%
  );
  pointer-events: none;
  z-index: 0;
}

.header-decoration {
  position: relative;
  height: 150px;
  z-index: 1;
}

.cloud {
  position: absolute;
  opacity: 0.6;
  animation: float 6s ease-in-out infinite;
}

.cloud-1 {
  top: 20px;
  left: 10%;
  width: 150px;
  height: 75px;
}

.cloud-2 {
  top: 40px;
  right: 10%;
  width: 120px;
  height: 60px;
  animation-delay: 2s;
}

@keyframes float {
  0%, 100% { transform: translateY(0); }
  50% { transform: translateY(-10px); }
}

.lantern {
  position: absolute;
  width: 40px;
  height: 50px;
  border-radius: 50% 50% 45% 45%;
  background: linear-gradient(135deg, #D4AF37 0%, #C00000 100%);
  box-shadow: 0 4px 15px rgba(192, 0, 0, 0.3);
  animation: swing 3s ease-in-out infinite;
}

.lantern::before {
  content: '';
  position: absolute;
  top: -8px;
  left: 50%;
  transform: translateX(-50%);
  width: 20px;
  height: 10px;
  background: #D4AF37;
  border-radius: 2px;
}

.lantern::after {
  content: '';
  position: absolute;
  bottom: -15px;
  left: 50%;
  transform: translateX(-50%);
  width: 3px;
  height: 15px;
  background: #D4AF37;
}

.lantern-left {
  top: 30px;
  left: 20%;
}

.lantern-right {
  top: 50px;
  right: 20%;
  animation-delay: 1.5s;
}

@keyframes swing {
  0%, 100% { transform: rotate(-3deg); }
  50% { transform: rotate(3deg); }
}

.couplet-container {
  position: relative;
  z-index: 1;
  display: flex;
  justify-content: space-between;
  padding: 0 20px;
  max-width: 900px;
  margin: 0 auto;
  width: 100%;
}

.couplet {
  width: 45px;
  background: linear-gradient(180deg, #C00000 0%, #8B0000 100%);
  border-radius: 5px;
  padding: 15px 10px;
  box-shadow: 0 4px 15px rgba(139, 0, 0, 0.3);
  position: relative;
}

.couplet::before {
  content: '';
  position: absolute;
  top: 5px;
  left: 5px;
  right: 5px;
  bottom: 5px;
  border: 1px solid rgba(212, 175, 55, 0.5);
  border-radius: 3px;
}

.couplet-text {
  writing-mode: vertical-rl;
  text-orientation: upright;
  color: #D4AF37;
  font-size: 1.1rem;
  font-weight: 600;
  letter-spacing: 5px;
  line-height: 1.5;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.3);
}

.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 30px 20px;
  z-index: 1;
  max-width: 800px;
  margin: 0 auto;
  width: 100%;
}

.title {
  font-size: 3rem;
  font-weight: 600;
  margin-bottom: 40px;
  background: linear-gradient(135deg, #D4AF37 0%, #C00000 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  text-align: center;
  letter-spacing: 4px;
}

.input-section {
  display: flex;
  gap: 15px;
  width: 100%;
  max-width: 500px;
  margin-bottom: 40px;
}

.name-input {
  flex: 1;
  padding: 15px 20px;
  font-size: 1.1rem;
  border: 2px solid #E8E5E0;
  border-radius: 12px;
  outline: none;
  transition: all 0.3s ease;
  background: rgba(255, 255, 255, 0.8);
  backdrop-filter: blur(10px);
}

.name-input:focus {
  border-color: #D4AF37;
  box-shadow: 0 0 0 3px rgba(212, 175, 55, 0.1);
}

.name-input::placeholder {
  color: #999;
}

.generate-btn {
  padding: 15px 30px;
  font-size: 1.1rem;
  font-weight: 600;
  color: white;
  background: linear-gradient(135deg, #D4AF37 0%, #C00000 100%);
  border: none;
  border-radius: 12px;
  cursor: pointer;
  transition: all 0.3s ease;
  letter-spacing: 2px;
  white-space: nowrap;
}

.generate-btn:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(212, 175, 55, 0.4);
}

.generate-btn:active:not(:disabled) {
  transform: translateY(0);
}

.generate-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.blessing-display {
  width: 100%;
  max-width: 600px;
}

.blessing-card {
  background: rgba(255, 255, 255, 0.9);
  backdrop-filter: blur(10px);
  border-radius: 20px;
  padding: 40px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.08);
  border: 1px solid rgba(212, 175, 55, 0.2);
  position: relative;
  overflow: hidden;
}

.blessing-card::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
  background: linear-gradient(90deg, #D4AF37 0%, #C00000 100%);
}

.blessing-text {
  font-size: 1.5rem;
  line-height: 1.8;
  color: #333;
  text-align: center;
  animation: fadeIn 0.8s ease-out;
  font-weight: 500;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.redpacket-section {
  margin-top: 30px;
  display: flex;
  flex-direction: column;
  align-items: center;
}

.redpacket-btn {
  padding: 15px 40px;
  font-size: 1.2rem;
  font-weight: 600;
  color: white;
  background: linear-gradient(135deg, #FF6B6B 0%, #C00000 100%);
  border: none;
  border-radius: 25px;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(192, 0, 0, 0.3);
  letter-spacing: 2px;
}

.redpacket-btn:hover {
  transform: translateY(-3px);
  box-shadow: 0 8px 25px rgba(192, 0, 0, 0.4);
}

.redpacket-container {
  perspective: 1000px;
  cursor: pointer;
}

.redpacket-envelope {
  width: 280px;
  height: 360px;
  position: relative;
  transform-style: preserve-3d;
  transition: transform 0.8s ease;
}

.redpacket-envelope.opened {
  transform: rotateY(180deg);
}

.redpacket-front, .redpacket-content {
  position: absolute;
  width: 100%;
  height: 100%;
  backface-visibility: hidden;
  border-radius: 15px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
}

.redpacket-front {
  background: linear-gradient(180deg, #FF4444 0%, #CC0000 50%, #990000 100%);
  box-shadow: 0 10px 40px rgba(153, 0, 0, 0.4);
  overflow: hidden;
}

.redpacket-pattern {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-image: 
    radial-gradient(circle at 20% 30%, rgba(255, 215, 0, 0.3) 0%, transparent 30%),
    radial-gradient(circle at 80% 70%, rgba(255, 215, 0, 0.3) 0%, transparent 30%),
    radial-gradient(circle at 50% 50%, rgba(255, 215, 0, 0.2) 0%, transparent 40%);
}

.redpacket-title {
  position: absolute;
  top: 60px;
  left: 50%;
  transform: translateX(-50%);
  font-size: 1.8rem;
  font-weight: bold;
  color: #FFD700;
  text-shadow: 2px 2px 4px rgba(0, 0, 0, 0.3);
  z-index: 1;
  letter-spacing: 4px;
}

.open-btn {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #FFD700 0%, #FFA500 100%);
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  box-shadow: 0 5px 20px rgba(255, 165, 0, 0.5);
  z-index: 1;
  animation: pulse-btn 1.5s ease-in-out infinite;
}

.open-btn span {
  font-size: 2rem;
  font-weight: bold;
  color: #CC0000;
}

@keyframes pulse-btn {
  0%, 100% { transform: scale(1); }
  50% { transform: scale(1.1); }
}

.redpacket-content {
  background: linear-gradient(180deg, #FFD700 0%, #FFA500 100%);
  transform: rotateY(180deg);
  box-shadow: 0 10px 40px rgba(255, 165, 0, 0.4);
}

.amount-display {
  display: flex;
  align-items: baseline;
  margin-bottom: 20px;
}

.currency {
  font-size: 2.5rem;
  font-weight: bold;
  color: #CC0000;
  margin-right: 5px;
}

.amount {
  font-size: 4rem;
  font-weight: bold;
  color: #CC0000;
}

.congrats-text {
  font-size: 1.2rem;
  color: #8B0000;
  font-weight: 500;
}

.claim-btn-section {
  margin-top: 20px;
}

.claim-btn {
  padding: 12px 50px;
  font-size: 1.1rem;
  font-weight: 600;
  color: white;
  background: linear-gradient(135deg, #D4AF37 0%, #B8860B 100%);
  border: none;
  border-radius: 25px;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(212, 175, 55, 0.3);
  letter-spacing: 2px;
}

.claim-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(212, 175, 55, 0.4);
}

.claim-section {
  margin-top: 25px;
  display: flex;
  flex-direction: column;
  align-items: center;
  animation: fadeIn 0.5s ease-out;
}

.wechat-image {
  max-width: 250px;
  width: 100%;
  border-radius: 12px;
  box-shadow: 0 4px 15px rgba(0, 0, 0, 0.1);
}

.wechat-note {
  margin-top: 12px;
  font-size: 0.85rem;
  color: #666;
  text-align: center;
  line-height: 1.5;
  max-width: 280px;
}

.error-message {
  color: #C00000;
  font-size: 1rem;
  text-align: center;
  padding: 15px;
  background: rgba(192, 0, 0, 0.1);
  border-radius: 10px;
  margin-top: 20px;
}

.footer-decoration {
  position: relative;
  height: 100px;
  z-index: 1;
}

.ribbon {
  position: absolute;
  bottom: 20px;
  left: 0;
  right: 0;
  width: 100%;
  height: 50px;
  opacity: 0.6;
}

.fu-character {
  position: absolute;
  bottom: 30px;
  left: 50%;
  transform: translateX(-50%);
  font-size: 4rem;
  font-weight: 600;
  background: linear-gradient(135deg, #D4AF37 0%, #C00000 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  opacity: 0.8;
  animation: pulse 2s ease-in-out infinite;
}

@keyframes pulse {
  0%, 100% { opacity: 0.8; }
  50% { opacity: 1; }
}

@media (max-width: 768px) {
  .title {
    font-size: 2rem;
    letter-spacing: 2px;
  }

  .input-section {
    flex-direction: column;
    max-width: 300px;
  }

  .name-input {
    width: 100%;
  }

  .generate-btn {
    width: 100%;
  }

  .blessing-text {
    font-size: 1.2rem;
  }

  .lantern {
    width: 30px;
    height: 38px;
  }

  .lantern-left {
    left: 10%;
  }

  .lantern-right {
    right: 10%;
  }

  .fu-character {
    font-size: 3rem;
  }

  .couplet {
    width: 35px;
    padding: 10px 8px;
  }

  .couplet-text {
    font-size: 0.9rem;
    letter-spacing: 3px;
  }

  .redpacket-envelope {
    width: 240px;
    height: 300px;
  }

  .open-btn {
    width: 60px;
    height: 60px;
  }

  .open-btn span {
    font-size: 1.5rem;
  }

  .amount {
    font-size: 3rem;
  }

  .wechat-image {
    max-width: 200px;
  }
}

@media (max-width: 480px) {
  .title {
    font-size: 1.5rem;
  }

  .blessing-card {
    padding: 25px;
  }

  .blessing-text {
    font-size: 1rem;
  }

  .couplet-container {
    padding: 0 10px;
  }

  .couplet {
    width: 30px;
    padding: 8px 6px;
  }

  .couplet-text {
    font-size: 0.8rem;
    letter-spacing: 2px;
  }
}
</style>
