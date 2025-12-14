# MediTrack - Clinic & Appointment Management System

## Overview
MediTrack is a comprehensive Java-based clinic and appointment management system that demonstrates advanced Object-Oriented Programming concepts, design patterns, and Java features.

## Project Structure

### Package Organization
```
com.airtribe.meditrack/
├── constants/          # Application constants and enums
├── entities/           # Core business entities
├── exception/          # Custom exception classes
├── interfaces/         # Interface definitions
├── service/           # Business logic services
├── test/              # Test classes
└── util/              # Utility classes
```

## Core Features

### 1. **Entities (entities/)**
- **Person** - Base class for all persons (extends MedicalEntity)
- **Patient** - Patient management with cloning support
- **Doctor** - Doctor management with specializations
- **MedicalEntity** - Abstract base class for all medical entities

### 2. **Constants & Enums (constants/)**
- **Specialization** - Doctor specializations (CARDIOLOGY, NEUROLOGY, etc.)
- **AppointmentStatus** - Appointment states (CONFIRMED, CANCELLED, PENDING, etc.)

### 3. **Exception Handling (exception/)**
- **InvalidDataException** - Custom exception for validation errors

### 4. **Interfaces (interfaces/)**
- **Billable** - Contract for billing functionality

### 5. **Utilities (util/)**
- **Validator** - Centralized validation logic
- **IdGenerator** - Unique ID generation

## Advanced OOP Features Implemented

### **Encapsulation**
- Private fields with public getters/setters
- Centralized validation through Validator class

### **Inheritance**
- Person → Doctor, Patient hierarchy
- MedicalEntity abstract base class
- Constructor chaining with `super()`

### **Polymorphism**
- **Method Overloading**: `searchPatient()` by ID/name/age
- **Method Overriding**: `generateBill()` in different classes
- **Dynamic Dispatch**: Runtime method resolution

### **Abstraction**
- **Abstract Class**: MedicalEntity with common behavior
- **Interfaces**: Billable, Payable, Searchable with contracts

### **Advanced Features**
- **Enums**: Specialization and AppointmentStatus instead of strings

## Key Design Patterns

### **Template Method Pattern**
- MedicalEntity defines common processing workflow
- Subclasses implement specific validation and entity types

### **Singleton Pattern** (Bonus)
- IdGenerator for unique ID generation

