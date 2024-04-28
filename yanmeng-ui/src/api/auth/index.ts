
export const checkStatus= () => {
	// console.log("my页面加载-->")
	const user = uni.getStorageSync('authInfo')
	// console.log(user.value)
	if(Object.keys(user).length == 0){
	  uni.navigateTo({url: '/pages/my/login'})
	}
}