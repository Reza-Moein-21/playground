// this is called function component in React.
// ther are another types of components exist in React.
// a function component cat revice paramet which in React it called ( props ).
// Combination of javascript and html code is possible by using ( JSX javascript xml ) feature.

const pageTitle = "Wellcome to my web site"
function getTitle(){
	return pageTitle.toUpperCase();
}
function App() {
  	// everything before return keyword are reset when a component render. 
	// it means the function component appear in browser as reqular html/js/css.
	// on ther otherhand, as rule of thumb, if a variable is independent from a component, i can defined outside of component. 
  let username = "rmoein"
	const items = [
		{ id: 1 , surname: "MO" , family: "JK Simon"},
		{ id: 1 , surname: "MO" , family: "JK Simon"},
		{ id: 1 , surname: "MO" , family: "JK Simon"}
	];
  return (
    <div className="App">
        <h1>{getTitle()}</h1>
	<h3> Hello {username} </h3>
        <lable htmlFor="search">Search</lable>
	<input id="search" type="inupt" /> 

	{ items.map(i => <h2>{i.id} -> {i.surname}:{i.family} </h2>) } 
    </div>
  );
}

export default App;
