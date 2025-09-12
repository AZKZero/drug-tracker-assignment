# Sample app for medication listing

## Project Overview
This is a java android project covering a specific assignment where the user can login/signup, search for a medicine using the NIH rxnorm API, then add it to their own medication list.
User can also delete items from their own medication list.

## Requirements Covered

- Authentication
  - Firebase Auth
  - Email/Password
  - Sign up and Login
  - Logout
- Search
  - getDrugs endpoint, filter top 10
  - Recyclerview, best overall, also swipe gesture easy support
- Add drug
  - Add drug from searched list to users medication table
  - Adding only up to 7 drugs
  - Drug Creation
  - Drug creation only up to 3 drugs
- User medications list
  - show saved and created drugs with rxcui and name
  - swipe to delete
  - click for calendar event
- Bonus
  - adding reminder
  - loading UI

## Technologies Used

- Firebase Auth
- Room SQL
- RecyclerView
- Arch: MVVM

## Improvement scopes

Better utils, huge dev time reduction and tooling boost if done in kotlin