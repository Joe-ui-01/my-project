import Vue from 'vue'
import Vuex from 'vuex'
import { loadTheme, saveTheme, applyThemeToDom } from '@/utils/theme'

Vue.use(Vuex)

const THEME_DEFAULT = loadTheme()

export default new Vuex.Store({
  state: {
    user: null,
    loading: false,
    primaryColor: THEME_DEFAULT.primaryColor,
    isDark: THEME_DEFAULT.isDark
  },
  getters: {
    isAuthed: state => !!state.user
  },
  mutations: {
    SET_USER(state, user) {
      state.user = user
    },
    SET_LOADING(state, loading) {
      state.loading = loading
    },
    SET_PRIMARY_COLOR(state, color) {
      state.primaryColor = color
    },
    SET_DARK_MODE(state, isDark) {
      state.isDark = isDark
    }
  },
  actions: {
    setUser({ commit }, user) {
      commit('SET_USER', user)
    },
    setLoading({ commit }, loading) {
      commit('SET_LOADING', loading)
    },
    setPrimaryColor({ commit, state }, color) {
      commit('SET_PRIMARY_COLOR', color)
      applyThemeToDom({ primaryColor: color, isDark: state.isDark })
      saveTheme({ primaryColor: color, isDark: state.isDark })
    },
    setDarkMode({ commit, state }, isDark) {
      commit('SET_DARK_MODE', isDark)
      applyThemeToDom({ primaryColor: state.primaryColor, isDark })
      saveTheme({ primaryColor: state.primaryColor, isDark })
    },
    async loginAction({ commit, state }, payload) {
      commit('SET_LOADING', true)
      try {
        // 模拟登录
        const user = { username: payload.username, nickname: '我' }
        commit('SET_USER', user)
        return true
      } finally {
        commit('SET_LOADING', false)
        // 应用主题到 DOM（首次登录时）
        applyThemeToDom({ primaryColor: state.primaryColor, isDark: state.isDark })
      }
    },
    logoutAction({ commit }) {
      commit('SET_USER', null)
    }
  },
  modules: {}
})
