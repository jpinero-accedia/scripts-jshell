/open array_container.jsh
/open array_container_iterator.jsh

ArrayContainer<Integer> l = new ArrayContainer<>();

l.add(9);
l.add(99);
l.add(999);

Iterator<Integer> it = new ArrayContainerIterator<>(l);

while ( it.hasNext() ) {
    Integer el = it.next();
    System.out.println(el);
}


