package org.example.dao;

import org.example.entity.Person;

import java.util.List;

public interface PersonDao {
    public List<Person> findAll();
    public void addPerson(Person person);

    void updatePersonById(int pid, String pfname);

    public void deletePersonById(int id);
    public void findPersonById(int id);
    public void sortByFname();
    public boolean existsById(int id);
}
