import { defineConfig } from "vite";
import uni from "@dcloudio/vite-plugin-uni";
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
});
