import request from './request'
import axios from 'axios'
export async function getPosts(){
    const response = await request.get('/posts')
    return response.data.data
}