package com.restaurant.ex5_ss2.controller;

import com.restaurant.ex5_ss2.exception.InvalidWishException;
import com.restaurant.ex5_ss2.exception.NoWishLeftException;
import com.restaurant.ex5_ss2.model.WishItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/wishes")
public class WishController {

    private static int remainingWishes = 3;

    private final List<String> history = new ArrayList<>();

    private final List<WishItem> items = new ArrayList<>();

    private void checkWishLimit() {

        if (remainingWishes <= 0) {

            history.add("Wish rejected: Out of wishes");

            throw new NoWishLeftException(
                    "Thần đèn đã hết lượt ước!"
            );
        }

        remainingWishes--;
    }

    @PostMapping("/create-item")
    public ResponseEntity<?> createItem(
            @RequestBody WishItem item
    ) {

        checkWishLimit();

        if (item.getName() == null
                || item.getName().isBlank()) {

            history.add("Wish rejected: Invalid item name");

            throw new InvalidWishException(
                    "Tên item không được để trống!"
            );
        }

        item.setId((long) (items.size() + 1));

        item.setStatus("CREATED");

        items.add(item);

        history.add(
                "Created item: " + item.getName()
        );

        return new ResponseEntity<>(
                item,
                HttpStatus.CREATED
        );
    }

    @PutMapping("/change-status/{id}")
    public ResponseEntity<?> changeStatus(
            @PathVariable Long id
    ) {

        checkWishLimit();

        Optional<WishItem> optionalItem =
                items.stream()
                        .filter(
                                i -> i.getId().equals(id)
                        )
                        .findFirst();

        if (optionalItem.isEmpty()) {

            history.add(
                    "Wish rejected: Item not found"
            );

            return new ResponseEntity<>(
                    Map.of(
                            "message",
                            "Không tìm thấy item!"
                    ),
                    HttpStatus.NOT_FOUND
            );
        }

        WishItem item = optionalItem.get();

        item.setStatus("MAGIC_UPDATED");

        history.add(
                "Changed status for item id: " + id
        );

        return ResponseEntity.ok(item);
    }

    @GetMapping("/random-luck")
    public ResponseEntity<?> randomLuck() {

        checkWishLimit();

        List<String> luckMessages = List.of(
                "Bạn sẽ gặp may hôm nay!",
                "Code hôm nay không bug!",
                "Một cơ hội lớn sắp đến!"
        );

        Random random = new Random();

        String message =
                luckMessages.get(
                        random.nextInt(
                                luckMessages.size()
                        )
                );

        history.add("Generated random luck");

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        message
                )
        );
    }

    @GetMapping("/history")
    public ResponseEntity<?> getHistory() {

        return ResponseEntity.ok(history);
    }

    @GetMapping("/remaining")
    public ResponseEntity<?> getRemainingWishes() {

        return ResponseEntity.ok(
                Map.of(
                        "remainingWishes",
                        remainingWishes
                )
        );
    }
}