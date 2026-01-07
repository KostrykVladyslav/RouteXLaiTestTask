package com.example.routexlaitesttask.domain.usecase

interface UseCase<out Result> where Result : Any {
    open class Params
}