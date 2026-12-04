function fibonacci(){
	let current = 1
	let previous = 1
	let c = [1,1]
	for (let i =2; i<= 99; i++){
		let next = current+previous
		previous = current
		current = next
		c[i] = current
	}
	return c
}