package com.group.libraryapp.service.book;

import com.group.libraryapp.domain.book.Book;
import com.group.libraryapp.domain.book.BookRepository;
import com.group.libraryapp.domain.user.User;
import com.group.libraryapp.domain.user.loanhistory.UserLoanHistory;
import com.group.libraryapp.domain.user.loanhistory.UserLoanHistoryRepository;
import com.group.libraryapp.dto.book.BookCreateRequest;
import com.group.libraryapp.dto.book.BookLoanRequest;
import com.group.libraryapp.dto.book.BookReturnRequest;
import com.group.libraryapp.repository.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.PublicKey;

@Service
public class BookService {

    private final BookRepository bookRepository ;
    private  final UserLoanHistoryRepository userLoanHistoryRepository;
    private  final UserRepository userRepository;

    public BookService(BookRepository bookRepository, UserLoanHistoryRepository userLoanHistoryRepository ,UserRepository userRepository) {
        this.userLoanHistoryRepository = userLoanHistoryRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;

    }
    @Transactional
    public  void saveBook(BookCreateRequest request) {
        bookRepository.save(new Book(request.getName()));
    }
     @Transactional
    public void loanBook(BookLoanRequest request) {

                //2. 대출기록 정보를확안해서 대출중인지 확인합니다
                //3. 만약에 확인했는데 대출중이라면 예외를 발생시킵니다
//1.책 정보를 가져온다
        Book book =  bookRepository.findByName(request.getBookName())
                    .orElseThrow(IllegalArgumentException::new);

         //2. 대출기록 정보를확안해서 대출중인지 확인합니다
            if(userLoanHistoryRepository.existsByBookNameAndIsReturn(book.getName(), false)){
                throw new IllegalArgumentException();
            }

            //유저 정보를 가져온다
            User user = userRepository.findByName(request.getUserName())
                    .orElseThrow(IllegalArgumentException::new);
            user.loanBook(book.getName());

            // 5. 유저 정보와 책 정보를 기반으로 UserLoanHistory를 저장
          userLoanHistoryRepository.save(  new UserLoanHistory(user,
                  book.getName()));
        }

    @Transactional
    public  void  returnBook(BookReturnRequest reqeust){

        User user = userRepository.findByName(reqeust.getUserName())
                .orElseThrow(IllegalArgumentException::new);

            user.returnBook(reqeust.getBookName());
//        UserLoanHistory userLoanHistory = userLoanHistoryRepository.findByUserIdAndBookName(user.getId(), reqeust.getBookName())
//                .orElseThrow(IllegalArgumentException::new);
//        userLoanHistory.doReturn();
//        userLoanHistoryRepository.save(userLoanHistory);
    }
        }


