![book a ride.png](../../../../Pictures/Screenshots/New%20folder/book%20a%20ride.png)
![total sales.png](../../../../Pictures/Screenshots/New%20folder/total%20sales.png)
![all tickets.png](../../../../Pictures/Screenshots/New%20folder/all%20tickets.png)
![discounted students.png](../../../../Pictures/Screenshots/New%20folder/discounted%20students.png)
![exit.png](../../../../Pictures/Screenshots/New%20folder/exit.png)
![find passenger.png](../../../../Pictures/Screenshots/New%20folder/find%20passenger.png)


# LICEO RIDE - Semi-Final Laboratory Exam Answers
Name:Dick Anselm B. Yaba
Section:BSIT 2-2


## Question 1
Why is the list in RideManager typed ArrayList<Ride> and not ArrayList<Jeepney>?

Your answer:The list is ArrayList<Ride> because it can store different types of rides, such as Jeepney, Tricycle, and Taxi, in one list. This allows RideManager to use polymorphism and work with all rides through the parent class Ride.


## Question 2
In showStudentDiscounts(), why must you check instanceof before the cast?

Your answer:We check instance of first to make sure the ride actually implements StudentDiscount before casting it. This prevents a ClassCastException, especially because a Taxi does not have a student discount.






