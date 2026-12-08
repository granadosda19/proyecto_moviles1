package com.example.crikrida.data.repository

import com.example.crikrida.data.local.dao.CustomerDao
import com.example.crikrida.data.local.entity.CustomerEntity

class CustomerRepository (private val customerDao: CustomerDao) {

    suspend fun getAll(): List<CustomerEntity> {
        return customerDao.getAll()
    }

    suspend fun insertCustomer(customer: CustomerEntity) {
        customerDao.insert(customer)
    }

    suspend fun updateCustomer(customer: CustomerEntity) {
        customerDao.update(customer)
    }

    suspend fun deleteCustomer(customer: CustomerEntity) {
        customerDao.delete(customer)
    }
}
