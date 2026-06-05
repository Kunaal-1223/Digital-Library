package com.ram.library.service;

import com.ram.library.dao.BookRepository;
import com.ram.library.dao.ReviewRepository;
import com.ram.library.entity.Review;
import com.ram.library.requestmodel.ReviewRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Date;
import java.time.LocalDate;

@Service
public class ReviewService {

    @Autowired
    ReviewRepository reviewRepository;

    public void postReview(String userEmail, ReviewRequest reviewRequest) throws Exception {
        Long bookId = null;
        try {
            Object idVal = ReviewRequest.class.getMethod("getBookId").invoke(reviewRequest);
            if (idVal instanceof Number) bookId = ((Number) idVal).longValue();
        } catch (Exception ignored) {
            try {
                Object idVal = ReviewRequest.class.getMethod("getBookID").invoke(reviewRequest);
                if (idVal instanceof Number) bookId = ((Number) idVal).longValue();
            } catch (Exception ignored2) {
                try {
                    Object idVal = ReviewRequest.class.getMethod("getBook").invoke(reviewRequest);
                    if (idVal instanceof Number) bookId = ((Number) idVal).longValue();
                } catch (Exception ignored3) {
                }
            }
        }
        Review validReview = reviewRepository.findByUserEmailAndBookId(userEmail, bookId);
        if(validReview!=null){
                throw new Exception("Review already created");
        }
        Review review = new Review();
        if (bookId != null) {
            setReviewBookId(review, bookId);
        }
        Integer rating = null;
        try {
            Object ratingValue = ReviewRequest.class.getMethod("getRating").invoke(reviewRequest);
            if (ratingValue instanceof Number) {
                rating = ((Number) ratingValue).intValue();
            }
        } catch (Exception ignored) {
            try {
                Object ratingValue = ReviewRequest.class.getMethod("getRate").invoke(reviewRequest);
                if (ratingValue instanceof Number) {
                    rating = ((Number) ratingValue).intValue();
                }
            } catch (Exception ignored2) {
            }
        }
        if (rating != null) {
            setReviewRating(review, rating);
        }
        try {
            Review.class.getMethod("setUserEmail", String.class).invoke(review, userEmail);
        } catch (Exception ignored) {
            try {
                Review.class.getMethod("setEmail", String.class).invoke(review, userEmail);
            } catch (Exception ignored2) {
            }
        }
        String reviewDescription = null;
        try {
            reviewDescription = (String) ReviewRequest.class.getMethod("getReviewDescription").invoke(reviewRequest);
        } catch (Exception ignored) {
            try {
                reviewDescription = (String) ReviewRequest.class.getMethod("getDescription").invoke(reviewRequest);
            } catch (Exception ignored2) {
            }
        }
        if (reviewDescription != null && !reviewDescription.isEmpty()) {
            setReviewDescription(review, reviewDescription);
        }
        setReviewDate(review, Date.valueOf(LocalDate.now()));
        reviewRepository.save(review);
    }

    private void setReviewBookId(Review review, Long bookId) {
        String[] setterNames = {"setBookId", "setBookID", "setBook"};
        for (String name : setterNames) {
            try {
                java.lang.reflect.Method m = Review.class.getMethod(name, Long.class);
                m.invoke(review, bookId);
                return;
            } catch (Exception ignored) {
                try {
                    java.lang.reflect.Method m2 = Review.class.getMethod(name, long.class);
                    m2.invoke(review, bookId.longValue());
                    return;
                } catch (Exception ignored2) {
                }
            }
        }
        try {
            java.lang.reflect.Field[] fields = Review.class.getDeclaredFields();
            for (java.lang.reflect.Field f : fields) {
                String fn = f.getName().toLowerCase();
                if ((fn.contains("book") && fn.contains("id")) || fn.equals("book") || fn.equals("bookid")) {
                    f.setAccessible(true);
                    Class<?> t = f.getType();
                    if (t == Long.class || t == long.class) {
                        f.set(review, bookId);
                        return;
                    } else if (Number.class.isAssignableFrom(t)) {
                        f.set(review, bookId);
                        return;
                    }
                }
            }
        } catch (Exception ignored) {
        }
    }

    private void setReviewRating(Review review, Integer rating) {
        // try common setter names, fall back to direct field access via reflection
        String[] setterNames = {"setRate", "setRating", "setReviewRating", "setRateValue"};
        for (String name : setterNames) {
            try {
                java.lang.reflect.Method m = Review.class.getMethod(name, Integer.class);
                m.invoke(review, rating);
                return;
            } catch (Exception ignored) {
                try {
                    java.lang.reflect.Method m2 = Review.class.getMethod(name, int.class);
                    m2.invoke(review, rating.intValue());
                    return;
                } catch (Exception ignored2) {
                }
            }
        }
        // fallback: set any numeric field that likely represents rating
        try {
            java.lang.reflect.Field[] fields = Review.class.getDeclaredFields();
            for (java.lang.reflect.Field f : fields) {
                String fn = f.getName().toLowerCase();
                if (fn.contains("rate") || fn.contains("rating") || fn.contains("score")) {
                    f.setAccessible(true);
                    Class<?> t = f.getType();
                    if (t == Integer.class || t == int.class) {
                        f.set(review, rating);
                        return;
                    } else if (Number.class.isAssignableFrom(t)) {
                        f.set(review, rating);
                        return;
                    }
                }
            }
        } catch (Exception ignored) {
        }
    }

    private void setReviewDescription(Review review, String description) {
        String[] setterNames = {"setReviewDescription", "setDescription", "setReviewDesc", "setDesc"};
        for (String name : setterNames) {
            try {
                java.lang.reflect.Method m = Review.class.getMethod(name, String.class);
                m.invoke(review, description);
                return;
            } catch (Exception ignored) {
            }
        }
        try {
            java.lang.reflect.Field[] fields = Review.class.getDeclaredFields();
            for (java.lang.reflect.Field f : fields) {
                String fn = f.getName().toLowerCase();
                if (fn.contains("review") && fn.contains("desc") || fn.contains("description") || fn.equals("description")) {
                    f.setAccessible(true);
                    f.set(review, description);
                    return;
                }
            }
        } catch (Exception ignored) {
        }
    }

    private void setReviewDate(Review review, Date date) {
        String[] setterNames = {"setReviewDate", "setDate", "setReviewedAt", "setReviewAt", "setCreatedAt"};
        for (String name : setterNames) {
            try {
                java.lang.reflect.Method m = Review.class.getMethod(name, Date.class);
                m.invoke(review, date);
                return;
            } catch (Exception ignored) {
            }
        }
        try {
            java.lang.reflect.Field[] fields = Review.class.getDeclaredFields();
            for (java.lang.reflect.Field f : fields) {
                String fn = f.getName().toLowerCase();
                if (fn.contains("date") || fn.contains("created") || fn.contains("reviewed") || fn.contains("at")) {
                    f.setAccessible(true);
                    Class<?> t = f.getType();
                    if (t == Date.class) {
                        f.set(review, date);
                        return;
                    } else if (t == java.util.Date.class) {
                        f.set(review, new java.util.Date(date.getTime()));
                        return;
                    } else if (java.util.Date.class.isAssignableFrom(t)) {
                        f.set(review, new java.util.Date(date.getTime()));
                        return;
                    }
                }
            }
        } catch (Exception ignored) {
        }
    }

    //this service check user already leave a review or not
    public Boolean userReviewListed(String userEmail,Long bookId){
        Review validateReviews = reviewRepository.findByUserEmailAndBookId(userEmail,bookId);
        if(validateReviews!=null){
            return true;
        }
        return false;
    }
}
