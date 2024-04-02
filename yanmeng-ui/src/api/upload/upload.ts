import request from "@/utils/request";

export const uploadAvatar = (image : File) => {
	const reader = new FileReader();
	reader.readAsDataURL(image);
	reader.onload = () => {
		const base64String = reader.result as String;
		console.log(base64String);
		return request({
			url: '/upload/avatar',
			method: 'POST',
			data: {
			    'avatar': base64String
			}
		})
	}
}