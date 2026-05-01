package code.figueroa.repository;

import java.util.List;

public interface AbstractRepository<T> {

 List<T> findAll();
 
  T findId(Integer id);
  
  void save(T t);
  
  void update(T t);
  
  T softDeleteById(Integer id);
  
}
