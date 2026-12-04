def fibonacci():
    c = [1]
    first = 1
    second = 1
    for counter in range(1,101):
        next = first+second
        second = first
        first = next
        c.append(first)
	return c