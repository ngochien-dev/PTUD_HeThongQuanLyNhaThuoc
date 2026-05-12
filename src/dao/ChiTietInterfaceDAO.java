package dao;

import java.util.List;

/**
 *
 * @author lexua
 * @param <E>
 * @param <Key>
 */
public interface ChiTietInterfaceDAO<E, Key> {

    public void create(List<E> e);

    public void update(Key k, List<E> e);

    public void deleteById(Key k);

    public List<E> selectAllById(Key k);
}
