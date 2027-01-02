import request from './request'


export async function getPosts(){
    const response = await request.get('/posts')
    return response.data.data
}

export async function getPostById(id){
    const response =await request.get('/posts/'+id)
    return response.data.data
}