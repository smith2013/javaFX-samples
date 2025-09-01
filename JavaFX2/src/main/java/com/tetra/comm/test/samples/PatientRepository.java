package com.tetra.test.samples;

import java.util.List;

public interface PatientRepository {
    List<Patient> findAll();
}