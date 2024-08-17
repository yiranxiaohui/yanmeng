import { defineConfig } from "vite";
import uni from "@dcloudio/vite-plugin-uni";
import path from "path";
// import alias from "@rollup/plugin-alias";
// import path from "path";

// https://vitejs.dev/config/
export default defineConfig({
  plugins: [uni()],
  // plugins: [uni(),alias()],
  // resolve: {
  //   alias: {
  //     "/@": path.resolve(__dirname, "./src"),
  //   },
  // },
  // build:{
  //   rollupOptions:{
  //     external:['eventsource']
  //   }
  // }
  build: {
    rollupOptions: {
      external: ['mqtt'],
      output: {
        globals: {
          mqtt: 'mqtt'  // 这里明确指定 mqtt 模块的全局变量名
        }
      }
    }
  },
  // resolve: {
  //   alias: {
  //     'mqtt': path.resolve(__dirname, 'node_modules/mqtt/dist/mqtt.js')
  //   }
  // }
});
