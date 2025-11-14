import { useState } from 'react';

function Square({value, onSquareClick}) {
	function handleClick() {
	}
	return <button className='square' onClick={onSquareClick}>{value}</button>;
O
}
export default function Board() {
	const [xIsNext,setXIsNext] = useState(true);
	const [squars,setSquars] = useState(Array(9).fill(null))

	function handleClick(i){
	 if(squars[i] || calculateWinner(squars)){
	  return;
	 }

	 const nextSquars = squars.slice();
		
	 if(xIsNext){
	  nextSquars[i] = 'X';
	 } else {
	  nextSquars[i] = 'O';
	 }

	  setSquars(nextSquars);
	  setXIsNext(!xIsNext);
	}

	  const winner = calculateWinner(squars);
	  let status;
	  if (winner) {
	    status = 'Winner: ' + winner;
	  } else {
	    status = 'Next player: ' + (xIsNext ? 'X' : 'O');
	  }
	return (
		<>
			<div className="status">{status}</div>
			<div className="board-row">
				<Square value={squars[0]} onSquareClick={() => handleClick(0)} />
				<Square value={squars[1]}onSquareClick={() => handleClick(1)}/>
				<Square value={squars[2]}onSquareClick={() => handleClick(2)}/>
			</div>
			<div className="board-row">
				<Square value={squars[3]}onSquareClick={() => handleClick(3)}/>
				<Square value={squars[4]}onSquareClick={() => handleClick(4)}/>
				<Square value={squars[5]}onSquareClick={() => handleClick(5)}/>
			</div>
			<div className="board-row">
				<Square value={squars[6]}onSquareClick={() => handleClick(6)}/>
				<Square value={squars[7]}onSquareClick={() => handleClick(7)}/>
				<Square value={squars[8]}onSquareClick={() => handleClick(8)}/>
			</div>
		</>
	)
}


function calculateWinner(squares) {
  const lines = [
    [0, 1, 2],
    [3, 4, 5],
    [6, 7, 8],
    [0, 3, 6],
    [1, 4, 7],
    [2, 5, 8],
    [0, 4, 8],
    [2, 4, 6]
  ];
  for (let i = 0; i < lines.length; i++) {
    const [a, b, c] = lines[i];
    if (squares[a] && squares[a] === squares[b] && squares[a] === squares[c]) {
      return squares[a];
    }
  }
  return null;
}
