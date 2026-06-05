import React from 'react';
import { Redirect, Route, Switch } from 'react-router-dom';
// @ts-ignore: allow CSS side-effect import without module declaration
import './App.css';
import { BookCheckoutPage } from './layouts/BookCheckoutPage/BookCheckoutPage';
import { HomePage } from './layouts/HomePage/HomePage';
import { Footer } from './layouts/NavbarAndFooter/Footer';
import { Navbar } from './layouts/NavbarAndFooter/Navbar';
import { SearchBooksPage } from './layouts/SearchBooksPage/SearchBooksPage';
//import { oktaConfig } from './lib/oktaConfig';
//import { OktaAuth, toRelativeUrl } from '@okta/okta-auth-js';
//import { Security, LoginCallback, SecureRoute } from '@okta/okta-react';
//import LoginWidget from './Auth/LoginWidget';
import { ReviewListPage } from './layouts/BookCheckoutPage/ReviewListPage/ReviewListPage';
import { ShelfPage } from './ShelfPage/ShelfPage';
import { Messagespage } from './layouts/MessagesPage/MessagesPage';
import { ManageLibraryPage } from './layouts/ManageLibraryPage/ManageLibraryPage';
import { PaymentPage } from './layouts/PaymentPage/PaymentPage';


//const oktaAuth = new OktaAuth(oktaConfig);

const App = () => {

//  const customAuthHandler = () => {
//    history.push('/login');
//  }

//  const history = useHistory();

//  const restoreOriginalUri = async (_oktaAuth: any, originalUri: any) => {
//    history.replace(toRelativeUrl(originalUri || '/', window.location.origin));
//  };


  return (
    <div className='d-flex flex-column min-vh-100'>
      <Navbar />
      <div className='flex-grow-1'>
        <Switch>
          <Route path='/' exact>
            <Redirect to='/home' />
          </Route>

          <Route path='/home'>
            <HomePage />
          </Route>

          <Route path='/search'>
            <SearchBooksPage />
          </Route>

          <Route path='reviewlist/:bookId'>
            <ReviewListPage/>
          </Route>
          
          <Route path='/checkout/:bookId'>
            <BookCheckoutPage/>
          </Route>
          
          <Route path='/shelf'>
   <ShelfPage/>
</Route>

          <Route path='/messages'>
   <Messagespage/>
</Route>

          <Route path='/admin'>
   <ManageLibraryPage/>
</Route>

    <Route path='/fees'>
   <PaymentPage/>
</Route>

          
        </Switch>
      </div>
      <Footer />
    </div>
  );
}
export default App;