# Words of Kindness – 1v1 Message Game

**Words of Kindness** is a simple 1-vs-1 game where one user writes a message
and the other responds.  
The entire game flow is controlled by the server through differentiated phases.

## Game Overview

The game consists of three phases:

1. **WRITING** – Writing a message to the other user
2. **RESPONDING** – After receiving the other user's message,  
   the second user sends a response
3. **END** – The game session ends

## How It Works

The server allows the creation of multiple rooms, enabling multiple
conversations to happen at the same time and advancing phases when necessary.

Each room is tracked using a unique **room ID**.
The room ID is stored in a `HashMap`, which acts as a temporary in-memory
database. This allows the server to record all created rooms and retrieve
the correct room using the provided room ID.

The server is designed to safely move to the next phase only when valid
conditions are met.

## API Endpoints

| Method | Endpoint | Description |
|------|---------|------------|
| POST | `/room` | Create a new game room |
| GET | `/room/{id}/phase` | Retrieve the current game phase |
| POST | `/room/{id}/next-phase` | Advance to the next game phase |
| POST | `/room/{id}/write` | Write or respond to a message |

## Purpose

The purpose of this server is to implement the backend logic for  
**Words of Kindness**, focusing on:

- Server-controlled game flow
- Enum-based phase handling

## Future Improvements

- Frontend client
- Persistent database storage  
  (the current server uses in-memory storage only)